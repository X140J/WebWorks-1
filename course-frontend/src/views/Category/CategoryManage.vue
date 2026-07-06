<template>
  <div>
    <div class="page-header">
      <h2 class="page-title">分类管理</h2>
      <el-button v-if="userStore.isAdmin" type="primary" @click="handleAdd">
        <el-icon><Plus /></el-icon>
        新增分类
      </el-button>
    </div>

    <!-- 分类表格 -->
    <div class="table-container">
      <el-table :data="categoryList" v-loading="loading" stripe border style="width: 100%">
        <el-table-column prop="id" label="ID" width="70" align="center" />
        <el-table-column prop="name" label="分类名称" min-width="150" />
        <el-table-column prop="description" label="描述" min-width="250" show-overflow-tooltip />
        <el-table-column prop="sortOrder" label="排序" width="80" align="center" />
        <el-table-column prop="createTime" label="创建时间" width="170" align="center" />
        <el-table-column label="操作" width="200" align="center" fixed="right">
          <template #default="{ row }">
            <el-button
              v-if="userStore.isAdmin"
              size="small"
              type="warning"
              link
              @click="handleEdit(row)"
            >
              编辑
            </el-button>
            <el-popconfirm
              v-if="userStore.isAdmin"
              title="确定删除该分类吗？"
              @confirm="handleDelete(row.id)"
            >
              <template #reference>
                <el-button size="small" type="danger" link>删除</el-button>
              </template>
            </el-popconfirm>
          </template>
        </el-table-column>
      </el-table>
    </div>

    <!-- 分类表单对话框 -->
    <el-dialog
      v-model="dialogVisible"
      :title="isEdit ? '编辑分类' : '新增分类'"
      width="500px"
      :close-on-click-modal="false"
    >
      <el-form
        ref="formRef"
        :model="categoryForm"
        :rules="formRules"
        label-width="100px"
      >
        <el-form-item label="分类名称" prop="name">
          <el-input v-model="categoryForm.name" placeholder="请输入分类名称" maxlength="50" />
        </el-form-item>

        <el-form-item label="排序序号" prop="sortOrder">
          <el-input-number
            v-model="categoryForm.sortOrder"
            :min="0"
            :max="999"
            style="width: 200px"
          />
        </el-form-item>

        <el-form-item label="分类描述" prop="description">
          <el-input
            v-model="categoryForm.description"
            type="textarea"
            :rows="3"
            placeholder="请输入分类描述"
            maxlength="200"
          />
        </el-form-item>
      </el-form>

      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" :loading="submitting" @click="handleSubmit">
          确定
        </el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { reactive, ref, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import type { FormInstance, FormRules } from 'element-plus'
import { useUserStore } from '@/stores/user'
import type { CategoryInfo, CategoryData } from '@/types/category'
import {
  getAllCategoriesApi,
  addCategoryApi,
  updateCategoryApi,
  deleteCategoryApi,
} from '@/api/category'

const userStore = useUserStore()

const categoryList = ref<CategoryInfo[]>([])
const loading = ref(false)
const submitting = ref(false)
const dialogVisible = ref(false)
const isEdit = ref(false)
const formRef = ref<FormInstance>()

const currentId = ref<number | null>(null)

/** 分类表单 */
const categoryForm = reactive<CategoryData>({
  name: '',
  description: '',
  sortOrder: 0,
})

/** 表单校验规则 */
const formRules: FormRules = {
  name: [{ required: true, message: '请输入分类名称', trigger: 'blur' }],
}

/** 获取分类列表 */
async function fetchCategories() {
  loading.value = true
  try {
    const res = await getAllCategoriesApi()
    categoryList.value = res.data
  } catch {
    // 错误已在拦截器中处理
  } finally {
    loading.value = false
  }
}

/** 新增 */
function handleAdd() {
  isEdit.value = false
  currentId.value = null
  categoryForm.name = ''
  categoryForm.description = ''
  categoryForm.sortOrder = 0
  formRef.value?.resetFields()
  dialogVisible.value = true
}

/** 编辑 */
function handleEdit(row: CategoryInfo) {
  isEdit.value = true
  currentId.value = row.id
  categoryForm.name = row.name
  categoryForm.description = row.description
  categoryForm.sortOrder = row.sortOrder
  dialogVisible.value = true
}

/** 删除 */
async function handleDelete(id: number) {
  try {
    await deleteCategoryApi(id)
    ElMessage.success('删除成功')
    fetchCategories()
  } catch {
    // 错误已在拦截器中处理
  }
}

/** 提交 */
async function handleSubmit() {
  const valid = await formRef.value?.validate().catch(() => false)
  if (!valid) return

  submitting.value = true
  try {
    if (isEdit.value && currentId.value) {
      await updateCategoryApi(currentId.value, categoryForm)
      ElMessage.success('更新成功')
    } else {
      await addCategoryApi(categoryForm)
      ElMessage.success('新增成功')
    }
    dialogVisible.value = false
    fetchCategories()
  } catch {
    // 错误已在拦截器中处理
  } finally {
    submitting.value = false
  }
}

onMounted(() => {
  fetchCategories()
})
</script>
