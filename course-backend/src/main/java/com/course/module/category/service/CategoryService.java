package com.course.module.category.service;

import com.course.module.category.entity.Category;

import java.util.List;

/**
 * 分类服务接口
 */
public interface CategoryService {

    /**
     * 查询所有分类
     */
    List<Category> getAllCategories();

    /**
     * 根据ID查询分类
     */
    Category getCategoryById(Long id);

    /**
     * 新增分类
     */
    void addCategory(Category category);

    /**
     * 编辑分类
     */
    void updateCategory(Long id, Category category);

    /**
     * 删除分类
     */
    void deleteCategory(Long id);
}
