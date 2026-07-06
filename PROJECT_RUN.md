# 项目运行文档

## 环境要求

### 后端环境
- JDK 17 或更高版本
- Maven 3.8 或更高版本
- MySQL 8.0 或更高版本

### 前端环境
- Node.js 18.8 或更高版本
- npm 或 pnpm

## 快速开始

### 1. 克隆/下载项目

```bash
git clone <repository-url>
cd course-management
```

### 2. 数据库配置

1. 创建数据库：
```sql
CREATE DATABASE course_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

2. 执行初始化脚本：
```bash
# 在 MySQL 中执行后端 resources/db/schema.sql
mysql -u root -p course_db < course-backend/src/main/resources/db/schema.sql
```

3. 修改数据库连接配置：
编辑 `course-backend/src/main/resources/application.yml`：
```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/course_db?useUnicode=true&characterEncoding=utf-8&serverTimezone=Asia/Shanghai
    username: root
    password: your_password
```

### 3. 启动后端

```bash
cd course-backend
mvn clean install
mvn spring-boot:run
```

后端启动成功：`http://localhost:8080`

### 4. 启动前端

```bash
cd course-frontend
npm install
npm run dev
```

前端启动成功：`http://localhost:5173`

## 访问系统

1. 打开浏览器访问 `http://localhost:5173`
2. 使用默认账号登录：
   - **管理员**：admin / admin123
   - **普通用户**：user / user123
3. 查看 API 文档：`http://localhost:8080/doc.html`

## 常见问题

### Q1: 端口被占用
- 后端默认端口 8080，可在 `application.yml` 中修改 `server.port`
- 前端默认端口 5173，可在 `vite.config.ts` 中修改

### Q2: 跨域问题
- 后端已配置 CorsConfig，允许前端 `http://localhost:5173` 访问
- Vite 开发服务器已配置代理，API 请求自动转发到后端

### Q3: Token 过期
- JWT Token 默认有效期 7 天，过期需重新登录

## 部署说明

### 后端打包
```bash
cd course-backend
mvn clean package -DskipTests
java -jar target/course-backend-1.0.0.jar
```

### 前端打包
```bash
cd course-frontend
npm run build
# 生成的 dist 目录可部署到 Nginx 等静态服务器
```
