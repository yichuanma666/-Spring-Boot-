package com.onlineorder.controller;

import com.onlineorder.common.Result;
import com.onlineorder.entity.User;
import com.onlineorder.service.UserService;
import com.onlineorder.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import javax.servlet.http.HttpServletRequest;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/user")
public class UserController {
    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public Result<Map<String, Object>> register(@RequestParam String phone, @RequestParam String password) {
        User user = userService.register(phone, password);
        String token = JwtUtil.generateToken(user.getId(), 1);
        Map<String, Object> data = new HashMap<>();
        data.put("token", token);
        data.put("user", user);
        return Result.success(data);
    }

    @PostMapping("/login")
    public Result<Map<String, Object>> login(@RequestParam String phone, @RequestParam String password) {
        String token = userService.login(phone, password);
        User user = userService.getUserInfo(JwtUtil.getUserId(token));
        Map<String, Object> data = new HashMap<>();
        data.put("token", token);
        data.put("user", user);
        return Result.success(data);
    }

    @GetMapping("/info")
    public Result<User> getUserInfo(HttpServletRequest request) {
        String token = request.getHeader("Authorization").substring(7);
        Long userId = JwtUtil.getUserId(token);
        User user = userService.getUserInfo(userId);
        return Result.success(user);
    }

    @PutMapping("/info")
    public Result<String> updateUserInfo(HttpServletRequest request, @RequestBody User user) {
        String token = request.getHeader("Authorization").substring(7);
        Long userId = JwtUtil.getUserId(token);
        user.setId(userId);
        userService.updateUserInfo(user);
        return Result.success("更新成功");
    }

    @PutMapping("/password")
    public Result<String> updatePassword(HttpServletRequest request,
                                         @RequestParam String oldPassword,
                                         @RequestParam String newPassword) {
        String token = request.getHeader("Authorization").substring(7);
        Long userId = JwtUtil.getUserId(token);
        userService.updatePassword(userId, oldPassword, newPassword);
        return Result.success("密码修改成功");
    }
}
