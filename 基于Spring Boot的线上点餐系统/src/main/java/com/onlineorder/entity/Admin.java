package com.onlineorder.entity;

import lombok.Data;
import java.io.Serializable;
import java.time.LocalDateTime;

@Data
public class Admin implements Serializable {
    private Long id;
    private String username;       // 用户名
    private String password;       // 密码
    private String name;           // 姓名
    private Integer status;        // 状态 0-禁用 1-启用
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}
