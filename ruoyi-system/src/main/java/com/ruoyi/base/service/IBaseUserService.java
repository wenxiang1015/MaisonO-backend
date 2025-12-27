package com.ruoyi.base.service;

import com.ruoyi.base.domain.BaseUser;

import java.util.List;

/**
 * 基础用户Service接口
 * 
 * @author ruoyi
 * @date 2025-12-12
 */
public interface IBaseUserService 
{

    public BaseUser selectBaseUserById(Long id);

    public List<BaseUser> selectBaseUserList(BaseUser baseUser);

    public int insertBaseUser(BaseUser baseUser);

    public int updateBaseUser(BaseUser baseUser);

    public int deleteBaseUserByIds(Long[] ids);

    public int deleteBaseUserById(Long id);

}
