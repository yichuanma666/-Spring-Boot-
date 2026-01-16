package com.onlineorder.mapper;

import com.onlineorder.entity.Admin;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface AdminMapper {
    Admin selectByUsername(@Param("username") String username);
    Admin selectById(@Param("id") Long id);
    int insert(Admin admin);
    int update(Admin admin);
}
