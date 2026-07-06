package com.course.module.user.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.course.module.user.dto.LoginDTO;
import com.course.module.user.dto.RegisterDTO;
import com.course.module.user.entity.User;
import com.course.module.user.vo.LoginVO;
import com.course.module.user.vo.UserVO;

/**
 * 用户服务接口
 */
public interface UserService {

    /**
     * 用户登录
     */
    LoginVO login(LoginDTO loginDTO);

    /**
     * 用户注册
     */
    void register(RegisterDTO registerDTO);

    /**
     * 根据ID查询用户
     */
    UserVO getUserById(Long id);

    /**
     * 分页查询用户列表
     */
    IPage<UserVO> getUserPage(Page<UserVO> page, String username, String role);

    /**
     * 更新用户状态（启用/禁用）
     */
    void updateUserStatus(Long id, Integer status);

    /**
     * 删除用户
     */
    void deleteUser(Long id);

    /**
     * 根据用户名查询用户
     */
    User getByUsername(String username);
}
