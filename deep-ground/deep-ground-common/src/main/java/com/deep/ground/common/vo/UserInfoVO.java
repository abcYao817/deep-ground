package com.deep.ground.common.vo;

import lombok.Data;

import java.util.List;

@Data
public class UserInfoVO {
    /**
     * 用户ID
     */
    private Long id;

    /**
     * 用户名
     */
    private String username;

    /**
     * 昵称
     */
    private String nickname;

    /**
     * 头像地址
     */
    private String avatar;

    /**
     * 角色列表
     */
    private List<String> roles;

//    /**
//     * 权限列表
//     */
//    private List<String> permissions;
}
