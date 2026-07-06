package com.course.config;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.course.common.utils.Result;
import com.course.module.category.entity.Category;
import com.course.module.category.mapper.CategoryMapper;
import com.course.module.course.entity.Course;
import com.course.module.course.mapper.CourseMapper;
import com.course.module.user.entity.User;
import com.course.module.user.mapper.UserMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

/**
 * 仪表盘控制器
 * 提供数据统计概览接口
 */
@Tag(name = "数据统计", description = "仪表盘统计数据接口")
@RestController
@RequestMapping("/api/dashboard")
@RequiredArgsConstructor
public class DashboardController {

    private final CourseMapper courseMapper;
    private final UserMapper userMapper;
    private final CategoryMapper categoryMapper;

    @Operation(summary = "获取统计数据")
    @GetMapping("/statistics")
    public Result<Map<String, Object>> getStatistics() {
        Map<String, Object> statistics = new HashMap<>();

        // 课程总数
        Long totalCourses = courseMapper.selectCount(null);
        statistics.put("totalCourses", totalCourses);

        // 用户总数
        Long totalUsers = userMapper.selectCount(null);
        statistics.put("totalUsers", totalUsers);

        // 分类总数
        Long totalCategories = categoryMapper.selectCount(null);
        statistics.put("totalCategories", totalCategories);

        // 今日新增课程
        LocalDateTime todayStart = LocalDateTime.now().withHour(0).withMinute(0).withSecond(0).withNano(0);
        Long todayNewCourses = courseMapper.selectCount(
                new LambdaQueryWrapper<Course>()
                        .ge(Course::getCreateTime, todayStart)
        );
        statistics.put("todayNewCourses", todayNewCourses);

        // 上架课程数
        Long onlineCourses = courseMapper.selectCount(
                new LambdaQueryWrapper<Course>()
                        .eq(Course::getStatus, 1)
        );
        statistics.put("onlineCourses", onlineCourses);

        // 学生总数（所有课程的 student_count 之和）
        // 使用聚合查询，这里简化处理
        statistics.put("totalStudents", 0);

        return Result.success(statistics);
    }
}
