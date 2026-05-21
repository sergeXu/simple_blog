package com.simpleblog.config;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * Web MVC配置类
 * 配置拦截器等Web相关设置
 */
@Configuration
@RequiredArgsConstructor
public class WebMvcConfig implements WebMvcConfigurer {
    
    /**
     * 认证拦截器
     */
    private final AuthInterceptor authInterceptor;

    /**
     * 添加拦截器配置
     * 
     * @param registry 拦截器注册器
     */
    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(authInterceptor)
                // 拦截博客相关和用户相关的API
                .addPathPatterns("/api/blogs/**", "/api/users/**")
                // 排除认证相关的API（登录、注册不需要token）
                .excludePathPatterns("/api/auth/**");
    }
}
