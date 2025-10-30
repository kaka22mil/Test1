package com.example.demo.entity;
import lombok.Data;
import java.time.LocalDateTime;

@Data
public class Announcement {
    private Integer id;
    private String title;
    private String content;
    private Integer publisherId;
    private LocalDateTime publishTime;
    private Integer status; // 0:草稿,1:已发布
    private Integer isTop;  // 0:否,1:是
    private LocalDateTime createTime;
    private LocalDateTime updateTime;

    // 关联字段
    private String publisherName;
}