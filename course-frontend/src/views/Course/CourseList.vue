<template>
  <div>
    <div class="page-header">
      <h2 class="page-title">课程管理</h2>
      <el-button v-if="userStore.isAdmin" type="primary" @click="handleAdd">
        <el-icon><Plus /></el-icon>
        新增课程
      </el-button>
    </div>

    <!-- 搜索栏 -->
    <div class="search-bar">
      <el-input
        v-model="queryParams.title"
        placeholder="搜索课程名称"
        clearable
        style="width: 200px"
        @clear="handleSearch"
        @keyup.enter="handleSearch"
      />
      <el-select
        v-model="queryParams.categoryId"
        placeholder="选择分类"
        clearable
        style="width: 160px"
        @change="handleSearch"
      >
        <el-option
          v-for="cat in categories"
          :key="cat.id"
          :label="cat.name"
          :value="cat.id"
        />
      </el-select>
      <el-select
        v-model="queryParams.status"
        placeholder="课程状态"
        clearable
        style="width: 120px"
        @change="handleSearch"
      >
        <el-option label="上架" :value="1" />
        <el-option label="下架" :value="0" />
      </el-select>
      <el-button type="primary" @click="handleSearch">搜索</el-button>
      <el-button @click="handleReset">重置</el-button>
    </div>

    <!-- 课程表格 -->
    <div class="table-container">
      <el-table :data="courseList" v-loading="loading" stripe border style="width: 100%">
        <el-table-column prop="id" label="ID" width="70" align="center" />
        <el-table-column prop="title" label="课程名称" min-width="180" show-overflow-tooltip />
        <el-table-column prop="categoryName" label="分类" width="120" align="center" />
        <el-table-column prop="teacher" label="授课教师" width="120" align="center" />
        <el-table-column prop="price" label="价格" width="100" align="right">
          <template #default="{ row }">
            <span>{{ row.price === 0 ? '免费' : '¥' + row.price }}</span>
          </template>
        </el-table-column>
        <el-table-column prop="totalHours" label="课时" width="80" align="center" />
        <el-table-column prop="studentCount" label="学习人数" width="100" align="center" />
        <el-table-column prop="status" label="状态" width="80" align="center">
          <template #default="{ row }">
            <el-tag :type="row.status === 1 ? 'success' : 'danger'" size="small">
              {{ row.status === 1 ? '上架' : '下架' }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="createByName" label="创建人" width="100" align="center" />
        <el-table-column prop="createTime" label="创建时间" width="170" align="center" />
        <el-table-column label="操作" width="200" align="center" fixed="right">
          <template #default="{ row }">
            <el-button size="small" type="primary" link @click="handleView(row)">
              查看
            </el-button>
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
              title="确定删除该课程吗？"
              @confirm="handleDelete(row.id)"
            >
              <template #reference>
                <el-button size="small" type="danger" link>删除</el-button>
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
          @size-change="fetchCourseList"
          @current-change="fetchCourseList"
        />
      </div>
    </div>

    <!-- 课程表单对话框 -->
    <el-dialog
      v-model="dialogVisible"
      :title="isEdit ? '编辑课程' : '查看课程'"
      width="600px"
      :close-on-click-modal="false"
    >
      <el-form
        ref="formRef"
        :model="courseForm"
        :rules="formRules"
        label-width="100px"
        :disabled="!isEdit && !isAdding"
      >
        <el-form-item label="课程名称" prop="title">
          <el-input v-model="courseForm.title" placeholder="请输入课程名称" />
        </el-form-item>

        <el-form-item label="课程分类" prop="categoryId">
          <el-select v-model="courseForm.categoryId" placeholder="请选择分类" style="width: 100%">
            <el-option
              v-for="cat in categories"
              :key="cat.id"
              :label="cat.name"
              :value="cat.id"
            />
          </el-select>
        </el-form-item>

        <el-form-item label="授课教师" prop="teacher">
          <el-input v-model="courseForm.teacher" placeholder="请输入授课教师" />
        </el-form-item>

        <el-form-item label="课程价格" prop="price">
          <el-input-number
            v-model="courseForm.price"
            :precision="2"
            :min="0"
            :step="10"
            style="width: 200px"
          />
        </el-form-item>

        <el-form-item label="总课时" prop="totalHours">
          <el-input-number
            v-model="courseForm.totalHours"
            :min="0"
            :step="5"
            style="width: 200px"
          />
        </el-form-item>

        <el-form-item label="课程状态" prop="status">
          <el-radio-group v-model="courseForm.status">
            <el-radio :value="1">上架</el-radio>
            <el-radio :value="0">下架</el-radio>
          </el-radio-group>
        </el-form-item>

        <el-form-item label="课程描述" prop="description">
          <el-input
            v-model="courseForm.description"
            type="textarea"
            :rows="4"
            placeholder="请输入课程描述"
          />
        </el-form-item>
      </el-form>

      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button
          v-if="isEdit || isAdding"
          type="primary"
          :loading="submitting"
          @click="handleSubmit"
        >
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
import type { CourseInfo, CourseData } from '@/types/course'
import type { CategoryInfo } from '@/types/category'
import {
  getCoursePageApi,
  addCourseApi,
  updateCourseApi,
  deleteCourseApi,
} from '@/api/course'
import { getAllCategoriesApi } from '@/api/category'

const userStore = useUserStore()

// 数据状态
const courseList = ref<CourseInfo[]>([])
const categories = ref<CategoryInfo[]>([])
const total = ref(0)
const loading = ref(false)
const submitting = ref(false)

// 对话框状态
const dialogVisible = ref(false)
const isEdit = ref(false)
const isAdding = ref(false)

const formRef = ref<FormInstance>()

/** 查询参数 */
const queryParams = reactive({
  page: 1,
  size: 10,
  title: '',
  categoryId: undefined as number | undefined,
  status: undefined as number | undefined,
})

/** 课程表单 */
const courseForm = reactive<CourseData>({
  title: '',
  description: '',
  coverImage: '',
  categoryId: undefined as unknown as number,
  teacher: '',
  price: 0,
  totalHours: 0,
  studentCount: 0,
  status: 1,
})

/** 当前编辑的课程ID */
const currentId = ref<number | null>(null)

/** 表单校验规则 */
const formRules: FormRules = {
  title: [{ required: true, message: '请输入课程名称', trigger: 'blur' }],
  categoryId: [{ required: true, message: '请选择分类', trigger: 'change' }],
  teacher: [{ required: true, message: '请输入授课教师', trigger: 'blur' }],
}

/** 获取课程列表 */
async function fetchCourseList() {
  loading.value = true
  try {
    const res = await getCoursePageApi({ ...queryParams })
    courseList.value = res.data.records
    total.value = res.data.total
  } catch {
    // 错误已在拦截器中处理
  } finally {
    loading.value = false
  }
}

/** 加载分类列表 */
async function fetchCategories() {
  try {
    const res = await getAllCategoriesApi()
    categories.value = res.data
  } catch {
    // 错误已在拦截器中处理
  }
}

/** 搜索 */
function handleSearch() {
  queryParams.page = 1
  fetchCourseList()
}

/** 重置 */
function handleReset() {
  queryParams.title = ''
  queryParams.categoryId = undefined
  queryParams.status = undefined
  queryParams.page = 1
  fetchCourseList()
}

/** 新增课程 */
function handleAdd() {
  isAdding.value = true
  isEdit.value = false
  currentId.value = null
  resetForm()
  courseForm.status = 1
  dialogVisible.value = true
}

/** 编辑课程 */
function handleEdit(row: CourseInfo) {
  isAdding.value = false
  isEdit.value = true
  currentId.value = row.id
  Object.assign(courseForm, {
    title: row.title,
    description: row.description,
    coverImage: row.coverImage,
    categoryId: row.categoryId,
    teacher: row.teacher,
    price: row.price,
    totalHours: row.totalHours,
    studentCount: row.studentCount,
    status: row.status,
  })
  dialogVisible.value = true
}

/** 查看课程详情 */
function handleView(row: CourseInfo) {
  isAdding.value = false
  isEdit.value = false
  currentId.value = row.id
  Object.assign(courseForm, {
    title: row.title,
    description: row.description,
    coverImage: row.coverImage,
    categoryId: row.categoryId,
    teacher: row.teacher,
    price: row.price,
    totalHours: row.totalHours,
    studentCount: row.studentCount,
    status: row.status,
  })
  dialogVisible.value = true
}

/** 删除课程 */
async function handleDelete(id: number) {
  try {
    await deleteCourseApi(id)
    ElMessage.success('删除成功')
    fetchCourseList()
  } catch {
    // 错误已在拦截器中处理
  }
}

/** 提交表单 */
async function handleSubmit() {
  const valid = await formRef.value?.validate().catch(() => false)
  if (!valid) return

  submitting.value = true
  try {
    if (isAdding.value) {
      await addCourseApi(courseForm)
      ElMessage.success('新增成功')
    } else if (isEdit.value && currentId.value) {
      await updateCourseApi(currentId.value, courseForm)
      ElMessage.success('更新成功')
    }
    dialogVisible.value = false
    fetchCourseList()
  } catch {
    // 错误已在拦截器中处理
  } finally {
    submitting.value = false
  }
}

/** 重置表单 */
function resetForm() {
  courseForm.title = ''
  courseForm.description = ''
  courseForm.coverImage = ''
  courseForm.categoryId = undefined as unknown as number
  courseForm.teacher = ''
  courseForm.price = 0
  courseForm.totalHours = 0
  courseForm.studentCount = 0
  courseForm.status = 1
  formRef.value?.resetFields()
}

onMounted(() => {
  fetchCourseList()
  fetchCategories()
})
</script>
