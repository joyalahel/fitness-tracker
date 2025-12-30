package com.fitnesstrackingapp.fitness_tracker.service;

import com.fitnesstrackingapp.fitness_tracker.dto.RegisterRequest;
import com.fitnesstrackingapp.fitness_tracker.entity.Role;
import com.fitnesstrackingapp.fitness_tracker.entity.User;
import com.fitnesstrackingapp.fitness_tracker.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import static com.fitnesstrackingapp.fitness_tracker.entity.Role.USER;

@RequiredArgsConstructor
@Service
public class RegisterService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public ResponseEntity<?> registerUser(RegisterRequest request) {
        try {
            // Check if the email already exists
            if (userRepository.existsByEmail(request.email())) {
                return new ResponseEntity<>("Email already exists", HttpStatus.BAD_REQUEST);
            }

            // Create a new user
            var user = User.builder()
                    .firstname(request.firstname())
                    .lastname(request.lastname())
                    .email(request.email())
                    .dateOfBirth(request.dateOfBirth())
                    .password(passwordEncoder.encode(request.password()))  // Encrypt the password
                    .role(USER)  // Default role for new users
                    .build();

            // Save the user to the database
            userRepository.save(user);

            return new ResponseEntity<>("User registered successfully", HttpStatus.CREATED);

        } catch (Exception e) {
            // Log the error and return a detailed error response
            e.printStackTrace();
            return new ResponseEntity<>("Registration failed: " + e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
