<template>
  <div>
    <div class="page-header">
      <h2 class="page-title">仪表盘</h2>
      <span style="color: #909399; font-size: 14px">
        欢迎回来，{{ userStore.userInfo?.username }}
      </span>
    </div>

    <!-- 统计卡片 -->
    <div class="stat-cards">
      <div class="stat-card">
        <div class="stat-label">课程总数</div>
        <div class="stat-value">{{ statistics.totalCourses }}</div>
        <div style="color: #67c23a; font-size: 13px">
          今日新增：{{ statistics.todayNewCourses }}
        </div>
      </div>
      <div class="stat-card">
        <div class="stat-label">上架课程</div>
        <div class="stat-value" style="color: #67c23a">{{ statistics.onlineCourses }}</div>
      </div>
      <div class="stat-card">
        <div class="stat-label">用户总数</div>
        <div class="stat-value" style="color: #e6a23c">{{ statistics.totalUsers }}</div>
      </div>
      <div class="stat-card">
        <div class="stat-label">分类总数</div>
        <div class="stat-value" style="color: #f56c6c">{{ statistics.totalCategories }}</div>
      </div>
    </div>

    <!-- 快捷操作 -->
    <div style="background: #fff; border-radius: 8px; padding: 24px">
      <h3 style="margin-bottom: 16px; font-size: 16px; color: #303133">
        快捷操作
      </h3>
      <div style="display: flex; gap: 12px; flex-wrap: wrap">
        <el-button v-if="userStore.isAdmin" type="primary" @click="$router.push('/courses')">
          <el-icon><Plus /></el-icon>
          管理课程
        </el-button>
        <el-button v-if="userStore.isAdmin" type="success" @click="$router.push('/categories')">
          <el-icon><Collection /></el-icon>
          管理分类
        </el-button>
        <el-button type="info" @click="$router.push('/courses')">
          <el-icon><Search /></el-icon>
          浏览课程
        </el-button>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import { useUserStore } from '@/stores/user'
import request from '@/api/request'

const userStore = useUserStore()

/** 统计数据 */
const statistics = ref({
  totalCourses: 0,
  totalUsers: 0,
  totalCategories: 0,
  todayNewCourses: 0,
  onlineCourses: 0,
})

/** 获取统计数据 */
async function fetchStatistics() {
  try {
    const res = await request.get('/dashboard/statistics')
    statistics.value = res.data
  } catch {
    ElMessage.error('获取统计数据失败')
  }
}

onMounted(() => {
  fetchStatistics()
})
</script>
