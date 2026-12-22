package com.example.carsapi.controllers;

import com.example.carsapi.dto.AuthRequest;
import com.example.carsapi.dto.RefreshRequest;
import com.example.carsapi.dto.TokenPair;
import com.example.carsapi.services.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public TokenPair register(@RequestBody @Valid AuthRequest request) {
        return authService.register(request);
    }

    @PostMapping("/login")
    public TokenPair login(@RequestBody @Valid AuthRequest request) {
        return authService.login(request);
    }

    @PostMapping("/refresh")
    public TokenPair refresh(@RequestBody @Valid RefreshRequest request) {
        return authService.refresh(request.refreshToken());
    }
}

