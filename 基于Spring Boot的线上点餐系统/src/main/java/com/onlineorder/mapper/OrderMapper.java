package com.onlineorder.mapper;

import com.onlineorder.entity.Order;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface OrderMapper {
    Order selectById(@Param("id") Long id);
    Order selectByOrderNo(@Param("orderNo") String orderNo);
    List<Order> selectByUserId(@Param("userId") Long userId);
    List<Order> selectByMerchantId(@Param("merchantId") Long merchantId);
    List<Order> selectAll();
    int insert(Order order);
    int update(Order order);
    int updateStatus(@Param("id") Long id, @Param("orderStatus") Integer orderStatus);
}
