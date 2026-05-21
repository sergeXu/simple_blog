package com.simpleblog.config;

import com.simpleblog.util.JwtUtil;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

/**
 * 认证拦截器
 * 用于拦截需要登录的请求，验证JWT token的有效性
 * 
 * @Component 将该类注册为Spring组件
 * @RequiredArgsConstructor Lombok注解，生成包含final字段的构造函数
 */
@Component
@RequiredArgsConstructor
public class AuthInterceptor implements HandlerInterceptor {
    
    /**
     * JWT工具类，用于token的解析和验证
     */
    private final JwtUtil jwtUtil;

    /**
     * 请求前置处理方法，在Controller执行前调用
     * 
     * @param request HTTP请求对象
     * @param response HTTP响应对象
     * @param handler 处理器对象
     * @return true表示继续执行，false表示中断执行
     */
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        // 从请求头中获取Authorization
        String token = request.getHeader("Authorization");
        
        // 检查token是否存在且以Bearer开头
        if (token != null && token.startsWith("Bearer ")) {
            // 去除Bearer前缀，获取真实token
            token = token.substring(7);
            
            // 验证token是否有效
            if (jwtUtil.validateToken(token)) {
                // 从token中解析用户ID
                Long userId = jwtUtil.getUserIdFromToken(token);
                // 将用户ID存入request属性中，供后续Controller使用
                request.setAttribute("userId", userId);
                return true;
            }
        }
        
        // token无效，返回401未授权状态码
        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        response.setContentType("application/json;charset=UTF-8");
        response.getWriter().write("{\"success\":false,\"message\":\"Unauthorized\"}");
        return false;
    }
}
