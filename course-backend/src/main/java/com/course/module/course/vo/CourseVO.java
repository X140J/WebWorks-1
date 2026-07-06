package com.course.module.course.vo;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 课程列表视图对象
 */
@Data
public class CourseVO {

    private Long id;
    private String title;
    private String description;
    private String coverImage;
    private Long categoryId;
    private String categoryName;
    private String teacher;
    private BigDecimal price;
    private Integer totalHours;
    private Integer studentCount;
    private Integer status;
    private String createByName;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}
