package com.ruoyi.base.mapper;

import com.ruoyi.base.domain.BaseUser;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface BaseUserMapper 
{

    BaseUser selectBaseUserById(Long id);

    List<BaseUser> selectBaseUserList(BaseUser baseUser);

    int insertBaseUser(BaseUser baseUser);

    int updateBaseUser(BaseUser baseUser);

    int deleteBaseUserById(Long id);

    int deleteBaseUserByIds(Long[] ids);

    BaseUser selectBaseUserByMobileNo(@Param("mobileNo") String mobileNo);

}
