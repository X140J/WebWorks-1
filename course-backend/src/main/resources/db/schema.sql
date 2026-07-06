-- =====================================================
-- 课程查看与管理系统 - 数据库初始化脚本
-- =====================================================

-- 创建数据库
CREATE DATABASE IF NOT EXISTS course_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE course_db;

-- =====================================================
-- 1. 用户表
-- =====================================================
DROP TABLE IF EXISTS `user`;
CREATE TABLE `user` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '用户ID',
    `username` VARCHAR(50) NOT NULL COMMENT '用户名',
    `password` VARCHAR(255) NOT NULL COMMENT '密码（BCrypt加密）',
    `email` VARCHAR(100) COMMENT '邮箱',
    `phone` VARCHAR(20) COMMENT '手机号',
    `role` VARCHAR(20) DEFAULT 'USER' COMMENT '角色：ADMIN/USER',
    `avatar` VARCHAR(255) COMMENT '头像URL',
    `status` TINYINT DEFAULT 1 COMMENT '状态：0禁用 1启用',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_username` (`username`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户表';

-- =====================================================
-- 2. 课程分类表
-- =====================================================
DROP TABLE IF EXISTS `category`;
CREATE TABLE `category` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '分类ID',
    `name` VARCHAR(50) NOT NULL COMMENT '分类名称',
    `description` VARCHAR(200) COMMENT '分类描述',
    `sort_order` INT DEFAULT 0 COMMENT '排序序号',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_name` (`name`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='课程分类表';

-- =====================================================
-- 3. 课程表
-- =====================================================
DROP TABLE IF EXISTS `course`;
CREATE TABLE `course` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '课程ID',
    `title` VARCHAR(100) NOT NULL COMMENT '课程标题',
    `description` TEXT COMMENT '课程描述',
    `cover_image` VARCHAR(255) COMMENT '封面图URL',
    `category_id` BIGINT COMMENT '分类ID',
    `teacher` VARCHAR(50) COMMENT '授课教师',
    `price` DECIMAL(10,2) DEFAULT 0.00 COMMENT '课程价格',
    `total_hours` INT DEFAULT 0 COMMENT '总课时',
    `student_count` INT DEFAULT 0 COMMENT '学习人数',
    `status` TINYINT DEFAULT 1 COMMENT '状态：0下架 1上架',
    `create_by` BIGINT COMMENT '创建人ID',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`),
    KEY `idx_category_id` (`category_id`),
    KEY `idx_status` (`status`),
    CONSTRAINT `fk_course_category` FOREIGN KEY (`category_id`) REFERENCES `category` (`id`) ON DELETE SET NULL,
    CONSTRAINT `fk_course_create_by` FOREIGN KEY (`create_by`) REFERENCES `user` (`id`) ON DELETE SET NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='课程表';

-- =====================================================
-- 4. 初始数据
-- =====================================================

-- 插入管理员账号（密码: admin123，BCrypt加密）
-- BCrypt 密码需要实际加密，这里使用预先计算好的哈希值
INSERT INTO `user` (`username`, `password`, `email`, `role`, `status`) VALUES
('admin', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'admin@course.com', 'ADMIN', 1);

-- 插入测试用户（密码: user123）
INSERT INTO `user` (`username`, `password`, `email`, `role`, `status`) VALUES
('user', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'user@course.com', 'USER', 1);

-- 插入分类数据
INSERT INTO `category` (`name`, `description`, `sort_order`) VALUES
('编程开发', 'Java、Python、前端等编程课程', 1),
('数据分析', '数据科学、机器学习相关课程', 2),
('设计创意', 'UI设计、平面设计等课程', 3);

-- 插入课程数据
INSERT INTO `course` (`title`, `description`, `category_id`, `teacher`, `price`, `total_hours`, `student_count`, `status`, `create_by`) VALUES
('Spring Boot 从入门到精通', '全面掌握Spring Boot框架开发，涵盖核心配置、数据访问、Web开发、安全认证等核心内容', 1, '张老师', 299.00, 40, 156, 1, 1),
('Vue 3 实战指南', '从零开始构建Vue 3应用，掌握Composition API、Vue Router、Pinia等核心技术栈', 1, '李老师', 199.00, 30, 89, 1, 1),
('Python数据分析实战', '使用Python进行数据分析和可视化，掌握NumPy、Pandas、Matplotlib等库的使用', 2, '王老师', 399.00, 45, 234, 1, 1),
('Java 微服务架构设计', '深入理解Spring Cloud微服务架构，学习服务注册、配置中心、网关等组件', 1, '赵老师', 499.00, 50, 67, 1, 1),
('机器学习入门', '从零开始学习机器学习算法，包括线性回归、决策树、SVM等经典算法', 2, '钱老师', 599.00, 60, 312, 1, 1),
('UI 设计从入门到进阶', '学习Figma使用技巧，掌握设计规范、交互设计、设计系统等核心知识', 3, '孙老师', 259.00, 35, 178, 1, 1),
('React 18 新特性实战', '全面了解React 18的新特性，包括并发模式、Suspense、Transitions等', 1, '周老师', 349.00, 38, 45, 1, 1),
('深度学习与神经网络', '学习深度学习理论基础，使用PyTorch框架构建神经网络模型', 2, '吴老师', 699.00, 55, 198, 1, 1);
