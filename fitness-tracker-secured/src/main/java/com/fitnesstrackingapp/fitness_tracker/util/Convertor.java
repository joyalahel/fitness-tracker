package com.fitnesstrackingapp.fitness_tracker.util;

import com.fitnesstrackingapp.fitness_tracker.dto.*;
import com.fitnesstrackingapp.fitness_tracker.entity.*;
import org.springframework.stereotype.Service;

import java.util.Base64;
import java.util.Collections;
import java.util.List;

import static com.fitnesstrackingapp.fitness_tracker.entity.Role.USER;

@Service
public class Convertor {


    public UserCredentials userCredentialsToDto(User user) {
        return new UserCredentials(
                user.getFirstname(),
                user.getLastname(),
                user.getEmail(),
                user.getDateOfBirth()
        );
    }

    public UserResponse userToResponseDto(User user) {
        return new UserResponse(
                user.getFirstname(),
                user.getLastname(),
                user.getEmail(),
                workoutMapper(user.getWorkouts()),
                productMapper(user.getProducts())
        );
    }

    public WorkoutResponse workoutToResponseDto(Workout workout) {
        return new WorkoutResponse(
                workout.getId(),
                workout.getWorkoutDate(),
                workout.getExerciseType(),
                metricsToResponseDto(workout.getPerformanceMetrics())
        );
    }



    public PerformanceMetricsResponse metricsToResponseDto(PerformanceMetrics metrics) {
        return new PerformanceMetricsResponse(
                metrics.getDuration(),
                metrics.getCaloriesBurned(),
                metrics.getIntensity()
        );
    }

    public ProductResponse productToResponseDto(Product product) {
        // Check if the image is null before encoding it
        String encodedImage = null;
        if (product.getImage() != null) {
            encodedImage = Base64.getEncoder().encodeToString(product.getImage());
        }

        return new ProductResponse(
                product.getDescription(),
                product.getName(),
                product.getCalories(),
                product.getProtein(),
                product.getCarbs(),
                product.getFat(),
                product.getCode(),
                encodedImage // This will be null if the image is missing
        );
    }

    public List<WorkoutResponse> workoutMapper(List<Workout> workouts) {
        return workouts.stream()
                .map(this::workoutToResponseDto)
                .toList();
    }

    public List<UserResponse> userMapper(List<User> users) {
        return users.stream()
                .filter(user -> user.getRole() == USER)
                .map(this::userToResponseDto)
                .toList();
    }

    public List<ProductResponse> productMapper(List<Product> products) {

        if (products == null) {
            return Collections.emptyList();
        }
        return products.stream()
                .map(this::productToResponseDto)
                .toList();
    }

}