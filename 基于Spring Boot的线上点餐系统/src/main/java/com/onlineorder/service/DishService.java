package com.onlineorder.service;

import com.onlineorder.entity.Dish;
import java.util.List;

public interface DishService {
    List<Dish> getDishList(Long merchantId, Integer status);
    List<Dish> getDishByCategory(Long categoryId);
    List<Dish> searchDish(String keyword);
    List<Dish> getRecommendedDishes(Long merchantId);
    Dish getDishById(Long id);
    void addDish(Dish dish);
    void updateDish(Dish dish);
    void deleteDish(Long id);
}
