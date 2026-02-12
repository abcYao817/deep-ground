package com.deep.ground.admin.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.deep.ground.admin.entiy.SysUser;


public interface ISysUserService  extends IService<SysUser> {
    void deleteSysUser(Integer sysUserId);

    boolean checkUserNameUnique(Integer userId,String username);

    boolean checkPhoneUnique(Integer userId,String tel);
}
