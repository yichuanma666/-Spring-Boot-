package com.onlineorder.entity;

import lombok.Data;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class Review implements Serializable {
    private Long id;
    private Long orderId;          // 订单ID
    private Long userId;           // 用户ID
    private Long merchantId;       // 商家ID
    private Long dishId;           // 菜品ID（可为空，表示对商家的评价）
    private BigDecimal rating;    // 评分 1-5
    private String content;        // 评价内容
    private String images;         // 评价图片（多个用逗号分隔）
    private LocalDateTime createTime;
}
