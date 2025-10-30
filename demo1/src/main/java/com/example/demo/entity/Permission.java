package com.example.demo.entity;

import lombok.Data;
import java.util.Date;

@Data
public class Permission {
    private Integer id;
    private String name;
    private String code;
    private String description;
    private Integer type;
    private Integer parentId;
    private String path;
    private String icon;
    private Integer orderNum;
    private Date createTime;
    private Date updateTime;
}