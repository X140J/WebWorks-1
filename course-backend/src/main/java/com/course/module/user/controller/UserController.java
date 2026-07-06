package com.course.module.user.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.course.common.utils.Result;
import com.course.module.user.dto.LoginDTO;
import com.course.module.user.dto.RegisterDTO;
import com.course.module.user.service.UserService;
import com.course.module.user.vo.LoginVO;
import com.course.module.user.vo.UserVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

/**
 * 用户控制器
 * 处理用户认证和管理相关请求
 */
@Tag(name = "用户管理", description = "用户认证、注册、管理接口")
@RestController
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    // ==================== 认证接口 ====================

    @Operation(summary = "用户登录")
    @PostMapping("/api/auth/login")
    public Result<LoginVO> login(@Valid @RequestBody LoginDTO loginDTO) {
        LoginVO loginVO = userService.login(loginDTO);
        return Result.success("登录成功", loginVO);
    }

    @Operation(summary = "用户注册")
    @PostMapping("/api/auth/register")
    public Result<Void> register(@Valid @RequestBody RegisterDTO registerDTO) {
        userService.register(registerDTO);
        return Result.success("注册成功");
    }

    @Operation(summary = "用户登出")
    @PostMapping("/api/auth/logout")
    public Result<Void> logout() {
        // JWT 无状态，客户端清除 Token 即可
        return Result.success("退出成功");
    }

    // ==================== 用户管理接口 ====================

    @Operation(summary = "获取当前用户信息")
    @GetMapping("/api/users/profile")
    public Result<UserVO> getProfile(Authentication authentication) {
        Long userId = (Long) authentication.getPrincipal();
        UserVO userVO = userService.getUserById(userId);
        return Result.success(userVO);
    }

    @Operation(summary = "分页查询用户列表")
    @GetMapping("/api/users")
    @PreAuthorize("hasRole('ADMIN')")
    public Result<IPage<UserVO>> getUserPage(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer size,
            @RequestParam(required = false) String username,
            @RequestParam(required = false) String role) {
        Page<UserVO> pageParam = new Page<>(page, size);
        IPage<UserVO> userPage = userService.getUserPage(pageParam, username, role);
        return Result.success(userPage);
    }

    @Operation(summary = "启用/禁用用户")
    @PutMapping("/api/users/{id}/status")
    @PreAuthorize("hasRole('ADMIN')")
    public Result<Void> updateUserStatus(@PathVariable Long id, @RequestBody Integer status) {
        userService.updateUserStatus(id, status);
        return Result.success(status == 1 ? "用户已启用" : "用户已禁用");
    }

    @Operation(summary = "删除用户")
    @DeleteMapping("/api/users/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public Result<Void> deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return Result.success("删除成功");
    }
}
