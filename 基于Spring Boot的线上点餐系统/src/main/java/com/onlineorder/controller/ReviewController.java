package com.onlineorder.controller;

import com.onlineorder.common.Result;
import com.onlineorder.entity.Review;
import com.onlineorder.service.ReviewService;
import com.onlineorder.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import javax.servlet.http.HttpServletRequest;
import java.util.List;

@RestController
@RequestMapping("/review")
public class ReviewController {
    @Autowired
    private ReviewService reviewService;

    @PostMapping("/add")
    public Result<String> addReview(HttpServletRequest request, @RequestBody Review review) {
        String token = request.getHeader("Authorization").substring(7);
        Long userId = JwtUtil.getUserId(token);
        review.setUserId(userId);
        reviewService.addReview(review);
        return Result.success("评价成功");
    }

    @GetMapping("/order/{orderId}")
    public Result<List<Review>> getReviewsByOrderId(@PathVariable Long orderId) {
        return Result.success(reviewService.getReviewsByOrderId(orderId));
    }

    @GetMapping("/merchant/{merchantId}")
    public Result<List<Review>> getReviewsByMerchantId(@PathVariable Long merchantId) {
        return Result.success(reviewService.getReviewsByMerchantId(merchantId));
    }

    @GetMapping("/dish/{dishId}")
    public Result<List<Review>> getReviewsByDishId(@PathVariable Long dishId) {
        return Result.success(reviewService.getReviewsByDishId(dishId));
    }
}
