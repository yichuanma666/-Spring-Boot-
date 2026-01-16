package com.onlineorder.entity;

import lombok.Data;
import java.io.Serializable;
import java.time.LocalDateTime;

@Data
public class User implements Serializable {
    private Long id;
    private String phone;           // 手机号
    private String password;        // 密码
    private String nickname;        // 昵称
    private String avatar;          // 头像
    private Integer status;         // 状态 0-禁用 1-启用
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}
