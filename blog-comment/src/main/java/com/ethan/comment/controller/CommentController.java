package com.ethan.comment.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ethan.comment.entity.Comment;
import com.ethan.comment.mapper.CommentMapper;
import com.ethan.common.core.constant.CommonConstants;
import com.ethan.common.web.result.Result;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/comment")
@RequiredArgsConstructor
public class CommentController {

    private final CommentService commentService;

    @GetMapping("/list/{postId}")
    public Result<List<Comment>> listByPost(@PathVariable Long postId) {
        return Result.ok(commentService.listByPostId(postId));
    }

    @PostMapping
    public Result<Comment> create(
            @RequestBody CommentRequest request,
            @RequestHeader(CommonConstants.USER_ID_HEADER) Long userId) {
        return Result.ok(commentService.createComment(request, userId));
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        commentService.removeById(id);
        return Result.ok();
    }

    @Data
    static class CommentRequest {
        @NotNull(message = "文章ID不能为空")
        private Long postId;
        private Long parentId;
        @NotBlank(message = "评论内容不能为空")
        private String content;
    }

    @Service
    @RequiredArgsConstructor
    static class CommentService extends ServiceImpl<CommentMapper, Comment> {
        public List<Comment> listByPostId(Long postId) {
            return list(new LambdaQueryWrapper<Comment>()
                    .eq(Comment::getPostId, postId)
                    .orderByAsc(Comment::getCreateTime));
        }

        public Comment createComment(CommentRequest request, Long userId) {
            Comment comment = new Comment();
            comment.setPostId(request.getPostId());
            comment.setParentId(request.getParentId());
            comment.setContent(request.getContent());
            comment.setUserId(userId);
            save(comment);
            return comment;
        }
    }
}
