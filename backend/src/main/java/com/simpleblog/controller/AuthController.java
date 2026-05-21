package com.simpleblog.controller;

import com.simpleblog.dto.ApiResponse;
import com.simpleblog.dto.AuthResponse;
import com.simpleblog.dto.LoginRequest;
import com.simpleblog.dto.RegisterRequest;
import com.simpleblog.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {
    private final UserService userService;

    @PostMapping("/register")
    public ApiResponse<AuthResponse> register(@Valid @RequestBody RegisterRequest request) {
        try {
            AuthResponse authResponse = userService.register(request);
            return ApiResponse.success(authResponse);
        } catch (RuntimeException e) {
            return ApiResponse.error(e.getMessage());
        }
    }

    @PostMapping("/login")
    public ApiResponse<AuthResponse> login(@Valid @RequestBody LoginRequest request) {
        try {
            AuthResponse authResponse = userService.login(request);
            return ApiResponse.success(authResponse);
        } catch (RuntimeException e) {
            return ApiResponse.error(e.getMessage());
        }
    }
}
