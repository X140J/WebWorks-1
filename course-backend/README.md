# Course Management System - Backend

课程查看与管理系统后端，基于 Spring Boot 3 开发。

## 技术栈

- Java 17
- Spring Boot 3.x
- Spring Security 6.x
- JWT (jjwt 0.12.x)
- MyBatis-Plus 3.5.x
- MySQL 8.0
- Knife4j 4.x

## 项目结构

```
src/main/java/com/course/
├── CourseApplication.java        # 启动类
├── common/                       # 公共模块
│   ├── config/                   # 配置类 (Security, Cors, Swagger, MybatisPlus)
│   ├── filter/                   # JWT 认证过滤器
│   ├── utils/                    # 工具类 (JwtUtils, Result)
│   └── exception/                # 全局异常处理
├── module/                       # 业务模块
│   ├── user/                     # 用户模块
│   ├── course/                   # 课程模块
│   └── category/                 # 分类模块
└── config/                       # 全局配置 (MyMetaObjectHandler, DashboardController)
```

## API 接口

启动后访问 `http://localhost:8080/doc.html` 查看 Swagger 接口文档。
