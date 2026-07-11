package com.shiptrack.backend.controller;

import org.springframework.http.ResponseEntity;
import com.shiptrack.backend.dto.AuthResponse;
import com.shiptrack.backend.dto.LoginRequest;
import org.springframework.web.bind.annotation.*;

import com.shiptrack.backend.dto.RegisterRequest;
import com.shiptrack.backend.service.AuthService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<String> register(
            @RequestBody RegisterRequest request) {

        return ResponseEntity.ok(authService.register(request));
    }
    
    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(
            @RequestBody LoginRequest request) {

        return ResponseEntity.ok(authService.login(request));
    }
}