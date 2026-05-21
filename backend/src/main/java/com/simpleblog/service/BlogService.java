package com.simpleblog.service;

import com.simpleblog.entity.Blog;
import com.simpleblog.repository.BlogRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

/**
 * 博客服务类
 * 处理博客的增删改查等业务逻辑
 */
@Service
@RequiredArgsConstructor
public class BlogService {
    
    /**
     * 博客数据访问接口
     */
    private final BlogRepository blogRepository;

    /**
     * 创建博客
     * 
     * @param blog 博客对象
     * @param userId 用户ID
     * @return 创建后的博客对象
     */
    public Blog createBlog(Blog blog, Long userId) {
        blog.setUserId(userId);
        return blogRepository.save(blog);
    }

    /**
     * 更新博客
     * 
     * @param id 博客ID
     * @param blog 博客对象（包含更新内容）
     * @param userId 用户ID（用于权限验证）
     * @return 更新后的博客对象
     * @throws RuntimeException 当博客不存在或用户无权更新时抛出
     */
    public Blog updateBlog(Long id, Blog blog, Long userId) {
        // 查找博客
        Blog existingBlog = blogRepository.findById(id).orElseThrow(() -> new RuntimeException("Blog not found"));
        // 验证用户是否有权限更新
        if (!existingBlog.getUserId().equals(userId)) {
            throw new RuntimeException("Not authorized to update this blog");
        }
        // 更新标题和内容
        existingBlog.setTitle(blog.getTitle());
        existingBlog.setContent(blog.getContent());
        return blogRepository.save(existingBlog);
    }

    /**
     * 删除博客
     * 
     * @param id 博客ID
     * @param userId 用户ID（用于权限验证）
     * @throws RuntimeException 当博客不存在或用户无权删除时抛出
     */
    public void deleteBlog(Long id, Long userId) {
        // 查找博客
        Blog blog = blogRepository.findById(id).orElseThrow(() -> new RuntimeException("Blog not found"));
        // 验证用户是否有权限删除
        if (!blog.getUserId().equals(userId)) {
            throw new RuntimeException("Not authorized to delete this blog");
        }
        blogRepository.delete(blog);
    }

    /**
     * 根据ID获取博客
     * 
     * @param id 博客ID
     * @return 博客对象
     * @throws RuntimeException 当博客不存在时抛出
     */
    public Blog getBlogById(Long id) {
        return blogRepository.findById(id).orElseThrow(() -> new RuntimeException("Blog not found"));
    }

    /**
     * 获取所有博客（分页）
     * 
     * @param pageable 分页信息
     * @return 博客分页结果
     */
    public Page<Blog> getAllBlogs(Pageable pageable) {
        return blogRepository.findAll(pageable);
    }

    /**
     * 获取指定用户的博客（分页）
     * 
     * @param userId 用户ID
     * @param pageable 分页信息
     * @return 博客分页结果
     */
    public Page<Blog> getBlogsByUserId(Long userId, Pageable pageable) {
        return blogRepository.findByUserId(userId, pageable);
    }

    /**
     * 搜索博客
     * 
     * @param keyword 搜索关键词
     * @param pageable 分页信息
     * @return 搜索结果分页
     */
    public Page<Blog> searchBlogs(String keyword, Pageable pageable) {
        return blogRepository.searchByKeyword(keyword, pageable);
    }
}
