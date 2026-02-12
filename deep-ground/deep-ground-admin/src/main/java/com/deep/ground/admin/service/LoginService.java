package com.deep.ground.admin.service;


import com.deep.ground.admin.controller.LoginController;
import com.deep.ground.common.vo.LoginResponseVO;


/**
 * @author yyl25
 */
public interface LoginService  {


    void logout();

    LoginResponseVO sysUserLogin(LoginController.LoginParam param);
}
