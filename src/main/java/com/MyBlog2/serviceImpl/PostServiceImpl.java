package com.MyBlog2.serviceImpl;

import com.MyBlog2.entity.Post;
import com.MyBlog2.repository.PostRepository;

import com.MyBlog2.service.PostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PostServiceImpl implements PostService {

    @Autowired
    private PostRepository postRepository;

    // Save Post
    @Override
    public Post createPost(Post post) {

        return postRepository.save(post);
    }

    // Get All Posts
    @Override
    public List<Post> getAllPosts() {

        return postRepository.findAll();
    }
}