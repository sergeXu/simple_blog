package com.simpleblog.entity;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

/**
 * 博客实体类
 * 映射到数据库表 blogs，存储博客文章的信息
 */
@Data
@Entity
@Table(name = "blogs")
public class Blog {
    
    /**
     * 博客ID，主键，自增长
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * 博客标题，不能为空
     */
    @Column(nullable = false)
    private String title;

    /**
     * 博客内容，使用TEXT类型存储大段文本
     */
    @Column(columnDefinition = "TEXT")
    private String content;

    /**
     * 作者ID，外键关联到用户表
     */
    @Column(name = "user_id", nullable = false)
    private Long userId;

    /**
     * 作者对象，多对一关系，延迟加载
     * 不参与插入和更新操作，仅用于查询关联
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", insertable = false, updatable = false)
    private User author;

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
