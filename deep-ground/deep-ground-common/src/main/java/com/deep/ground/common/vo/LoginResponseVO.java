package com.deep.ground.common.vo;

import lombok.Data;

@Data
public class LoginResponseVO {

    /**
     * 登录 token
     */
    private String token;

    /**
     * 用户信息
     */
    private UserInfoVO userInfo;

//    /**
//     * 时间戳（毫秒）
//     */
//    private Long timestamp;
}
