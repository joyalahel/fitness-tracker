package com.fitnesstrackingapp.fitness_tracker.dto;

public record AuthenticationRequest(
        String email,
        String password
) {
}