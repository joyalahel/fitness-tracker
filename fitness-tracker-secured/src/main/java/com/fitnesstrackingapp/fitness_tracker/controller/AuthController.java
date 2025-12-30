package com.fitnesstrackingapp.fitness_tracker.controller;


import com.fitnesstrackingapp.fitness_tracker.dto.AuthenticationRequest;
import com.fitnesstrackingapp.fitness_tracker.dto.RegisterRequest;
import com.fitnesstrackingapp.fitness_tracker.repository.UserRepository;
import com.fitnesstrackingapp.fitness_tracker.service.AuthenticationService;
import com.fitnesstrackingapp.fitness_tracker.service.LogOutService;
import com.fitnesstrackingapp.fitness_tracker.service.RegisterService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

    private final UserRepository userRepository;
    private final RegisterService registerService;
    private final AuthenticationService authenticationService;
    private final LogOutService logOutService;

    // add temp comment
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest request) {
        return registerService.registerUser(request);
    }

    @PostMapping("/authenticate")
    public ResponseEntity<?> authenticate(@RequestBody AuthenticationRequest request) {
        return authenticationService.authenticate(request);
    }

    @PostMapping("/logout")
    public ResponseEntity<?> logOut() {
        return logOutService.logOut();
    }
}