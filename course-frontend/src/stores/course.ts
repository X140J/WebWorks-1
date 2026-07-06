import { defineStore } from 'pinia'
import { ref } from 'vue'
import type { CourseInfo, CourseQuery } from '@/types/course'
import type { CategoryInfo } from '@/types/category'

/**
 * 课程状态管理
 */
export const useCourseStore = defineStore('course', () => {
  // 课程列表
  const courseList = ref<CourseInfo[]>([])
  const total = ref(0)
  const loading = ref(false)

  // 当前查询参数
  const queryParams = ref<CourseQuery>({
    page: 1,
    size: 10,
  })

  // 分类列表
  const categories = ref<CategoryInfo[]>([])

  /**
   * 设置课程列表
   */
  function setCourseList(list: CourseInfo[], totalCount: number) {
    courseList.value = list
    total.value = totalCount
  }

  /**
   * 设置查询参数
   */
  function setQueryParams(params: Partial<CourseQuery>) {
    queryParams.value = { ...queryParams.value, ...params }
  }

  /**
   * 设置分类列表
   */
  function setCategories(list: CategoryInfo[]) {
    categories.value = list
  }

  return {
    courseList,
    total,
    loading,
    queryParams,
    categories,
    setCourseList,
    setQueryParams,
    setCategories,
  }
})
