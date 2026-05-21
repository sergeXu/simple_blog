package com.simpleblog.controller;

import com.simpleblog.dto.ApiResponse;
import com.simpleblog.entity.Blog;
import com.simpleblog.service.BlogService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.*;

/**
 * 博客控制器
 * 处理博客相关的HTTP请求
 */
@RestController
@RequestMapping("/api/blogs")
@RequiredArgsConstructor
public class BlogController {
    
    /**
     * 博客服务
     */
    private final BlogService blogService;

    /**
     * 获取所有博客（分页）
     * 
     * @param page 页码（从0开始）
     * @param size 每页大小
     * @return 博客分页结果
     */
    @GetMapping
    public ApiResponse<Page<Blog>> getAllBlogs(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        // 创建分页对象，按创建时间倒序排列
        Pageable pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "createdAt"));
        return ApiResponse.success(blogService.getAllBlogs(pageable));
    }

    /**
     * 搜索博客
     * 
     * @param keyword 搜索关键词
     * @param page 页码
     * @param size 每页大小
     * @return 搜索结果分页
     */
    @GetMapping("/search")
    public ApiResponse<Page<Blog>> searchBlogs(
            @RequestParam String keyword,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "createdAt"));
        return ApiResponse.success(blogService.searchBlogs(keyword, pageable));
    }

    /**
     * 获取当前用户的博客（分页）
     * 
     * @param request HTTP请求对象（用于获取用户ID）
     * @param page 页码
     * @param size 每页大小
     * @return 博客分页结果
     */
    @GetMapping("/user")
    public ApiResponse<Page<Blog>> getMyBlogs(
            HttpServletRequest request,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        // 从请求属性中获取用户ID（由拦截器设置）
        Long userId = (Long) request.getAttribute("userId");
        Pageable pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "createdAt"));
        return ApiResponse.success(blogService.getBlogsByUserId(userId, pageable));
    }

    /**
     * 根据ID获取博客详情
     * 
     * @param id 博客ID
     * @return 博客对象
     */
    @GetMapping("/{id}")
    public ApiResponse<Blog> getBlogById(@PathVariable Long id) {
        try {
            return ApiResponse.success(blogService.getBlogById(id));
        } catch (RuntimeException e) {
            return ApiResponse.error(e.getMessage());
        }
    }

    /**
     * 创建博客
     * 
     * @param blog 博客对象
     * @param request HTTP请求对象
     * @return 创建后的博客对象
     */
    @PostMapping
    public ApiResponse<Blog> createBlog(@RequestBody Blog blog, HttpServletRequest request) {
        try {
            Long userId = (Long) request.getAttribute("userId");
            return ApiResponse.success(blogService.createBlog(blog, userId));
        } catch (RuntimeException e) {
            return ApiResponse.error(e.getMessage());
        }
    }

    /**
     * 更新博客
     * 
     * @param id 博客ID
     * @param blog 博客对象（包含更新内容）
     * @param request HTTP请求对象
     * @return 更新后的博客对象
     */
    @PutMapping("/{id}")
    public ApiResponse<Blog> updateBlog(@PathVariable Long id, @RequestBody Blog blog, HttpServletRequest request) {
        try {
            Long userId = (Long) request.getAttribute("userId");
            return ApiResponse.success(blogService.updateBlog(id, blog, userId));
        } catch (RuntimeException e) {
            return ApiResponse.error(e.getMessage());
        }
    }

    /**
     * 删除博客
     * 
     * @param id 博客ID
     * @param request HTTP请求对象
     * @return 响应结果
     */
    @DeleteMapping("/{id}")
    public ApiResponse<Void> deleteBlog(@PathVariable Long id, HttpServletRequest request) {
        try {
            Long userId = (Long) request.getAttribute("userId");
            blogService.deleteBlog(id, userId);
            return ApiResponse.success("Blog deleted successfully", null);
        } catch (RuntimeException e) {
            return ApiResponse.error(e.getMessage());
        }
    }
}
