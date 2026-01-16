package com.onlineorder.service.impl;

import com.onlineorder.entity.Dish;
import com.onlineorder.mapper.DishMapper;
import com.onlineorder.service.DishService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class DishServiceImpl implements DishService {
    @Autowired
    private DishMapper dishMapper;

    @Override
    public List<Dish> getDishList(Long merchantId, Integer status) {
        return dishMapper.selectByMerchantId(merchantId, status);
    }

    @Override
    public List<Dish> getDishByCategory(Long categoryId) {
        return dishMapper.selectByCategoryId(categoryId);
    }

    @Override
    public List<Dish> searchDish(String keyword) {
        return dishMapper.selectByKeyword(keyword);
    }

    @Override
    public List<Dish> getRecommendedDishes(Long merchantId) {
        return dishMapper.selectRecommended(merchantId);
    }

    @Override
    public Dish getDishById(Long id) {
        return dishMapper.selectById(id);
    }

    @Override
    public void addDish(Dish dish) {
        dishMapper.insert(dish);
    }

    @Override
    public void updateDish(Dish dish) {
        dishMapper.update(dish);
    }

    @Override
    public void deleteDish(Long id) {
        dishMapper.delete(id);
    }
}
