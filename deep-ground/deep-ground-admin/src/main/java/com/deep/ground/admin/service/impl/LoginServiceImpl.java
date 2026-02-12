package com.deep.ground.admin.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;

import com.deep.ground.admin.controller.LoginController;
import com.deep.ground.admin.entiy.SysUser;
import com.deep.ground.admin.mapper.SysUserMapper;
import com.deep.ground.admin.service.LoginService;
import com.deep.ground.admin.utils.JwtUtil;
import com.deep.ground.admin.utils.RedisUtil;
import com.deep.ground.common.exception.SxkfException;
import com.deep.ground.common.vo.LoginResponseVO;
import com.deep.ground.common.vo.UserInfoVO;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

@Service
public class LoginServiceImpl implements LoginService {

    @Resource
    private RedisUtil redisUtil;
    @Resource
    private SysUserMapper sysUserMapper;

    private static final String CAPTCHA_PREFIX = "CAPTCHA:";


    @Override
    public void logout() {

    }

    @Override
    public LoginResponseVO sysUserLogin(LoginController.LoginParam param) {
        SysUser sysUser = sysUserMapper.selectOne(new LambdaQueryWrapper<SysUser>()
                .eq(SysUser::getUsername, param.getUsername())
                .eq(SysUser::getPassword, param.getPassword())
                .eq(SysUser::getIsDelete, 0));
        if (sysUser == null) {
            throw new SxkfException("用户名或密码错误");
        }
        return createLogVo(sysUser);
    }




    private LoginResponseVO createLogVo(SysUser sysUser) {
        // 创建返回对象
        LoginResponseVO loginResponseVO = new LoginResponseVO();

        // 生成 token
        String token = JwtUtil.createJWT(sysUser.getId().toString());
        loginResponseVO.setToken(token);

        // 构建用户信息对象
        UserInfoVO userInfoVO = new UserInfoVO();
        userInfoVO.setId(sysUser.getId().longValue());
        userInfoVO.setUsername(sysUser.getUsername());
        userInfoVO.setNickname(sysUser.getNickName());
        userInfoVO.setAvatar(sysUser.getAvatar());

        // 暂时不设置角色列表
        // userInfoVO.setRoles(Collections.emptyList());

        loginResponseVO.setUserInfo(userInfoVO);

//        // 设置时间戳
//        loginResponseVO.setTimestamp(System.currentTimeMillis());

//        // 将 token 缓存到 redis
//        String redisUserTokenKey = AuthenticationConstants.BACKSTAGE_USER_LOGIN_TOKEN + sysUser.getId();
//        redisUtil.set(redisUserTokenKey, token, JwtUtil.JWT_TTL / 1000);

        return loginResponseVO;
    }
}
