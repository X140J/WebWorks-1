/**
 * 工具函数集合
 */

/**
 * 格式化日期时间
 */
export function formatDateTime(dateStr: string): string {
  if (!dateStr) return '-'
  const date = new Date(dateStr)
  const y = date.getFullYear()
  const m = String(date.getMonth() + 1).padStart(2, '0')
  const d = String(date.getDate()).padStart(2, '0')
  const h = String(date.getHours()).padStart(2, '0')
  const mi = String(date.getMinutes()).padStart(2, '0')
  const s = String(date.getSeconds()).padStart(2, '0')
  return `${y}-${m}-${d} ${h}:${mi}:${s}`
}

/**
 * 格式化价格
 */
export function formatPrice(price: number): string {
  if (price === 0) return '免费'
  return `¥${price.toFixed(2)}`
}

/**
 * 获取状态标签类型
 */
export function getStatusType(status: number): 'success' | 'danger' | 'info' {
  switch (status) {
    case 1:
      return 'success'
    case 0:
      return 'danger'
    default:
      return 'info'
  }
}

/**
 * 获取状态文本
 */
export function getStatusText(status: number): string {
  switch (status) {
    case 1:
      return '上架'
    case 0:
      return '下架'
    default:
      return '未知'
  }
}
