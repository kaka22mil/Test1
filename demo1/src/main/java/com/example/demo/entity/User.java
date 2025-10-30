package com.example.demo.entity;

import lombok.Data;
import java.util.Date;
import java.util.List;

@Data
public class User {
    private Integer id;
    private String username;
    private String password;
    private String realName;
    private String phone;
    private String email;
    private Boolean status;
    private Date createTime;
    private Date updateTime;

    // 非数据库字段
    private List<Role> roles;
}