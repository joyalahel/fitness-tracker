package com.fitnesstrackingapp.fitness_tracker.dto;

import java.time.LocalDate;

public record RegisterRequest(
        String firstname,
        String lastname,
        String email,
        String password,
        LocalDate dateOfBirth
) {
}