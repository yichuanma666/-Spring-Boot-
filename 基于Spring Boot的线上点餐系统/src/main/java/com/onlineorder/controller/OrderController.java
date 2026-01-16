package com.onlineorder.controller;

import com.onlineorder.common.Result;
import com.onlineorder.entity.Order;
import com.onlineorder.entity.OrderItem;
import com.onlineorder.mapper.OrderItemMapper;
import com.onlineorder.service.OrderService;
import com.onlineorder.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import javax.servlet.http.HttpServletRequest;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/order")
public class OrderController {
    @Autowired
    private OrderService orderService;
    @Autowired
    private OrderItemMapper orderItemMapper;

    @PostMapping("/create")
    public Result<Order> createOrder(HttpServletRequest request,
                                    @RequestParam Long merchantId,
                                    @RequestParam String deliveryAddress,
                                    @RequestParam String contactName,
                                    @RequestParam String contactPhone,
                                    @RequestParam(required = false) String remark) {
        String token = request.getHeader("Authorization").substring(7);
        Long userId = JwtUtil.getUserId(token);
        Order order = orderService.createOrder(userId, merchantId, deliveryAddress, contactName, contactPhone, remark);
        return Result.success(order);
    }

    @GetMapping("/{id}")
    public Result<Map<String, Object>> getOrderById(@PathVariable Long id) {
        Order order = orderService.getOrderById(id);
        List<OrderItem> items = orderItemMapper.selectByOrderId(id);
        Map<String, Object> data = new HashMap<>();
        data.put("order", order);
        data.put("items", items);
        return Result.success(data);
    }

    @GetMapping("/list")
    public Result<List<Order>> getUserOrders(HttpServletRequest request) {
        String token = request.getHeader("Authorization").substring(7);
        Long userId = JwtUtil.getUserId(token);
        List<Order> orders = orderService.getUserOrders(userId);
        return Result.success(orders);
    }

    @PostMapping("/pay/{id}")
    public Result<String> payOrder(@PathVariable Long id) {
        orderService.payOrder(id);
        return Result.success("支付成功");
    }

    @PostMapping("/accept/{id}")
    public Result<String> acceptOrder(HttpServletRequest request, @PathVariable Long id) {
        String token = request.getHeader("Authorization").substring(7);
        if (JwtUtil.getUserType(token) != 2) {
            return Result.error("无权限");
        }
        orderService.acceptOrder(id);
        return Result.success("接单成功");
    }

    @PostMapping("/reject/{id}")
    public Result<String> rejectOrder(HttpServletRequest request, @PathVariable Long id) {
        String token = request.getHeader("Authorization").substring(7);
        if (JwtUtil.getUserType(token) != 2) {
            return Result.error("无权限");
        }
        orderService.rejectOrder(id);
        return Result.success("拒单成功");
    }

    @PostMapping("/complete/{id}")
    public Result<String> completeOrder(HttpServletRequest request, @PathVariable Long id) {
        String token = request.getHeader("Authorization").substring(7);
        if (JwtUtil.getUserType(token) != 2) {
            return Result.error("无权限");
        }
        orderService.completeOrder(id);
        return Result.success("订单完成");
    }
}
