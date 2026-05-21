package com.simpleblog.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * Web配置类
 * 配置跨域访问规则，允许前端Vue应用访问后端API
 * 
 * @Configuration 标记该类为Spring配置类
 */
@Configuration
public class WebConfig implements WebMvcConfigurer {
    
    /**
     * 配置CORS跨域访问
     * 
     * @param registry CORS注册器，用于添加跨域映射规则
     */
    @Override
    public void addCorsMappings(CorsRegistry registry) {
        // 对所有路径启用跨域支持
        registry.addMapping("/**")
                // 允许的前端域名（Vue开发服务器地址）
                .allowedOrigins("http://localhost:5173")
                // 允许的HTTP方法
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
                // 允许所有请求头
                .allowedHeaders("*")
                // 允许携带凭证（如cookie、token）
                .allowCredentials(true);
    }
}
