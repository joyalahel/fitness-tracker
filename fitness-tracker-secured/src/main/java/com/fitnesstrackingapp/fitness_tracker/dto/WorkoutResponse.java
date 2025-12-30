package com.fitnesstrackingapp.fitness_tracker.dto;

import java.time.LocalDate;

public record WorkoutResponse(
        String id,
        LocalDate workoutDate,
        String exerciseType,
        PerformanceMetricsResponse performanceMetricsResponse
) {
}