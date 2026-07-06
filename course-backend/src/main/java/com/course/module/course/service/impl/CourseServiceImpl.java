package com.course.module.course.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.course.common.exception.BusinessException;
import com.course.module.course.dto.CourseDTO;
import com.course.module.course.entity.Course;
import com.course.module.course.mapper.CourseMapper;
import com.course.module.course.service.CourseService;
import com.course.module.course.vo.CourseVO;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

/**
 * 课程服务实现
 */
@Service
@RequiredArgsConstructor
public class CourseServiceImpl implements CourseService {

    private final CourseMapper courseMapper;

    @Override
    public IPage<CourseVO> getCoursePage(Page<CourseVO> page, String title, Long categoryId, Integer status) {
        return courseMapper.selectCoursePage(page, title, categoryId, status);
    }

    @Override
    public CourseVO getCourseById(Long id) {
        CourseVO courseVO = courseMapper.selectCourseDetail(id);
        if (courseVO == null) {
            throw new BusinessException("课程不存在");
        }
        return courseVO;
    }

    @Override
    public void addCourse(CourseDTO courseDTO, Long createBy) {
        Course course = new Course();
        BeanUtils.copyProperties(courseDTO, course);
        course.setCreateBy(createBy);
        course.setStudentCount(0);

        int rows = courseMapper.insert(course);
        if (rows <= 0) {
            throw new BusinessException("新增课程失败");
        }
    }

    @Override
    public void updateCourse(Long id, CourseDTO courseDTO) {
        Course course = courseMapper.selectById(id);
        if (course == null) {
            throw new BusinessException("课程不存在");
        }

        BeanUtils.copyProperties(courseDTO, course);
        course.setId(id);

        int rows = courseMapper.updateById(course);
        if (rows <= 0) {
            throw new BusinessException("更新课程失败");
        }
    }

    @Override
    public void deleteCourse(Long id) {
        Course course = courseMapper.selectById(id);
        if (course == null) {
            throw new BusinessException("课程不存在");
        }

        int rows = courseMapper.deleteById(id);
        if (rows <= 0) {
            throw new BusinessException("删除课程失败");
        }
    }
}
