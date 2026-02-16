package com.tax.property.auth.controller;

import com.tax.property.auth.dto.AuthResponse;
import com.tax.property.auth.dto.LoginRequest;
import com.tax.property.auth.dto.RegisterRequest;
import com.tax.property.auth.service.AuthService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public AuthResponse register(@Valid @RequestBody RegisterRequest req) {
        return authService.register(req);
    }

    @PostMapping("/login")
    public AuthResponse login(@Valid @RequestBody LoginRequest req) {
        return authService.login(req);
    }

    @GetMapping("/me")
    public String me(HttpServletRequest request) {
        // Temporary smoke-test endpoint; once JWT filter is in, this should return userId
        return "OK";
    }
}
