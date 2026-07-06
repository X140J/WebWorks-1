package com.course.module.category.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.course.common.exception.BusinessException;
import com.course.module.category.entity.Category;
import com.course.module.category.mapper.CategoryMapper;
import com.course.module.category.service.CategoryService;
import com.course.module.course.entity.Course;
import com.course.module.course.mapper.CourseMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 分类服务实现
 */
@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private final CategoryMapper categoryMapper;
    private final CourseMapper courseMapper;

    @Override
    public List<Category> getAllCategories() {
        return categoryMapper.selectList(
                new LambdaQueryWrapper<Category>()
                        .orderByAsc(Category::getSortOrder)
                        .orderByAsc(Category::getId)
        );
    }

    @Override
    public Category getCategoryById(Long id) {
        Category category = categoryMapper.selectById(id);
        if (category == null) {
            throw new BusinessException("分类不存在");
        }
        return category;
    }

    @Override
    public void addCategory(Category category) {
        // 检查分类名称是否已存在
        Category existCategory = categoryMapper.selectOne(
                new LambdaQueryWrapper<Category>()
                        .eq(Category::getName, category.getName())
        );
        if (existCategory != null) {
            throw new BusinessException("分类名称已存在");
        }

        if (category.getSortOrder() == null) {
            category.setSortOrder(0);
        }

        int rows = categoryMapper.insert(category);
        if (rows <= 0) {
            throw new BusinessException("新增分类失败");
        }
    }

    @Override
    public void updateCategory(Long id, Category category) {
        Category existCategory = categoryMapper.selectById(id);
        if (existCategory == null) {
            throw new BusinessException("分类不存在");
        }

        // 检查分类名称是否与其他分类冲突
        Category nameConflict = categoryMapper.selectOne(
                new LambdaQueryWrapper<Category>()
                        .eq(Category::getName, category.getName())
                        .ne(Category::getId, id)
        );
        if (nameConflict != null) {
            throw new BusinessException("分类名称已存在");
        }

        category.setId(id);
        int rows = categoryMapper.updateById(category);
        if (rows <= 0) {
            throw new BusinessException("更新分类失败");
        }
    }

    @Override
    public void deleteCategory(Long id) {
        Category category = categoryMapper.selectById(id);
        if (category == null) {
            throw new BusinessException("分类不存在");
        }

        // 检查分类下是否有课程
        Long courseCount = courseMapper.selectCount(
                new LambdaQueryWrapper<Course>()
                        .eq(Course::getCategoryId, id)
        );
        if (courseCount > 0) {
            throw new BusinessException("该分类下还有 " + courseCount + " 门课程，无法删除");
        }

        int rows = categoryMapper.deleteById(id);
        if (rows <= 0) {
            throw new BusinessException("删除分类失败");
        }
    }
}
