package com.onlineorder.controller;

import com.onlineorder.common.Result;
import com.onlineorder.entity.Dish;
import com.onlineorder.service.DishService;
import com.onlineorder.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import javax.servlet.http.HttpServletRequest;
import java.util.List;

@RestController
@RequestMapping("/dish")
public class DishController {
    @Autowired
    private DishService dishService;

    @GetMapping("/list")
    public Result<List<Dish>> getDishList(@RequestParam(required = false) Long merchantId,
                                         @RequestParam(required = false) Integer status) {
        if (merchantId != null) {
            return Result.success(dishService.getDishList(merchantId, status));
        }
        return Result.success(null);
    }

    @GetMapping("/category/{categoryId}")
    public Result<List<Dish>> getDishByCategory(@PathVariable Long categoryId) {
        return Result.success(dishService.getDishByCategory(categoryId));
    }

    @GetMapping("/search")
    public Result<List<Dish>> searchDish(@RequestParam String keyword) {
        return Result.success(dishService.searchDish(keyword));
    }

    @GetMapping("/recommended")
    public Result<List<Dish>> getRecommendedDishes(@RequestParam Long merchantId) {
        return Result.success(dishService.getRecommendedDishes(merchantId));
    }

    @GetMapping("/{id}")
    public Result<Dish> getDishById(@PathVariable Long id) {
        return Result.success(dishService.getDishById(id));
    }

    @PostMapping("/add")
    public Result<String> addDish(HttpServletRequest request, @RequestBody Dish dish) {
        String token = request.getHeader("Authorization").substring(7);
        if (JwtUtil.getUserType(token) != 2) {
            return Result.error("无权限");
        }
        dishService.addDish(dish);
        return Result.success("添加成功");
    }

    @PutMapping("/update")
    public Result<String> updateDish(HttpServletRequest request, @RequestBody Dish dish) {
        String token = request.getHeader("Authorization").substring(7);
        if (JwtUtil.getUserType(token) != 2) {
            return Result.error("无权限");
        }
        dishService.updateDish(dish);
        return Result.success("更新成功");
    }

    @DeleteMapping("/{id}")
    public Result<String> deleteDish(HttpServletRequest request, @PathVariable Long id) {
        String token = request.getHeader("Authorization").substring(7);
        if (JwtUtil.getUserType(token) != 2) {
            return Result.error("无权限");
        }
        dishService.deleteDish(id);
        return Result.success("删除成功");
    }
}
