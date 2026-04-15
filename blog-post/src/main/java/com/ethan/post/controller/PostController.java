package com.ethan.post.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ethan.common.core.constant.CommonConstants;
import com.ethan.common.web.result.Result;
import com.ethan.post.dto.PostCreateDTO;
import com.ethan.post.entity.Post;
import com.ethan.post.service.PostService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/post")
@RequiredArgsConstructor
public class PostController {

    private final PostService postService;

    @GetMapping("/list")
    public Result<Page<Post>> list(
            @RequestParam(defaultValue = "1") int current,
            @RequestParam(defaultValue = "10") int size) {
        return Result.ok(postService.pageList(current, size));
    }

    @GetMapping("/{id}")
    public Result<Post> getById(@PathVariable Long id) {
        return Result.ok(postService.getById(id));
    }

    @PostMapping
    public Result<Post> create(
            @Valid @RequestBody PostCreateDTO dto,
            @RequestHeader(CommonConstants.USER_ID_HEADER) Long userId) {
        return Result.ok(postService.createPost(dto, userId));
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        postService.removeById(id);
        return Result.ok();
    }
}
