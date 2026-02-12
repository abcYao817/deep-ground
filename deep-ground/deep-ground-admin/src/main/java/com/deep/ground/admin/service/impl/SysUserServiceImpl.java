package com.deep.ground.admin.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import com.deep.ground.admin.entiy.SysUser;
import com.deep.ground.admin.mapper.SysUserMapper;
import com.deep.ground.admin.service.ISysUserService;
import com.deep.ground.admin.utils.CheckEmptyUtil;
import org.springframework.stereotype.Service;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author Keria
 * @since 2025-08-05
 */
@Service
public class SysUserServiceImpl extends ServiceImpl<SysUserMapper, SysUser> implements ISysUserService {

    @Override
    public void deleteSysUser(Integer sysUserId) {
        //todo 删除后台用户附带的其他数据
        removeById(sysUserId);
    }

    @Override
    public boolean checkUserNameUnique(Integer userId,String username) {
        SysUser info = getOne(new LambdaQueryWrapper<SysUser>().eq(SysUser::getUsername, username));
        return !CheckEmptyUtil.isEmpty(info);
    }

    @Override
    public boolean checkPhoneUnique(Integer userId, String tel) {
        SysUser info = getOne(new LambdaQueryWrapper<SysUser>().eq(SysUser::getPhoneNumber, tel));
        return !CheckEmptyUtil.isEmpty(info);
    }
}
