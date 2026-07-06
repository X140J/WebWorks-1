import request from './request'
import type { LoginData, LoginResult, RegisterData, UserInfo } from '@/types/user'
import type { ApiResponse } from './request'

/**
 * 用户登录
 */
export function loginApi(data: LoginData) {
  return request.post<ApiResponse<LoginResult>>('/auth/login', data)
}

/**
 * 用户注册
 */
export function registerApi(data: RegisterData) {
  return request.post<ApiResponse<null>>('/auth/register', data)
}

/**
 * 用户登出
 */
export function logoutApi() {
  return request.post<ApiResponse<null>>('/auth/logout')
}

/**
 * 获取当前用户信息
 */
export function getProfileApi() {
  return request.get<ApiResponse<UserInfo>>('/users/profile')
}

/**
 * 分页查询用户列表
 */
export function getUserPageApi(params: {
  page: number
  size: number
  username?: string
  role?: string
}) {
  return request.get<ApiResponse<{
    records: UserInfo[]
    total: number
    current: number
    size: number
  }>>('/users', { params })
}

/**
 * 启用/禁用用户
 */
export function updateUserStatusApi(id: number, status: number) {
  return request.put<ApiResponse<null>>(`/users/${id}/status`, status, {
    headers: { 'Content-Type': 'application/json' },
  })
}

/**
 * 删除用户
 */
export function deleteUserApi(id: number) {
  return request.delete<ApiResponse<null>>(`/users/${id}`)
}
