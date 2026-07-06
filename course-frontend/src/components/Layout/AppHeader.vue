<template>
  <header class="app-header">
    <div class="header-title">
      <el-icon class="title-icon"><Reading /></el-icon>
      <span>课程查看与管理系统</span>
    </div>
    <div class="header-right">
      <span class="user-info">
        <el-icon><User /></el-icon>
        {{ userStore.userInfo?.username || '未登录' }}
        <el-tag v-if="userStore.isAdmin" size="small" type="warning" style="margin-left: 6px">
          管理员
        </el-tag>
        <el-tag v-else size="small" type="info" style="margin-left: 6px">
          用户
        </el-tag>
      </span>
      <el-button size="small" @click="handleLogout">退出登录</el-button>
    </div>
  </header>
</template>

<script setup lang="ts">
import { useRouter } from 'vue-router'
import { ElMessage, ElMessageBox } from 'element-plus'
import { useUserStore } from '@/stores/user'
import { logoutApi } from '@/api/user'

const router = useRouter()
const userStore = useUserStore()

/** 退出登录 */
async function handleLogout() {
  try {
    await ElMessageBox.confirm('确定要退出登录吗？', '提示', {
      type: 'warning',
    })
    try {
      await logoutApi()
    } catch {
      // 即使后端登出失败也清除本地状态
    }
    userStore.clearLoginInfo()
    ElMessage.success('已退出登录')
    router.push('/login')
  } catch {
    // 用户取消操作
  }
}
</script>
