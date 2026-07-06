/** 分类信息 */
export interface CategoryInfo {
  id: number
  name: string
  description: string
  sortOrder: number
  createTime: string
  updateTime: string
}

/** 分类表单参数 */
export interface CategoryData {
  name: string
  description: string
  sortOrder: number
}
