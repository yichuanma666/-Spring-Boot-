package com.onlineorder.service.impl;

import com.onlineorder.common.Constants;
import com.onlineorder.entity.User;
import com.onlineorder.mapper.UserMapper;
import com.onlineorder.service.UserService;
import com.onlineorder.util.JwtUtil;
import com.onlineorder.util.PasswordUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {
    @Autowired
    private UserMapper userMapper;

    @Override
    public User register(String phone, String password) {
        User existUser = userMapper.selectByPhone(phone);
        if (existUser != null) {
            throw new RuntimeException("该手机号已注册");
        }
        User user = new User();
        user.setPhone(phone);
        user.setPassword(PasswordUtil.encode(password));
        user.setStatus(1);
        userMapper.insert(user);
        return user;
    }

    @Override
    public String login(String phone, String password) {
        User user = userMapper.selectByPhone(phone);
        if (user == null || !PasswordUtil.matches(password, user.getPassword())) {
            throw new RuntimeException("手机号或密码错误");
        }
        if (user.getStatus() == 0) {
            throw new RuntimeException("账号已被禁用");
        }
        return JwtUtil.generateToken(user.getId(), Constants.USER_TYPE_CONSUMER);
    }

    @Override
    public User getUserInfo(Long userId) {
        return userMapper.selectById(userId);
    }

    @Override
    public void updateUserInfo(User user) {
        userMapper.update(user);
    }

    @Override
    public void updatePassword(Long userId, String oldPassword, String newPassword) {
        User user = userMapper.selectById(userId);
        if (!PasswordUtil.matches(oldPassword, user.getPassword())) {
            throw new RuntimeException("原密码错误");
        }
        userMapper.updatePassword(userId, PasswordUtil.encode(newPassword));
    }
}
