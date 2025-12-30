package com.fitnesstrackingapp.fitness_tracker.service;

import com.fitnesstrackingapp.fitness_tracker.dto.AuthenticationRequest;
import com.fitnesstrackingapp.fitness_tracker.dto.AuthenticationResponse;
import com.fitnesstrackingapp.fitness_tracker.jwt.JwtService;
import com.fitnesstrackingapp.fitness_tracker.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class AuthenticationService {

    private final AuthenticationManager authenticationManager;
    private final UserRepository userRepository;
    private final JwtService jwtService;

    public ResponseEntity<?> authenticate(AuthenticationRequest request) {
        // Authenticate the user
        Authentication authentication = authenticationManager
                .authenticate(new UsernamePasswordAuthenticationToken(request.email(), request.password()));

        // Set authentication in the context
        SecurityContextHolder.getContext().setAuthentication(authentication);

        // Get the user details
        UserDetails userDetails = (UserDetails) authentication.getPrincipal();

        // Generate JWT token
        String jwtToken = jwtService.generateToken(userDetails);

        // Return the JWT token in the response body using the AuthenticationResponse class
        return ResponseEntity.ok(new AuthenticationResponse(jwtToken));
    }
}
