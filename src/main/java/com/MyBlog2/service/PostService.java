package com.MyBlog2.service;

import com.MyBlog2.entity.Post;

import java.util.List;

public interface PostService {

    // Save Post
    Post createPost(Post post);

    // Get All Posts
    List<Post> getAllPosts();
}
