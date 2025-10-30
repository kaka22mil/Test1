package com.example.demo.entity;

import lombok.Data;
import java.util.Date;
import java.util.List;

@Data
public class Role {
    private Integer id;
    private String name;
    private String description;
    private Date createTime;
    private Date updateTime;

    // 非数据库字段
    private List<Permission> permissions;
}