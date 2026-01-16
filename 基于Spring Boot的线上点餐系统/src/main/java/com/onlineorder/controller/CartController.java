package com.onlineorder.controller;

import com.onlineorder.common.Result;
import com.onlineorder.entity.CartItem;
import com.onlineorder.service.CartService;
import com.onlineorder.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import javax.servlet.http.HttpServletRequest;
import java.util.List;

@RestController
@RequestMapping("/cart")
public class CartController {
    @Autowired
    private CartService cartService;

    @PostMapping("/add")
    public Result<String> addToCart(HttpServletRequest request, @RequestBody CartItem item) {
        String token = request.getHeader("Authorization").substring(7);
        Long userId = JwtUtil.getUserId(token);
        cartService.addToCart(userId, item);
        return Result.success("添加成功");
    }

    @GetMapping("/list")
    public Result<List<CartItem>> getCart(HttpServletRequest request) {
        String token = request.getHeader("Authorization").substring(7);
        Long userId = JwtUtil.getUserId(token);
        List<CartItem> items = cartService.getCart(userId);
        return Result.success(items);
    }

    @PutMapping("/update")
    public Result<String> updateQuantity(HttpServletRequest request,
                                        @RequestParam Long dishId,
                                        @RequestParam Integer quantity) {
        String token = request.getHeader("Authorization").substring(7);
        Long userId = JwtUtil.getUserId(token);
        cartService.updateQuantity(userId, dishId, quantity);
        return Result.success("更新成功");
    }

    @DeleteMapping("/remove")
    public Result<String> removeFromCart(HttpServletRequest request, @RequestParam Long dishId) {
        String token = request.getHeader("Authorization").substring(7);
        Long userId = JwtUtil.getUserId(token);
        cartService.removeFromCart(userId, dishId);
        return Result.success("删除成功");
    }

    @DeleteMapping("/clear")
    public Result<String> clearCart(HttpServletRequest request) {
        String token = request.getHeader("Authorization").substring(7);
        Long userId = JwtUtil.getUserId(token);
        cartService.clearCart(userId);
        return Result.success("清空成功");
    }
}
