package com.fitnesstrackingapp.fitness_tracker.dto;

public class AuthenticationResponse {

    private String token;

    // Constructor
    public AuthenticationResponse(String token) {
        this.token = token;
    }

    // Getter
    public String getToken() {
        return token;
    }

    // Setter
    public void setToken(String token) {
        this.token = token;
    }
}
