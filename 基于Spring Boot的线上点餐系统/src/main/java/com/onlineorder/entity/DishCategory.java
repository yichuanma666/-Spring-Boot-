package com.onlineorder.entity;

import lombok.Data;
import java.io.Serializable;
import java.time.LocalDateTime;

@Data
public class DishCategory implements Serializable {
    private Long id;
    private Long merchantId;       // 商家ID
    private String name;           // 分类名称
    private Integer sort;          // 排序
    private Integer status;        // 状态 0-禁用 1-启用
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}
