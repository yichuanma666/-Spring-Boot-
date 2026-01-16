package com.onlineorder.mapper;

import com.onlineorder.entity.Merchant;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface MerchantMapper {
    Merchant selectByPhone(@Param("phone") String phone);
    Merchant selectById(@Param("id") Long id);
    List<Merchant> selectAll(@Param("status") Integer status);
    int insert(Merchant merchant);
    int update(Merchant merchant);
    int updateStatus(@Param("id") Long id, @Param("status") Integer status);
}
