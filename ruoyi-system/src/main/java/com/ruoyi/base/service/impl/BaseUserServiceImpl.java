package com.ruoyi.base.service.impl;

import com.ruoyi.base.domain.BaseUser;
import com.ruoyi.base.mapper.BaseUserMapper;
import com.ruoyi.base.service.IBaseUserService;
import com.ruoyi.common.utils.DateUtils;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 基础用户Service业务层处理
 * 
 * @author ruoyi
 * @date 2025-12-12
 */
@Service
public class BaseUserServiceImpl implements IBaseUserService 
{
    @Resource
    private BaseUserMapper baseUserMapper;

    @Override
    public BaseUser selectBaseUserById(Long id)
    {
        return baseUserMapper.selectBaseUserById(id);
    }

    @Override
    public List<BaseUser> selectBaseUserList(BaseUser baseUser)
    {
        return baseUserMapper.selectBaseUserList(baseUser);
    }

    @Override
    public int insertBaseUser(BaseUser baseUser)
    {
        baseUser.setCreateTime(DateUtils.getNowDate());
        return baseUserMapper.insertBaseUser(baseUser);
    }

    @Override
    public int updateBaseUser(BaseUser baseUser)
    {
        baseUser.setUpdateTime(DateUtils.getNowDate());
        return baseUserMapper.updateBaseUser(baseUser);
    }

    @Override
    public int deleteBaseUserByIds(Long[] ids)
    {
        return baseUserMapper.deleteBaseUserByIds(ids);
    }

    @Override
    public int deleteBaseUserById(Long id)
    {
        return baseUserMapper.deleteBaseUserById(id);
    }

}
