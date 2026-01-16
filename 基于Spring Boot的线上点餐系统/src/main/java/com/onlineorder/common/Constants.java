package com.onlineorder.common;

public class Constants {
    // 用户类型
    public static final Integer USER_TYPE_CONSUMER = 1; // 消费者
    public static final Integer USER_TYPE_MERCHANT = 2; // 商家
    public static final Integer USER_TYPE_ADMIN = 3;    // 管理员

    // 订单状态
    public static final Integer ORDER_STATUS_PENDING = 0;      // 待支付
    public static final Integer ORDER_STATUS_ACCEPTED = 1;    // 待接单
    public static final Integer ORDER_STATUS_CONFIRMED = 2;   // 已接单
    public static final Integer ORDER_STATUS_DELIVERING = 3;  // 配送中
    public static final Integer ORDER_STATUS_COMPLETED = 4;   // 已完成
    public static final Integer ORDER_STATUS_CANCELLED = -1;  // 已取消

    // 支付状态
    public static final Integer PAY_STATUS_UNPAID = 0;  // 未支付
    public static final Integer PAY_STATUS_PAID = 1;    // 已支付

    // 店铺状态
    public static final Integer MERCHANT_STATUS_ONLINE = 1;  // 营业中
    public static final Integer MERCHANT_STATUS_OFFLINE = 0; // 已打烊

    // Redis Key前缀
    public static final String REDIS_CART_PREFIX = "cart:";
    public static final String REDIS_TOKEN_PREFIX = "token:";
}
