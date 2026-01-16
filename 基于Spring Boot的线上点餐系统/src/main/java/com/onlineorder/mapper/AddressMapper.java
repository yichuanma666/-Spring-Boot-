package com.onlineorder.mapper;

import com.onlineorder.entity.Address;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface AddressMapper {
    Address selectById(@Param("id") Long id);
    List<Address> selectByUserId(@Param("userId") Long userId);
    Address selectDefaultByUserId(@Param("userId") Long id);
    int insert(Address address);
    int update(Address address);
    int delete(@Param("id") Long id);
    int clearDefault(@Param("userId") Long userId);
}
