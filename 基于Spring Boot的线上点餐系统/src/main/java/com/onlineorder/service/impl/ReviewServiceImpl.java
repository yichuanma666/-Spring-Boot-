package com.onlineorder.service.impl;

import com.onlineorder.entity.Review;
import com.onlineorder.mapper.ReviewMapper;
import com.onlineorder.service.ReviewService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ReviewServiceImpl implements ReviewService {
    @Autowired
    private ReviewMapper reviewMapper;

    @Override
    public void addReview(Review review) {
        reviewMapper.insert(review);
    }

    @Override
    public List<Review> getReviewsByOrderId(Long orderId) {
        return reviewMapper.selectByOrderId(orderId);
    }

    @Override
    public List<Review> getReviewsByMerchantId(Long merchantId) {
        return reviewMapper.selectByMerchantId(merchantId);
    }

    @Override
    public List<Review> getReviewsByDishId(Long dishId) {
        return reviewMapper.selectByDishId(dishId);
    }
}
