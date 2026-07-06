# 课程查看与管理系统 (Course Management System)

## 项目简介

基于 Spring Boot 3 + Vue 3 的前后端分离课程管理系统，提供课程浏览、管理、分类管理、用户管理等核心功能。

## 技术栈

### 后端
- Java 17
- Spring Boot 3.x
- Spring Security 6.x
- JWT
- MyBatis-Plus 3.5.x
- MySQL 8.0
- Knife4j

### 前端
- Vue 3.x
- TypeScript 5.x
- Vite 5.x
- Element Plus 2.x
- Pinia 2.x
- Vue Router 4.x
- Axios 1.x

## 项目结构

```
course-backend/     # 后端项目
course-frontend/    # 前端项目
```

## 功能模块

| 模块 | 功能 |
|------|------|
| 用户认证 | 登录、注册、JWT 认证 |
| 课程管理 | 列表、搜索、新增、编辑、删除 |
| 分类管理 | 课程分类的增删改查 |
| 用户管理 | 用户列表、启用/禁用（管理员） |
| 数据统计 | 课程/用户/分类等数据概览 |

## 默认账号

| 角色 | 用户名 | 密码 |
|------|--------|------|
| 管理员 | admin | admin123 |
| 普通用户 | user | user123 |

## 接口文档

启动后端后访问：`http://localhost:8080/doc.html`
