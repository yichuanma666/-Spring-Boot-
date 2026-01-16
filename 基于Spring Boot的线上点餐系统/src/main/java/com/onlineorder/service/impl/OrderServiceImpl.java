package com.onlineorder.service.impl;

import com.onlineorder.common.Constants;
import com.onlineorder.entity.*;
import com.onlineorder.mapper.*;
import com.onlineorder.service.CartService;
import com.onlineorder.service.OrderService;
import com.onlineorder.util.OrderNoUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class OrderServiceImpl implements OrderService {
    @Autowired
    private OrderMapper orderMapper;
    @Autowired
    private OrderItemMapper orderItemMapper;
    @Autowired
    private DishMapper dishMapper;
    @Autowired
    private MerchantMapper merchantMapper;
    @Autowired
    private CartService cartService;

    @Override
    @Transactional
    public Order createOrder(Long userId, Long merchantId, String deliveryAddress,
                            String contactName, String contactPhone, String remark) {
        // 获取购物车
        List<CartItem> cartItems = cartService.getCart(userId);
        if (cartItems.isEmpty()) {
            throw new RuntimeException("购物车为空");
        }

        // 获取商家信息
        Merchant merchant = merchantMapper.selectById(merchantId);
        if (merchant == null || merchant.getStatus() == 0) {
            throw new RuntimeException("商家不存在或已打烊");
        }

        // 计算总金额
        BigDecimal totalAmount = BigDecimal.ZERO;
        for (CartItem item : cartItems) {
            Dish dish = dishMapper.selectById(item.getDishId());
            if (dish == null || dish.getStatus() == 0) {
                throw new RuntimeException("菜品不存在或已下架");
            }
            if (dish.getStock() < item.getQuantity()) {
                throw new RuntimeException("菜品库存不足");
            }
            BigDecimal price = dish.getDiscountPrice() != null ? dish.getDiscountPrice() : dish.getPrice();
            totalAmount = totalAmount.add(price.multiply(new BigDecimal(item.getQuantity())));
        }

        // 检查起送价
        if (totalAmount.compareTo(merchant.getMinOrderPrice()) < 0) {
            throw new RuntimeException("未达到起送价：" + merchant.getMinOrderPrice());
        }

        // 创建订单
        Order order = new Order();
        order.setOrderNo(OrderNoUtil.generateOrderNo());
        order.setUserId(userId);
        order.setMerchantId(merchantId);
        order.setTotalAmount(totalAmount);
        order.setDeliveryFee(merchant.getDeliveryFee());
        order.setActualAmount(totalAmount.add(merchant.getDeliveryFee()));
        order.setOrderStatus(Constants.ORDER_STATUS_PENDING);
        order.setPayStatus(Constants.PAY_STATUS_UNPAID);
        order.setDeliveryAddress(deliveryAddress);
        order.setContactName(contactName);
        order.setContactPhone(contactPhone);
        order.setRemark(remark);
        orderMapper.insert(order);

        // 创建订单项
        for (CartItem cartItem : cartItems) {
            Dish dish = dishMapper.selectById(cartItem.getDishId());
            BigDecimal price = dish.getDiscountPrice() != null ? dish.getDiscountPrice() : dish.getPrice();
            
            OrderItem orderItem = new OrderItem();
            orderItem.setOrderId(order.getId());
            orderItem.setDishId(cartItem.getDishId());
            orderItem.setDishName(cartItem.getDishName());
            orderItem.setDishImage(cartItem.getDishImage());
            orderItem.setPrice(price);
            orderItem.setQuantity(cartItem.getQuantity());
            orderItem.setSubtotal(price.multiply(new BigDecimal(cartItem.getQuantity())));
            orderItemMapper.insert(orderItem);

            // 更新库存
            dishMapper.updateStock(cartItem.getDishId(), cartItem.getQuantity());
        }

        // 清空购物车
        cartService.clearCart(userId);

        return order;
    }

    @Override
    public Order getOrderById(Long id) {
        return orderMapper.selectById(id);
    }

    @Override
    public Order getOrderByOrderNo(String orderNo) {
        return orderMapper.selectByOrderNo(orderNo);
    }

    @Override
    public List<Order> getUserOrders(Long userId) {
        return orderMapper.selectByUserId(userId);
    }

    @Override
    public List<Order> getMerchantOrders(Long merchantId) {
        return orderMapper.selectByMerchantId(merchantId);
    }

    @Override
    public List<Order> getAllOrders() {
        return orderMapper.selectAll();
    }

    @Override
    @Transactional
    public void payOrder(Long orderId) {
        Order order = orderMapper.selectById(orderId);
        if (order == null) {
            throw new RuntimeException("订单不存在");
        }
        if (order.getPayStatus() == Constants.PAY_STATUS_PAID) {
            throw new RuntimeException("订单已支付");
        }
        order.setPayStatus(Constants.PAY_STATUS_PAID);
        order.setOrderStatus(Constants.ORDER_STATUS_ACCEPTED);
        order.setPayTime(LocalDateTime.now());
        orderMapper.update(order);
    }

    @Override
    @Transactional
    public void acceptOrder(Long orderId) {
        Order order = orderMapper.selectById(orderId);
        if (order == null) {
            throw new RuntimeException("订单不存在");
        }
        if (order.getOrderStatus() != Constants.ORDER_STATUS_ACCEPTED) {
            throw new RuntimeException("订单状态不正确");
        }
        order.setOrderStatus(Constants.ORDER_STATUS_CONFIRMED);
        order.setAcceptTime(LocalDateTime.now());
        orderMapper.update(order);
    }

    @Override
    @Transactional
    public void rejectOrder(Long orderId) {
        Order order = orderMapper.selectById(orderId);
        if (order == null) {
            throw new RuntimeException("订单不存在");
        }
        order.setOrderStatus(Constants.ORDER_STATUS_CANCELLED);
        orderMapper.update(order);
    }

    @Override
    @Transactional
    public void completeOrder(Long orderId) {
        Order order = orderMapper.selectById(orderId);
        if (order == null) {
            throw new RuntimeException("订单不存在");
        }
        order.setOrderStatus(Constants.ORDER_STATUS_COMPLETED);
        order.setCompleteTime(LocalDateTime.now());
        orderMapper.update(order);
    }
}
