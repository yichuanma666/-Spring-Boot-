package com.onlineorder.mapper;

import com.onlineorder.entity.Dish;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface DishMapper {
    Dish selectById(@Param("id") Long id);
    List<Dish> selectByMerchantId(@Param("merchantId") Long merchantId, @Param("status") Integer status);
    List<Dish> selectByCategoryId(@Param("categoryId") Long categoryId);
    List<Dish> selectByKeyword(@Param("keyword") String keyword);
    List<Dish> selectRecommended(@Param("merchantId") Long merchantId);
    int insert(Dish dish);
    int update(Dish dish);
    int updateStock(@Param("id") Long id, @Param("quantity") Integer quantity);
    int updateSales(@Param("id") Long id, @Param("quantity") Integer quantity);
    int delete(@Param("id") Long id);
}
