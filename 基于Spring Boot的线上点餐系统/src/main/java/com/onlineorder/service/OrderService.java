package com.onlineorder.service;

import com.onlineorder.entity.Order;
import java.util.List;

public interface OrderService {
    Order createOrder(Long userId, Long merchantId, String deliveryAddress, 
                     String contactName, String contactPhone, String remark);
    Order getOrderById(Long id);
    Order getOrderByOrderNo(String orderNo);
    List<Order> getUserOrders(Long userId);
    List<Order> getMerchantOrders(Long merchantId);
    List<Order> getAllOrders();
    void payOrder(Long orderId);
    void acceptOrder(Long orderId);
    void rejectOrder(Long orderId);
    void completeOrder(Long orderId);
}
