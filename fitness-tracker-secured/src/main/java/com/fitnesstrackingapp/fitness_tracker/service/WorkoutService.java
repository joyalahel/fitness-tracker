package com.fitnesstrackingapp.fitness_tracker.service;

import com.fitnesstrackingapp.fitness_tracker.dto.WorkoutResponse;
import com.fitnesstrackingapp.fitness_tracker.entity.PerformanceMetrics;
import com.fitnesstrackingapp.fitness_tracker.entity.User;
import com.fitnesstrackingapp.fitness_tracker.entity.Workout;
import com.fitnesstrackingapp.fitness_tracker.repository.PerformanceMetricsRepository;
import com.fitnesstrackingapp.fitness_tracker.repository.UserRepository;
import com.fitnesstrackingapp.fitness_tracker.repository.WorkoutRepository;
import com.fitnesstrackingapp.fitness_tracker.util.Convertor;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@RequiredArgsConstructor

@Service
public class WorkoutService {

    private final Convertor convertor;
    private final UserRepository userRepository;
    private final WorkoutRepository workoutRepository;
    private final PerformanceMetricsRepository performanceMetricsRepository;

    public ResponseEntity<?> addWorkout(Authentication authentication, WorkoutResponse workout) {

        var user = (User) authentication.getPrincipal();

        var performanceMetrics = workout.performanceMetricsResponse();

        var newPerformanceMetrics = PerformanceMetrics.builder()
                .caloriesBurned(performanceMetrics.caloriesBurned())
                .duration(performanceMetrics.duration())
                .intensity(performanceMetrics.intensity())
                .build();
        performanceMetricsRepository.save(newPerformanceMetrics);


        var newWorkout = Workout.builder()
                .workoutDate(workout.workoutDate())
                .exerciseType(workout.exerciseType())
                .build();

        newWorkout.setPerformanceMetrics(newPerformanceMetrics);

        workoutRepository.save(newWorkout);

        user.getWorkouts().add(newWorkout);

        userRepository.save(user);

        return new ResponseEntity<>(HttpStatus.CREATED);
    }

    public ResponseEntity<?> deleteWorkout(String id) {

        var user = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

        var workout = workoutRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Workout does not exist"));

        workoutRepository.delete(workout);

        user.getWorkouts().remove(workout);

        userRepository.save(user);

        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
    public ResponseEntity<?> updateWorkout(String id, WorkoutResponse updatedWorkout, Authentication authentication) {
        var user = (User) authentication.getPrincipal();

        var existingWorkout = workoutRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Workout not found"));

        // Check that the workout belongs to the user
        if (!user.getWorkouts().contains(existingWorkout)) {
            return new ResponseEntity<>("Unauthorized: Workout does not belong to the user", HttpStatus.UNAUTHORIZED);
        }

        // Update workout fields
        existingWorkout.setWorkoutDate(updatedWorkout.workoutDate());
        existingWorkout.setExerciseType(updatedWorkout.exerciseType());

        // Update performance metrics
        var performanceMetrics = existingWorkout.getPerformanceMetrics();
        var updatedMetrics = updatedWorkout.performanceMetricsResponse();

        if (performanceMetrics != null) {
            performanceMetrics.setDuration(updatedMetrics.duration());
            performanceMetrics.setCaloriesBurned(updatedMetrics.caloriesBurned());
            performanceMetrics.setIntensity(updatedMetrics.intensity());
            performanceMetricsRepository.save(performanceMetrics);
        }

        // Save updated workout in workout collection
        workoutRepository.save(existingWorkout);

        // 🔁 Update workout inside user's embedded list
        for (Workout w : user.getWorkouts()) {
            if (w.getId().equals(id)) {
                w.setWorkoutDate(updatedWorkout.workoutDate());
                w.setExerciseType(updatedWorkout.exerciseType());

                if (w.getPerformanceMetrics() != null) {
                    w.getPerformanceMetrics().setDuration(updatedMetrics.duration());
                    w.getPerformanceMetrics().setCaloriesBurned(updatedMetrics.caloriesBurned());
                    w.getPerformanceMetrics().setIntensity(updatedMetrics.intensity());
                }
            }
        }

        userRepository.save(user); // 💾 Save updated user with updated embedded workout

        return new ResponseEntity<>("Workout updated successfully", HttpStatus.OK);
    }


}