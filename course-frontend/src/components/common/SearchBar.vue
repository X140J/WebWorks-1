<template>
  <div class="search-bar">
    <slot />
    <el-button v-if="showSearch" type="primary" @click="$emit('search')">
      <el-icon><Search /></el-icon>
      搜索
    </el-button>
    <el-button v-if="showReset" @click="$emit('reset')">重置</el-button>
  </div>
</template>

<script setup lang="ts">
defineProps({
  showSearch: {
    type: Boolean,
    default: true,
  },
  showReset: {
    type: Boolean,
    default: true,
  },
})

defineEmits(['search', 'reset'])
</script>
