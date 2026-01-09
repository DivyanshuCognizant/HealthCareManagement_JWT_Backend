package com.example.HealthCareManagement.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration // LESSON: Tells Spring this is a setup file
@EnableWebSecurity // LESSON: Turns on our custom security rules
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable()) // LESSON: Disables a complex lock that usually blocks Postman
                .authorizeHttpRequests(auth -> auth
                        .anyRequest().permitAll() // LESSON: Tells the guard "Let everyone in for now!"
                );

        // This part lets us see the H2 Database in the browser
        http.headers(headers -> headers.frameOptions(frame -> frame.disable()));

        return http.build();
    }
}