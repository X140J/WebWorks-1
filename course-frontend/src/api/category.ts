import request from './request'
import type { CategoryInfo, CategoryData } from '@/types/category'
import type { ApiResponse } from './request'

/**
 * 查询所有分类
 */
export function getAllCategoriesApi() {
  return request.get<ApiResponse<CategoryInfo[]>>('/categories')
}

/**
 * 新增分类
 */
export function addCategoryApi(data: CategoryData) {
  return request.post<ApiResponse<null>>('/categories', data)
}

/**
 * 编辑分类
 */
export function updateCategoryApi(id: number, data: CategoryData) {
  return request.put<ApiResponse<null>>(`/categories/${id}`, data)
}

/**
 * 删除分类
 */
export function deleteCategoryApi(id: number) {
  return request.delete<ApiResponse<null>>(`/categories/${id}`)
}
