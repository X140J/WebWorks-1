package com.course.module.course.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.course.module.course.dto.CourseDTO;
import com.course.module.course.vo.CourseVO;

/**
 * 课程服务接口
 */
public interface CourseService {

    /**
     * 分页查询课程列表
     */
    IPage<CourseVO> getCoursePage(Page<CourseVO> page, String title, Long categoryId, Integer status);

    /**
     * 查询课程详情
     */
    CourseVO getCourseById(Long id);

    /**
     * 新增课程
     */
    void addCourse(CourseDTO courseDTO, Long createBy);

    /**
     * 编辑课程
     */
    void updateCourse(Long id, CourseDTO courseDTO);

    /**
     * 删除课程
     */
    void deleteCourse(Long id);
}
