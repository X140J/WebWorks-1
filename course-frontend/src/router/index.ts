import { createRouter, createWebHistory, type RouteRecordRaw } from 'vue-router'
import Layout from '@/components/Layout/AppMain.vue'

/** 路由配置 */
const routes: RouteRecordRaw[] = [
  {
    path: '/login',
    name: 'Login',
    component: () => import('@/views/Login/Login.vue'),
    meta: { title: '登录', noAuth: true },
  },
  {
    path: '/',
    component: Layout,
    redirect: '/dashboard',
    children: [
      {
        path: 'dashboard',
        name: 'Dashboard',
        component: () => import('@/views/Dashboard/Dashboard.vue'),
        meta: { title: '仪表盘', icon: 'DataAnalysis' },
      },
      {
        path: 'courses',
        name: 'CourseList',
        component: () => import('@/views/Course/CourseList.vue'),
        meta: { title: '课程管理', icon: 'Reading' },
      },
      {
        path: 'categories',
        name: 'CategoryManage',
        component: () => import('@/views/Category/CategoryManage.vue'),
        meta: { title: '分类管理', icon: 'Collection' },
      },
      {
        path: 'users',
        name: 'UserManage',
        component: () => import('@/views/User/UserManage.vue'),
        meta: { title: '用户管理', icon: 'User', role: 'ADMIN' },
      },
    ],
  },
]

const router = createRouter({
  history: createWebHistory(),
  routes,
})

// 路由守卫 - 未登录跳转登录页
router.beforeEach((to, _from, next) => {
  // 登录页不需要认证
  if (to.meta.noAuth) {
    next()
    return
  }

  const token = localStorage.getItem('token')
  if (!token) {
    next('/login')
    return
  }

  // 检查角色权限
  const role = to.meta.role as string | undefined
  if (role) {
    const userInfoStr = localStorage.getItem('userInfo')
    if (userInfoStr) {
      const userInfo = JSON.parse(userInfoStr)
      if (userInfo.role !== role) {
        next('/dashboard')
        return
      }
    }
  }

  next()
})

export default router
