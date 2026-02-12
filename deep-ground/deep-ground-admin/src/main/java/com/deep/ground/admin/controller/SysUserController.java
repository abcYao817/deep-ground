package com.deep.ground.admin.controller;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import com.deep.ground.admin.entiy.SysUser;
import com.deep.ground.admin.service.ISysUserService;

import com.deep.ground.common.vo.ApiResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;



/**
 * <p>
 *  前端控制器
 * </p>
 *
 * @author Keria
 * @since 2025-08-05
 */
/**
 * 系统用户前端控制器
 */
@Tag(name = "系统用户模块")
@RestController
@RequestMapping("/sys-user")
public class SysUserController {

    @Resource
    private ISysUserService sysUserService;

    @Operation(summary = "分页查询后台用户")
    @GetMapping("/page")
    public ApiResponse<IPage<SysUser>> page(@RequestParam Integer pageNo, @RequestParam Integer pageSize) {
        Page<SysUser> page = new Page<>(pageNo, pageSize);
        IPage<SysUser> result = sysUserService.page(page);
        return ApiResponse.success(result);
    }

    @Operation(summary = "创建后台用户")
    @PostMapping("/create")
    public ApiResponse<Void> create(@RequestBody SysUser sysUser) {
        if (sysUserService.checkUserNameUnique(sysUser.getId(), sysUser.getUsername())) {
            return ApiResponse.error(500, "新增用户'" + sysUser.getUsername() + "'失败，登录账号已存在");
        }
        if (sysUserService.checkPhoneUnique(sysUser.getId(), sysUser.getPhoneNumber())) {
            return ApiResponse.error(500, "新增用户'" + sysUser.getUsername() + "'失败，手机号码已存在");
        }
        sysUserService.save(sysUser);
        return ApiResponse.success("操作成功",null);
    }

    @Operation(summary = "更新后台用户")
    @PutMapping("/update")
    public ApiResponse<Void> update(@RequestBody SysUser sysUser) {
        sysUserService.updateById(sysUser);
        return ApiResponse.success("操作成功",null);
    }

    @Operation(summary = "删除后台用户")
    @DeleteMapping("/delete")
    public ApiResponse<Void> delete(@RequestParam Integer sysUserId) {
        sysUserService.deleteSysUser(sysUserId);
        return ApiResponse.success("操作成功",null);
    }
}
