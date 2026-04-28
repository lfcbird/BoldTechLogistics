package com.boldtech.logistics.dto;

public record AuthResponse(
        String token,
        String email,
        String role
) {}
