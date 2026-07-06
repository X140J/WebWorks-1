package com.course.module.course.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 课程新增/编辑 DTO
 */
@Data
public class CourseDTO {

    @NotBlank(message = "课程标题不能为空")
    private String title;

    private String description;

    private String coverImage;

    @NotNull(message = "分类不能为空")
    private Long categoryId;

    @NotBlank(message = "授课教师不能为空")
    private String teacher;

    private BigDecimal price;

    private Integer totalHours;

    private Integer studentCount;

    /**
     * 状态：0-下架 1-上架
     */
    private Integer status;
}
