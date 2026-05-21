package com.simpleblog.service;

import com.simpleblog.dto.AuthResponse;
import com.simpleblog.dto.LoginRequest;
import com.simpleblog.dto.RegisterRequest;
import com.simpleblog.entity.User;
import com.simpleblog.repository.UserRepository;
import com.simpleblog.util.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

/**
 * 用户服务类
 * 处理用户注册、登录等业务逻辑
 * 
 * @Service 标记该类为服务层组件
 */
@Service
@RequiredArgsConstructor
public class UserService {
    
    /**
     * 用户数据访问接口
     */
    private final UserRepository userRepository;
    
    /**
     * JWT工具类
     */
    private final JwtUtil jwtUtil;
    
    /**
     * BCrypt密码编码器
     */
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    /**
     * 用户注册
     * 
     * @param request 注册请求对象
     * @return 认证响应对象，包含token和用户信息
     * @throws RuntimeException 当用户名或邮箱已存在时抛出
     */
    public AuthResponse register(RegisterRequest request) {
        // 检查用户名是否已存在
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new RuntimeException("Username already exists");
        }
        // 检查邮箱是否已存在
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

        // 创建用户对象
        User user = new User();
        user.setUsername(request.getUsername());
        // 使用BCrypt加密密码
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setEmail(request.getEmail());
        // 如果昵称为空，则使用用户名作为昵称
        user.setNickname(request.getNickname() != null ? request.getNickname() : request.getUsername());
        // 保存用户到数据库
        user = userRepository.save(user);

        // 生成JWT token
        String token = jwtUtil.generateToken(user.getId(), user.getUsername());
        // 返回认证响应
        return new AuthResponse(token, user.getId(), user.getUsername(), user.getNickname());
    }

    /**
     * 用户登录
     * 
     * @param request 登录请求对象
     * @return 认证响应对象，包含token和用户信息
     * @throws RuntimeException 当用户不存在或密码错误时抛出
     */
    public AuthResponse login(LoginRequest request) {
        // 根据用户名查找用户
        User user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new RuntimeException("Invalid credentials"));

        // 验证密码是否正确
        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid credentials");
        }

        // 生成JWT token
        String token = jwtUtil.generateToken(user.getId(), user.getUsername());
        // 返回认证响应
        return new AuthResponse(token, user.getId(), user.getUsername(), user.getNickname());
    }

    /**
     * 根据ID获取用户
     * 
     * @param id 用户ID
     * @return 用户对象
     * @throws RuntimeException 当用户不存在时抛出
     */
    public User getUserById(Long id) {
        return userRepository.findById(id).orElseThrow(() -> new RuntimeException("User not found"));
    }
}
