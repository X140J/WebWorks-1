package com.course.module.course.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.course.module.course.entity.Course;
import com.course.module.course.vo.CourseVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * 课程 Mapper 接口
 */
@Mapper
public interface CourseMapper extends BaseMapper<Course> {

    /**
     * 分页查询课程列表（关联分类和创建人信息）
     */
    IPage<CourseVO> selectCoursePage(Page<CourseVO> page,
                                     @Param("title") String title,
                                     @Param("categoryId") Long categoryId,
                                     @Param("status") Integer status);

    /**
     * 查询课程详情
     */
    CourseVO selectCourseDetail(@Param("id") Long id);
}
