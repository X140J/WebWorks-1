<template>
  <div class="app-container">
    <!-- 顶部导航 -->
    <AppHeader />
    <div class="app-body">
      <!-- 侧边栏 -->
      <AppSidebar />
      <!-- 主内容区 -->
      <main class="app-main">
        <router-view />
      </main>
    </div>
  </div>
</template>

<script setup lang="ts">
import AppHeader from './AppHeader.vue'
import AppSidebar from './AppSidebar.vue'
</script>
