package com.onlineorder.mapper;

import com.onlineorder.entity.DishCategory;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface DishCategoryMapper {
    DishCategory selectById(@Param("id") Long id);
    List<DishCategory> selectByMerchantId(@Param("merchantId") Long merchantId);
    int insert(DishCategory category);
    int update(DishCategory category);
    int delete(@Param("id") Long id);
}
