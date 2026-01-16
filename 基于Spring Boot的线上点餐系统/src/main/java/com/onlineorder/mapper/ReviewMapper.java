package com.onlineorder.mapper;

import com.onlineorder.entity.Review;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface ReviewMapper {
    Review selectById(@Param("id") Long id);
    List<Review> selectByOrderId(@Param("orderId") Long orderId);
    List<Review> selectByMerchantId(@Param("merchantId") Long merchantId);
    List<Review> selectByDishId(@Param("dishId") Long dishId);
    int insert(Review review);
}
