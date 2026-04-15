package com.ethan.user.controller;

import com.ethan.common.core.constant.CommonConstants;
import com.ethan.common.web.result.Result;
import com.ethan.user.entity.User;
import com.ethan.user.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping("/{id}")
    public Result<User> getById(@PathVariable Long id) {
        return Result.ok(userService.getById(id));
    }

    @GetMapping("/info")
    public Result<User> getCurrentUser(@RequestHeader(CommonConstants.USER_ID_HEADER) Long userId) {
        return Result.ok(userService.getById(userId));
    }
}
