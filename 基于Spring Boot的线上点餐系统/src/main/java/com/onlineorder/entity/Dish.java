package com.onlineorder.entity;

import lombok.Data;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class Dish implements Serializable {
    private Long id;
    private Long merchantId;       // 商家ID
    private Long categoryId;       // 分类ID
    private String name;           // 菜品名称
    private String image;          // 菜品图片
    private String description;    // 菜品描述
    private BigDecimal price;      // 原价
    private BigDecimal discountPrice; // 折扣价
    private Integer stock;         // 库存
    private Integer sales;         // 销量
    private BigDecimal rating;    // 评分
    private Integer isRecommended; // 是否推荐 0-否 1-是
    private Integer status;        // 状态 0-下架 1-上架
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}
