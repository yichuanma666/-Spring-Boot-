package com.onlineorder.service;

import com.onlineorder.entity.Review;
import java.util.List;

public interface ReviewService {
    void addReview(Review review);
    List<Review> getReviewsByOrderId(Long orderId);
    List<Review> getReviewsByMerchantId(Long merchantId);
    List<Review> getReviewsByDishId(Long dishId);
}
