package com.simpleblog.controller;

import com.simpleblog.dto.ApiResponse;
import com.simpleblog.dto.AuthResponse;
import com.simpleblog.dto.LoginRequest;
import com.simpleblog.dto.RegisterRequest;
import com.simpleblog.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

/**
 * 认证控制器
 * 处理用户登录和注册的HTTP请求
 * 
 * @RestController 标记该类为REST风格的控制器，所有方法返回JSON数据
 * @RequestMapping 指定控制器的基础URL路径
 */
@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {
    
    /**
     * 用户服务
     */
    private final UserService userService;

    /**
     * 用户注册接口
     * 
     * @param request 注册请求对象，包含用户名、密码、邮箱等信息
     * @return 包含认证信息的响应
     */
    @PostMapping("/register")
    public ApiResponse<AuthResponse> register(@Valid @RequestBody RegisterRequest request) {
        try {
            AuthResponse authResponse = userService.register(request);
            return ApiResponse.success(authResponse);
        } catch (RuntimeException e) {
            return ApiResponse.error(e.getMessage());
        }
    }

    /**
     * 用户登录接口
     * 
     * @param request 登录请求对象，包含用户名和密码
     * @return 包含认证信息的响应
     */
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
