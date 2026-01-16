package com.onlineorder.service;

import com.onlineorder.entity.CartItem;
import java.util.List;

public interface CartService {
    void addToCart(Long userId, CartItem item);
    List<CartItem> getCart(Long userId);
    void updateQuantity(Long userId, Long dishId, Integer quantity);
    void removeFromCart(Long userId, Long dishId);
    void clearCart(Long userId);
}
