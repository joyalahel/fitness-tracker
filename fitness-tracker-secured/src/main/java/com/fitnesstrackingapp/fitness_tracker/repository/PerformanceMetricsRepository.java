package com.fitnesstrackingapp.fitness_tracker.repository;

import com.fitnesstrackingapp.fitness_tracker.entity.PerformanceMetrics;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface PerformanceMetricsRepository extends MongoRepository<PerformanceMetrics, String> {
}