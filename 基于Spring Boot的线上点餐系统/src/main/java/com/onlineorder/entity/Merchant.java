package com.onlineorder.entity;

import lombok.Data;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Data
public class Merchant implements Serializable {
    private Long id;
    private String phone;           // 手机号
    private String password;        // 密码
    private String name;           // 店铺名称
    private String logo;           // 店铺logo
    private String description;    // 店铺描述
    private String address;         // 店铺地址
    private String deliveryRange;  // 配送范围（公里）
    private BigDecimal deliveryFee; // 配送费
    private BigDecimal minOrderPrice; // 起送价
    private LocalTime openTime;    // 营业开始时间
    private LocalTime closeTime;   // 营业结束时间
    private Integer status;        // 状态 0-离线 1-在线
    private String announcement;   // 商家公告
    private BigDecimal rating;     // 评分
    private Integer salesCount;    // 销量
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}
