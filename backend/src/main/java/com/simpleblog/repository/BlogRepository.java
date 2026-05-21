package com.simpleblog.repository;

import com.simpleblog.entity.Blog;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 博客数据访问接口
 * 继承JpaRepository，提供基本的CRUD操作
 */
@Repository
public interface BlogRepository extends JpaRepository<Blog, Long> {
    
    /**
     * 根据用户ID分页查找博客
     * 
     * @param userId 用户ID
     * @param pageable 分页信息
     * @return 博客分页结果
     */
    Page<Blog> findByUserId(Long userId, Pageable pageable);
    
    /**
     * 根据用户ID查找所有博客
     * 
     * @param userId 用户ID
     * @return 博客列表
     */
    List<Blog> findByUserId(Long userId);

    /**
     * 根据关键词搜索博客（在标题和内容中搜索）
     * 
     * @param keyword 搜索关键词
     * @param pageable 分页信息
     * @return 搜索结果分页
     */
    @Query("SELECT b FROM Blog b WHERE b.title LIKE %:keyword% OR b.content LIKE %:keyword%")
    Page<Blog> searchByKeyword(@Param("keyword") String keyword, Pageable pageable);
}
