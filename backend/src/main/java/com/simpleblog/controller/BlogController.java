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

@RestController
@RequestMapping("/api/blogs")
@RequiredArgsConstructor
public class BlogController {
    private final BlogService blogService;

    @GetMapping
    public ApiResponse<Page<Blog>> getAllBlogs(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "createdAt"));
        return ApiResponse.success(blogService.getAllBlogs(pageable));
    }

    @GetMapping("/search")
    public ApiResponse<Page<Blog>> searchBlogs(
            @RequestParam String keyword,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "createdAt"));
        return ApiResponse.success(blogService.searchBlogs(keyword, pageable));
    }

    @GetMapping("/user")
    public ApiResponse<Page<Blog>> getMyBlogs(
            HttpServletRequest request,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Long userId = (Long) request.getAttribute("userId");
        Pageable pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "createdAt"));
        return ApiResponse.success(blogService.getBlogsByUserId(userId, pageable));
    }

    @GetMapping("/{id}")
    public ApiResponse<Blog> getBlogById(@PathVariable Long id) {
        try {
            return ApiResponse.success(blogService.getBlogById(id));
        } catch (RuntimeException e) {
            return ApiResponse.error(e.getMessage());
        }
    }

    @PostMapping
    public ApiResponse<Blog> createBlog(@RequestBody Blog blog, HttpServletRequest request) {
        try {
            Long userId = (Long) request.getAttribute("userId");
            return ApiResponse.success(blogService.createBlog(blog, userId));
        } catch (RuntimeException e) {
            return ApiResponse.error(e.getMessage());
        }
    }

    @PutMapping("/{id}")
    public ApiResponse<Blog> updateBlog(@PathVariable Long id, @RequestBody Blog blog, HttpServletRequest request) {
        try {
            Long userId = (Long) request.getAttribute("userId");
            return ApiResponse.success(blogService.updateBlog(id, blog, userId));
        } catch (RuntimeException e) {
            return ApiResponse.error(e.getMessage());
        }
    }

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
