package com.course.module.user.vo;

import lombok.AllArgsConstructor;
import lombok.Data;

/**
 * 登录响应视图对象
 */
@Data
@AllArgsConstructor
public class LoginVO {

    private String token;
    private UserVO userInfo;
}
