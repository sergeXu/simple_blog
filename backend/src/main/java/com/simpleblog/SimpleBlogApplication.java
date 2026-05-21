package com.simpleblog;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * SimpleBlog 应用程序主入口类
 * 
 * @SpringBootApplication 注解是一个复合注解，包含了：
 * - @Configuration：标记该类为配置类
 * - @EnableAutoConfiguration：启用Spring Boot的自动配置
 * - @ComponentScan：自动扫描当前包及其子包下的组件
 */
@SpringBootApplication
public class SimpleBlogApplication {
    
    /**
     * 应用程序主方法，启动Spring Boot应用
     * 
     * @param args 命令行参数
     */
    public static void main(String[] args) {
        SpringApplication.run(SimpleBlogApplication.class, args);
    }
}
