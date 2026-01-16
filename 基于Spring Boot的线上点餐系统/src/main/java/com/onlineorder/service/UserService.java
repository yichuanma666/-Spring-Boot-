package com.onlineorder.service;

import com.onlineorder.entity.User;

public interface UserService {
    User register(String phone, String password);
    String login(String phone, String password);
    User getUserInfo(Long userId);
    void updateUserInfo(User user);
    void updatePassword(Long userId, String oldPassword, String newPassword);
}
