/** 用户信息 */
export interface UserInfo {
  id: number
  username: string
  email: string
  phone: string
  role: string
  avatar: string
  status: number
  createTime: string
  updateTime: string
}

/** 登录请求参数 */
export interface LoginData {
  username: string
  password: string
}

/** 注册请求参数 */
export interface RegisterData {
  username: string
  password: string
  email?: string
  phone?: string
}

/** 登录响应 */
export interface LoginResult {
  token: string
  userInfo: UserInfo
}

/** 用户分页查询参数 */
export interface UserQuery {
  page: number
  size: number
  username?: string
  role?: string
}
