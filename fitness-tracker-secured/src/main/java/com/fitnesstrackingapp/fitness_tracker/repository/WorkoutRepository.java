package com.fitnesstrackingapp.fitness_tracker.repository;

import com.fitnesstrackingapp.fitness_tracker.entity.Workout;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.time.LocalDate;
import java.util.Optional;

public interface WorkoutRepository extends MongoRepository<Workout, String> {

    Optional<Workout> findByworkoutDate(LocalDate date);
}