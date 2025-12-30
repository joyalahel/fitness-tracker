package com.fitnesstrackingapp.fitness_tracker.dto;
public record ProductRequest(
        String description,
        String name,
        Integer calories,
        Double protein,
        Double carbs,
        Double fat,
        Integer code
) {
}