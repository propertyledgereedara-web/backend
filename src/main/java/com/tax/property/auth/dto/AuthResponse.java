package com.tax.property.auth.dto;

public record AuthResponse(
        String token,
        long expiresInSeconds
) {}
