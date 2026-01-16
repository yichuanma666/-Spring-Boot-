package com.onlineorder.entity;

import lombok.Data;
import java.io.Serializable;
import java.time.LocalDateTime;

@Data
public class Address implements Serializable {
    private Long id;
    private Long userId;           // 用户ID
    private String name;           // 收货人姓名
    private String phone;          // 收货人电话
    private String address;        // 详细地址
    private Integer type;          // 类型 1-配送地址 2-自取地址
    private Integer isDefault;     // 是否默认 0-否 1-是
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}
