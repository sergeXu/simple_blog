package com.simpleblog.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

/**
 * 认证响应DTO
 * 用于登录和注册成功后返回用户信息和JWT token
 */
@Data
@AllArgsConstructor
public class AuthResponse {
    
    /**
     * JWT token字符串
     */
    private String token;
    
    /**
     * 用户ID
     */
    private Long userId;
    
    /**
     * 用户名
     */
    private String username;
    
    /**
     * 用户昵称
     */
    private String nickname;
}
