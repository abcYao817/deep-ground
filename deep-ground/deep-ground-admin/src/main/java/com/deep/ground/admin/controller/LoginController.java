package com.deep.ground.admin.controller;


import com.deep.ground.admin.service.LoginService;

import com.deep.ground.common.vo.ApiResponse;
import com.deep.ground.common.vo.LoginResponseVO;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import lombok.Data;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class LoginController {

    @Resource
    private LoginService loginService;

    /**
     * 登录接口
     */
    @Tag(name="后台登录")
    @PostMapping("/login")
    public ApiResponse<LoginResponseVO> login(@RequestBody LoginParam param) {
        return ApiResponse.success("登录成功", loginService.sysUserLogin(param));
    }

    /**
     * 登录参数
     */
    @Data
    public static class LoginParam {
        private String username;
        private String password;
    }
}
