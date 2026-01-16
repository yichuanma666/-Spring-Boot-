package com.onlineorder.controller;

import com.onlineorder.common.Result;
import com.onlineorder.entity.Merchant;
import com.onlineorder.entity.Order;
import com.onlineorder.service.MerchantService;
import com.onlineorder.service.OrderService;
import com.onlineorder.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import javax.servlet.http.HttpServletRequest;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/merchant")
public class MerchantController {
    @Autowired
    private MerchantService merchantService;
    @Autowired
    private OrderService orderService;

    @PostMapping("/register")
    public Result<Map<String, Object>> register(@RequestParam String phone,
                                                @RequestParam String password,
                                                @RequestParam String name) {
        Merchant merchant = merchantService.register(phone, password, name);
        String token = JwtUtil.generateToken(merchant.getId(), 2);
        Map<String, Object> data = new HashMap<>();
        data.put("token", token);
        data.put("merchant", merchant);
        return Result.success(data);
    }

    @PostMapping("/login")
    public Result<Map<String, Object>> login(@RequestParam String phone, @RequestParam String password) {
        String token = merchantService.login(phone, password);
        Merchant merchant = merchantService.getMerchantInfo(JwtUtil.getUserId(token));
        Map<String, Object> data = new HashMap<>();
        data.put("token", token);
        data.put("merchant", merchant);
        return Result.success(data);
    }

    @GetMapping("/list")
    public Result<List<Merchant>> getAllMerchants(@RequestParam(required = false) Integer status) {
        return Result.success(merchantService.getAllMerchants(status));
    }

    @GetMapping("/info")
    public Result<Merchant> getMerchantInfo(HttpServletRequest request) {
        String token = request.getHeader("Authorization").substring(7);
        Long merchantId = JwtUtil.getUserId(token);
        Merchant merchant = merchantService.getMerchantInfo(merchantId);
        return Result.success(merchant);
    }

    @PutMapping("/info")
    public Result<String> updateMerchantInfo(HttpServletRequest request, @RequestBody Merchant merchant) {
        String token = request.getHeader("Authorization").substring(7);
        Long merchantId = JwtUtil.getUserId(token);
        merchant.setId(merchantId);
        merchantService.updateMerchantInfo(merchant);
        return Result.success("更新成功");
    }

    @PutMapping("/status")
    public Result<String> updateStatus(HttpServletRequest request, @RequestParam Integer status) {
        String token = request.getHeader("Authorization").substring(7);
        Long merchantId = JwtUtil.getUserId(token);
        merchantService.updateStatus(merchantId, status);
        return Result.success("状态更新成功");
    }

    @GetMapping("/orders")
    public Result<List<Order>> getMerchantOrders(HttpServletRequest request) {
        String token = request.getHeader("Authorization").substring(7);
        Long merchantId = JwtUtil.getUserId(token);
        return Result.success(orderService.getMerchantOrders(merchantId));
    }
}
