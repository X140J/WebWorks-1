import request from './request'
import type { CourseInfo, CourseData } from '@/types/course'
import type { ApiResponse } from './request'

/**
 * 分页查询课程列表
 */
export function getCoursePageApi(params: {
  page: number
  size: number
  title?: string
  categoryId?: number
  status?: number
}) {
  return request.get<ApiResponse<{
    records: CourseInfo[]
    total: number
    current: number
    size: number
  }>>('/courses', { params })
}

/**
 * 查询课程详情
 */
export function getCourseByIdApi(id: number) {
  return request.get<ApiResponse<CourseInfo>>(`/courses/${id}`)
}

/**
 * 搜索课程（仅上架）
 */
export function searchCoursesApi(params: {
  page: number
  size: number
  title?: string
  categoryId?: number
}) {
  return request.get<ApiResponse<{
    records: CourseInfo[]
    total: number
    current: number
    size: number
  }>>('/courses/search', { params })
}

/**
 * 新增课程
 */
export function addCourseApi(data: CourseData) {
  return request.post<ApiResponse<null>>('/courses', data)
}

/**
 * 编辑课程
 */
export function updateCourseApi(id: number, data: CourseData) {
  return request.put<ApiResponse<null>>(`/courses/${id}`, data)
}

/**
 * 删除课程
 */
export function deleteCourseApi(id: number) {
  return request.delete<ApiResponse<null>>(`/courses/${id}`)
}
