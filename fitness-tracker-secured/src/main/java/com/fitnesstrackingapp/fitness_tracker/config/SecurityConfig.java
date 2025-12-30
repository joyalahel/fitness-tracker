package com.fitnesstrackingapp.fitness_tracker.config;

import com.fitnesstrackingapp.fitness_tracker.jwt.JwtAuthFilter;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import static com.fitnesstrackingapp.fitness_tracker.entity.Permission.*;
import static com.fitnesstrackingapp.fitness_tracker.entity.Role.ADMIN;
import static com.fitnesstrackingapp.fitness_tracker.entity.Role.USER;

@RequiredArgsConstructor

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    private final JwtAuthFilter jwtAuthFilter;
    private final AuthenticationProvider authenticationProvider;


    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        return http
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth ->
                                auth.requestMatchers("/api/v1/auth/**").permitAll()
                                       .requestMatchers("/api/v1/test").permitAll()

                                       .requestMatchers(HttpMethod.GET, "/api/v1/secured/user/**").hasAuthority("user:read")
                                       .requestMatchers(HttpMethod.POST, "/api/v1/secured/user/**").hasAuthority("user:create")
                                       .requestMatchers(HttpMethod.DELETE, "/api/v1/secured/user/**").hasAuthority("user:delete")
                                       .requestMatchers(HttpMethod.PUT, "/api/v1/secured/user/**").hasAuthority("user:update")


                                       .requestMatchers(HttpMethod.GET, "/api/v1/secured/admin/**").hasAuthority("admin:read")
                                       .requestMatchers(HttpMethod.POST, "/api/v1/secured/admin/**").hasAuthority("admin:create")
                                       .requestMatchers(HttpMethod.DELETE, "/api/v1/secured/admin/**").hasAuthority("admin:delete")
                                       .requestMatchers(HttpMethod.PUT, "/api/v1/secured/admin/**").hasAuthority("admin:update")
                                        .anyRequest()
                                        .authenticated()
                        )
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authenticationProvider(authenticationProvider)
                .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class)
                .build();
    }
}