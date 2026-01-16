package com.onlineorder.service.impl;

import com.onlineorder.common.Constants;
import com.onlineorder.entity.CartItem;
import com.onlineorder.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
public class CartServiceImpl implements CartService {
    @Autowired
    private RedisTemplate<String, Object> redisTemplate;

    @Override
    public void addToCart(Long userId, CartItem item) {
        String key = Constants.REDIS_CART_PREFIX + userId;
        CartItem existing = (CartItem) redisTemplate.opsForHash().get(key, item.getDishId().toString());
        if (existing != null) {
            existing.setQuantity(existing.getQuantity() + item.getQuantity());
            redisTemplate.opsForHash().put(key, item.getDishId().toString(), existing);
        } else {
            redisTemplate.opsForHash().put(key, item.getDishId().toString(), item);
        }
    }

    @Override
    public List<CartItem> getCart(Long userId) {
        String key = Constants.REDIS_CART_PREFIX + userId;
        Map<Object, Object> map = redisTemplate.opsForHash().entries(key);
        List<CartItem> items = new ArrayList<>();
        for (Object value : map.values()) {
            items.add((CartItem) value);
        }
        return items;
    }

    @Override
    public void updateQuantity(Long userId, Long dishId, Integer quantity) {
        String key = Constants.REDIS_CART_PREFIX + userId;
        CartItem item = (CartItem) redisTemplate.opsForHash().get(key, dishId.toString());
        if (item != null) {
            item.setQuantity(quantity);
            redisTemplate.opsForHash().put(key, dishId.toString(), item);
        }
    }

    @Override
    public void removeFromCart(Long userId, Long dishId) {
        String key = Constants.REDIS_CART_PREFIX + userId;
        redisTemplate.opsForHash().delete(key, dishId.toString());
    }

    @Override
    public void clearCart(Long userId) {
        String key = Constants.REDIS_CART_PREFIX + userId;
        redisTemplate.delete(key);
    }
}
