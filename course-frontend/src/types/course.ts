/** 课程信息 */
export interface CourseInfo {
  id: number
  title: string
  description: string
  coverImage: string
  categoryId: number
  categoryName: string
  teacher: string
  price: number
  totalHours: number
  studentCount: number
  status: number
  createByName: string
  createTime: string
  updateTime: string
}

/** 课程新增/编辑参数 */
export interface CourseData {
  title: string
  description: string
  coverImage: string
  categoryId: number
  teacher: string
  price: number
  totalHours: number
  studentCount: number
  status: number
}

/** 课程分页查询参数 */
export interface CourseQuery {
  page: number
  size: number
  title?: string
  categoryId?: number
  status?: number
}
