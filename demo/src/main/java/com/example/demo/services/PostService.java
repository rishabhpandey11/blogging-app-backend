package com.example.demo.services;

import com.example.demo.entity.Post;
import com.example.demo.payloads.PostDto;
import com.example.demo.payloads.PostResponse;
import jakarta.persistence.Column;

import java.util.List;


public interface PostService {


    PostDto createPost(PostDto postDto, Integer userId, Integer categoryId);

    PostDto updatePost(PostDto postDto,Integer postId);

    void deletePost(Integer postId);

    PostResponse getAllPosts(Integer pageNumber , Integer pageSize , String sortBy , String sortDir);

    PostDto getPostById(Integer postId);

    List<PostDto> getPostsByCategory(Integer categoryId);


    List<PostDto> getPostsByUser(Integer userId);

    List<PostDto> serachPosts(String keyword);

}
