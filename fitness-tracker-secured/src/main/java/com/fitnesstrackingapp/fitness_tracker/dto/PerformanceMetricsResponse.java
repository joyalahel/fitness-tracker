package com.fitnesstrackingapp.fitness_tracker.dto;


public record PerformanceMetricsResponse(
        Double duration,
        Integer caloriesBurned,
        Integer intensity
) {
}