package com.fitnesstrackingapp.fitness_tracker.controller;


import com.fitnesstrackingapp.fitness_tracker.dto.ProductResponse;
import com.fitnesstrackingapp.fitness_tracker.dto.UserCredentials;
import com.fitnesstrackingapp.fitness_tracker.dto.UserResponse;
import com.fitnesstrackingapp.fitness_tracker.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/v1/secured/user")
public class UserController {

    private final UserService userService;


    @GetMapping
    public UserResponse getUserInfo(Authentication authentication) {
        return userService.getUserInfo(authentication);
    }

    @GetMapping("/credentials")
    public UserCredentials getUserCredentialsOnly(Authentication authentication) {
        return userService.getUserCredentialsOnly(authentication);
    }

    @GetMapping("/products")
    public List<ProductResponse> getUsersProducts(Authentication authentication) {
        return userService.getUsersProducts(authentication);
    }

    @PostMapping("/products/{code}")
    public ResponseEntity<?> addProduct(@PathVariable("code") Integer code, Authentication authentication) {
        return userService.addProduct(authentication, code);
    }
    
}