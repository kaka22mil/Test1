package com.example.demo.entity;

import lombok.Data;
import java.util.Date;

@Data
public class Department {
    private Integer id;
    private String name;
    private Integer parentId;
    private Integer managerId;
    private Integer orderNum;
    private Boolean status;
    private Date createTime;
    private Date updateTime;
}