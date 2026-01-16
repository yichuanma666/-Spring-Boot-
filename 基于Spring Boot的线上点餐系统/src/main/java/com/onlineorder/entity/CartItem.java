package com.onlineorder.entity;

import lombok.Data;
import java.io.Serializable;
import java.math.BigDecimal;

@Data
public class CartItem implements Serializable {
    private Long dishId;           // 菜品ID
    private String dishName;       // 菜品名称
    private String dishImage;      // 菜品图片
    private BigDecimal price;      // 单价
    private Integer quantity;      // 数量
    private Long merchantId;       // 商家ID
}
