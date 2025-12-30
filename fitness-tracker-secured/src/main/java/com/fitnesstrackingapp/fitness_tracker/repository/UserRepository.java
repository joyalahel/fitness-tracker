package com.fitnesstrackingapp.fitness_tracker.repository;

import com.fitnesstrackingapp.fitness_tracker.entity.User;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;
import java.util.List;

public interface UserRepository extends MongoRepository<User, String> {
    Optional<User> findByEmail(String email);
    boolean existsByEmail(String email);

    // 🔁 NEW: Find users that have a workout with this ID
    List<User> findByWorkouts_Id(String workoutId);
}
