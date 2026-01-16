package com.onlineorder.entity;

import lombok.Data;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class Order implements Serializable {
    private Long id;
    private String orderNo;        // 订单号
    private Long userId;           // 用户ID
    private Long merchantId;       // 商家ID
    private BigDecimal totalAmount; // 订单总金额
    private BigDecimal deliveryFee; // 配送费
    private BigDecimal actualAmount; // 实付金额
    private Integer orderStatus;   // 订单状态
    private Integer payStatus;      // 支付状态
    private String deliveryAddress; // 配送地址
    private String contactName;     // 联系人姓名
    private String contactPhone;    // 联系人电话
    private String remark;          // 备注
    private LocalDateTime payTime;  // 支付时间
    private LocalDateTime acceptTime; // 接单时间
    private LocalDateTime deliveryTime; // 配送时间
    private LocalDateTime completeTime; // 完成时间
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}
