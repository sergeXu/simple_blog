package com.simpleblog.service;

import com.simpleblog.entity.Blog;
import com.simpleblog.repository.BlogRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class BlogService {
    private final BlogRepository blogRepository;

    public Blog createBlog(Blog blog, Long userId) {
        blog.setUserId(userId);
        return blogRepository.save(blog);
    }

    public Blog updateBlog(Long id, Blog blog, Long userId) {
        Blog existingBlog = blogRepository.findById(id).orElseThrow(() -> new RuntimeException("Blog not found"));
        if (!existingBlog.getUserId().equals(userId)) {
            throw new RuntimeException("Not authorized to update this blog");
        }
        existingBlog.setTitle(blog.getTitle());
        existingBlog.setContent(blog.getContent());
        return blogRepository.save(existingBlog);
    }

    public void deleteBlog(Long id, Long userId) {
        Blog blog = blogRepository.findById(id).orElseThrow(() -> new RuntimeException("Blog not found"));
        if (!blog.getUserId().equals(userId)) {
            throw new RuntimeException("Not authorized to delete this blog");
        }
        blogRepository.delete(blog);
    }

    public Blog getBlogById(Long id) {
        return blogRepository.findById(id).orElseThrow(() -> new RuntimeException("Blog not found"));
    }

    public Page<Blog> getAllBlogs(Pageable pageable) {
        return blogRepository.findAll(pageable);
    }

    public Page<Blog> getBlogsByUserId(Long userId, Pageable pageable) {
        return blogRepository.findByUserId(userId, pageable);
    }

    public Page<Blog> searchBlogs(String keyword, Pageable pageable) {
        return blogRepository.searchByKeyword(keyword, pageable);
    }
}
