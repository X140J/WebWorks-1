<template>
  <div>
    <div class="page-header">
      <h2 class="page-title">用户管理</h2>
    </div>

    <!-- 搜索栏 -->
    <div class="search-bar">
      <el-input
        v-model="queryParams.username"
        placeholder="搜索用户名"
        clearable
        style="width: 200px"
        @clear="handleSearch"
        @keyup.enter="handleSearch"
      />
      <el-select
        v-model="queryParams.role"
        placeholder="用户角色"
        clearable
        style="width: 140px"
        @change="handleSearch"
      >
        <el-option label="管理员" value="ADMIN" />
        <el-option label="普通用户" value="USER" />
      </el-select>
      <el-button type="primary" @click="handleSearch">搜索</el-button>
      <el-button @click="handleReset">重置</el-button>
    </div>

    <!-- 用户表格 -->
    <div class="table-container">
      <el-table :data="userList" v-loading="loading" stripe border style="width: 100%">
        <el-table-column prop="id" label="ID" width="70" align="center" />
        <el-table-column prop="username" label="用户名" width="150" />
        <el-table-column prop="email" label="邮箱" min-width="180" />
        <el-table-column prop="phone" label="手机号" width="130" align="center" />
        <el-table-column prop="role" label="角色" width="100" align="center">
          <template #default="{ row }">
            <el-tag :type="row.role === 'ADMIN' ? 'warning' : 'info'" size="small">
              {{ row.role === 'ADMIN' ? '管理员' : '用户' }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="status" label="状态" width="100" align="center">
          <template #default="{ row }">
            <el-switch
              :model-value="row.status === 1"
              :disabled="row.id === currentUserId"
              active-text="启用"
              inactive-text="禁用"
              @change="handleStatusChange(row)"
            />
          </template>
        </el-table-column>
        <el-table-column prop="createTime" label="注册时间" width="170" align="center" />
        <el-table-column label="操作" width="100" align="center" fixed="right">
          <template #default="{ row }">
            <el-popconfirm
              title="确定删除该用户吗？"
              @confirm="handleDelete(row.id)"
            >
              <template #reference>
                <el-button
                  size="small"
                  type="danger"
                  link
                  :disabled="row.id === currentUserId"
                >
                  删除
                </el-button>
              </template>
            </el-popconfirm>
          </template>
        </el-table-column>
      </el-table>

      <!-- 分页 -->
      <div style="display: flex; justify-content: center; margin-top: 20px">
        <el-pagination
          v-model:current-page="queryParams.page"
          v-model:page-size="queryParams.size"
          :total="total"
          :page-sizes="[10, 20, 50]"
          layout="total, sizes, prev, pager, next, jumper"
          @size-change="fetchUserList"
          @current-change="fetchUserList"
        />
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { reactive, ref, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import { useUserStore } from '@/stores/user'
import type { UserInfo } from '@/types/user'
import { getUserPageApi, updateUserStatusApi, deleteUserApi } from '@/api/user'

const userStore = useUserStore()

const userList = ref<UserInfo[]>([])
const total = ref(0)
const loading = ref(false)
const currentUserId = ref<number | null>(null)

/** 查询参数 */
const queryParams = reactive({
  page: 1,
  size: 10,
  username: '',
  role: '',
})

/** 获取用户列表 */
async function fetchUserList() {
  loading.value = true
  try {
    const params: any = { page: queryParams.page, size: queryParams.size }
    if (queryParams.username) params.username = queryParams.username
    if (queryParams.role) params.role = queryParams.role

    const res = await getUserPageApi(params)
    userList.value = res.data.records
    total.value = res.data.total
  } catch {
    // 错误已在拦截器中处理
  } finally {
    loading.value = false
  }
}

/** 搜索 */
function handleSearch() {
  queryParams.page = 1
  fetchUserList()
}

/** 重置 */
function handleReset() {
  queryParams.username = ''
  queryParams.role = ''
  queryParams.page = 1
  fetchUserList()
}

/** 切换用户状态 */
async function handleStatusChange(row: UserInfo) {
  const newStatus = row.status === 1 ? 0 : 1
  try {
    await updateUserStatusApi(row.id, newStatus)
    ElMessage.success(newStatus === 1 ? '用户已启用' : '用户已禁用')
    fetchUserList()
  } catch {
    // 错误已在拦截器中处理
  }
}

/** 删除用户 */
async function handleDelete(id: number) {
  try {
    await deleteUserApi(id)
    ElMessage.success('删除成功')
    fetchUserList()
  } catch {
    // 错误已在拦截器中处理
  }
}

onMounted(() => {
  // 保存当前用户ID，防止管理员禁用/删除自己
  currentUserId.value = userStore.userInfo?.id ?? null
  fetchUserList()
})
</script>
