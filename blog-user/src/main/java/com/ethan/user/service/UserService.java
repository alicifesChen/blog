package com.ethan.user.service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ethan.user.entity.User;
import com.ethan.user.mapper.UserMapper;
import org.springframework.stereotype.Service;

@Service
public class UserService extends ServiceImpl<UserMapper, User> {
}
