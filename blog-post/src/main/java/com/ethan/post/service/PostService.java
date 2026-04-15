package com.ethan.post.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ethan.post.dto.PostCreateDTO;
import com.ethan.post.entity.Post;
import com.ethan.post.mapper.PostMapper;
import org.springframework.stereotype.Service;

@Service
public class PostService extends ServiceImpl<PostMapper, Post> {

    public Post createPost(PostCreateDTO dto, Long authorId) {
        Post post = new Post();
        post.setTitle(dto.getTitle());
        post.setSummary(dto.getSummary());
        post.setContent(dto.getContent());
        post.setCategoryId(dto.getCategoryId());
        post.setStatus(dto.getStatus());
        post.setAuthorId(authorId);
        post.setViewCount(0);
        post.setLikeCount(0);
        save(post);
        return post;
    }

    public Page<Post> pageList(int current, int size) {
        return page(new Page<>(current, size));
    }
}
