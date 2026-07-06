<template>
  <div class="login-container">
    <div class="login-card">
      <h2 class="login-title">
        <el-icon style="vertical-align: middle; margin-right: 8px"><Reading /></el-icon>
        课程管理系统
      </h2>

      <el-form
        ref="formRef"
        :model="loginForm"
        :rules="loginRules"
        size="large"
        @keyup.enter="handleLogin"
      >
        <el-form-item prop="username">
          <el-input
            v-model="loginForm.username"
            placeholder="请输入用户名"
            :prefix-icon="User"
          />
        </el-form-item>

        <el-form-item prop="password">
          <el-input
            v-model="loginForm.password"
            type="password"
            placeholder="请输入密码"
            :prefix-icon="Lock"
            show-password
          />
        </el-form-item>

        <el-form-item>
          <el-button
            type="primary"
            size="large"
            :loading="loading"
            style="width: 100%"
            @click="handleLogin"
          >
            {{ loading ? '登录中...' : '登 录' }}
          </el-button>
        </el-form-item>
      </el-form>

      <div style="text-align: center; color: #909399; font-size: 13px">
        <p>默认账号：admin / admin123</p>
        <p style="margin-top: 4px">普通用户：user / user123</p>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { reactive, ref } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { User, Lock } from '@element-plus/icons-vue'
import type { FormInstance, FormRules } from 'element-plus'
import { useUserStore } from '@/stores/user'
import { loginApi } from '@/api/user'

const router = useRouter()
const userStore = useUserStore()
const formRef = ref<FormInstance>()
const loading = ref(false)

/** 登录表单 */
const loginForm = reactive({
  username: 'admin',
  password: 'admin123',
})

/** 表单校验规则 */
const loginRules: FormRules = {
  username: [{ required: true, message: '请输入用户名', trigger: 'blur' }],
  password: [
    { required: true, message: '请输入密码', trigger: 'blur' },
    { min: 6, message: '密码长度不能少于6位', trigger: 'blur' },
  ],
}

/** 执行登录 */
async function handleLogin() {
  const valid = await formRef.value?.validate().catch(() => false)
  if (!valid) return

  loading.value = true
  try {
    const res = await loginApi({
      username: loginForm.username,
      password: loginForm.password,
    })
    const { token, userInfo } = res.data
    userStore.setLoginInfo(token, userInfo)
    ElMessage.success('登录成功')
    router.push('/dashboard')
  } catch (error: any) {
    // 错误已在响应拦截器中处理
    console.error('登录失败:', error)
  } finally {
    loading.value = false
  }
}
</script>
