package com.onlineorder.controller;

import com.onlineorder.common.Result;
import com.onlineorder.entity.Admin;
import com.onlineorder.mapper.AdminMapper;
import com.onlineorder.util.JwtUtil;
import com.onlineorder.util.PasswordUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/admin")
public class AdminController {
    @Autowired
    private AdminMapper adminMapper;

    @PostMapping("/login")
    public Result<Map<String, Object>> login(@RequestParam String username, @RequestParam String password) {
        Admin admin = adminMapper.selectByUsername(username);
        if (admin == null || !PasswordUtil.matches(password, admin.getPassword())) {
            return Result.error("用户名或密码错误");
        }
        if (admin.getStatus() == 0) {
            return Result.error("账号已被禁用");
        }
        String token = JwtUtil.generateToken(admin.getId(), 3);
        Map<String, Object> data = new HashMap<>();
        data.put("token", token);
        data.put("admin", admin);
        return Result.success(data);
    }

    @GetMapping("/info")
    public Result<Admin> getAdminInfo(@RequestHeader("Authorization") String token) {
        token = token.substring(7);
        Long adminId = JwtUtil.getUserId(token);
        Admin admin = adminMapper.selectById(adminId);
        return Result.success(admin);
    }
}
