package com.MyBlog2.controller;

import com.MyBlog2.entity.Post;
import com.MyBlog2.service.PostService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/posts")
public class PostController {

    @Autowired
    private PostService postService;

    // Save Post API
    @PostMapping
    public Post createPost(@RequestBody Post post) {

        return postService.createPost(post);
    }

    // Get All Posts API
    @GetMapping
    public List<Post> getAllPosts() {

        return postService.getAllPosts();
    }
}