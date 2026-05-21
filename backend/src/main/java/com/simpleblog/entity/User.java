package com.simpleblog.entity;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

/**
 * 用户实体类
 * 映射到数据库表 users，存储用户的基本信息
 * 
 * @Data 是Lombok注解，自动生成getter、setter、toString、equals、hashCode等方法
 * @Entity 标记该类为JPA实体类
 * @Table 指定映射的数据库表名
 */
@Data
@Entity
@Table(name = "users")
public class User {
    
    /**
     * 用户ID，主键，自增长
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * 用户名，唯一且不能为空
     */
    @Column(unique = true, nullable = false)
    private String username;

    /**
     * 密码，加密存储，不能为空
     */
    @Column(nullable = false)
    private String password;

    /**
     * 邮箱，唯一且不能为空
     */
    @Column(unique = true, nullable = false)
    private String email;

    /**
     * 用户昵称
     */
    private String nickname;

    /**
     * 用户头像URL
     */
    private String avatar;

    /**
     * 创建时间，插入时自动设置，不可更新
     */
    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    /**
     * 更新时间，更新时自动设置
     */
    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
}
