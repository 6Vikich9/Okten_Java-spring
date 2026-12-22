package com.example.carsapi.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record AuthRequest(
        @NotBlank(message = "username is required")
        @Size(min = 3, max = 30, message = "username: 3 to 30 characters")
        String username,

        @NotBlank(message = "password is required")
        @Size(min = 6, max = 72, message = "password: 6 to 72 characters")
        String password) {
}

