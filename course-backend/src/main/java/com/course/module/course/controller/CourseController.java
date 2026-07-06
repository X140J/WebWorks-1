package com.course.module.course.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.course.common.utils.Result;
import com.course.module.course.dto.CourseDTO;
import com.course.module.course.service.CourseService;
import com.course.module.course.vo.CourseVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

/**
 * 课程控制器
 * 处理课程相关的 CRUD 请求
 */
@Tag(name = "课程管理", description = "课程增删改查接口")
@RestController
@RequestMapping("/api/courses")
@RequiredArgsConstructor
public class CourseController {

    private final CourseService courseService;

    @Operation(summary = "分页查询课程列表")
    @GetMapping
    public Result<IPage<CourseVO>> getCoursePage(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer size,
            @RequestParam(required = false) String title,
            @RequestParam(required = false) Long categoryId,
            @RequestParam(required = false) Integer status) {
        Page<CourseVO> pageParam = new Page<>(page, size);
        IPage<CourseVO> coursePage = courseService.getCoursePage(pageParam, title, categoryId, status);
        return Result.success(coursePage);
    }

    @Operation(summary = "查询课程详情")
    @GetMapping("/{id}")
    public Result<CourseVO> getCourseById(@PathVariable Long id) {
        CourseVO courseVO = courseService.getCourseById(id);
        return Result.success(courseVO);
    }

    @Operation(summary = "条件搜索课程")
    @GetMapping("/search")
    public Result<IPage<CourseVO>> searchCourses(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer size,
            @RequestParam(required = false) String title,
            @RequestParam(required = false) Long categoryId) {
        Page<CourseVO> pageParam = new Page<>(page, size);
        IPage<CourseVO> coursePage = courseService.getCoursePage(pageParam, title, categoryId, 1);
        return Result.success(coursePage);
    }

    @Operation(summary = "新增课程")
    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public Result<Void> addCourse(@Valid @RequestBody CourseDTO courseDTO, Authentication authentication) {
        Long userId = (Long) authentication.getPrincipal();
        courseService.addCourse(courseDTO, userId);
        return Result.success("新增课程成功");
    }

    @Operation(summary = "编辑课程")
    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public Result<Void> updateCourse(@PathVariable Long id, @Valid @RequestBody CourseDTO courseDTO) {
        courseService.updateCourse(id, courseDTO);
        return Result.success("更新课程成功");
    }

    @Operation(summary = "删除课程")
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public Result<Void> deleteCourse(@PathVariable Long id) {
        courseService.deleteCourse(id);
        return Result.success("删除课程成功");
    }
}
