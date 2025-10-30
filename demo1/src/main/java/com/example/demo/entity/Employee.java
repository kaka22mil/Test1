package com.example.demo.entity;

import lombok.Data;
import java.util.Date;

@Data
public class Employee {
    private Integer id;
    private String name;
    private Boolean gender;
    private Date birthday;
    private String idCard;
    private String phone;
    private String email;
    private String address;
    private String education;
    private Integer departmentId;
    private String position;
    private Date hireDate;
    private Boolean status;
    private Date createTime;
    private Date updateTime;
}