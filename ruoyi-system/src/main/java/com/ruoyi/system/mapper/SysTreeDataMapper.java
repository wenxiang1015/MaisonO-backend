package com.ruoyi.system.mapper;

import com.ruoyi.system.domain.SysTreeData;

import java.util.List;

public interface SysTreeDataMapper 
{
    public SysTreeData selectSysTreeDataById(Long id);

    public List<SysTreeData> selectSysTreeDataList(SysTreeData sysTreeData);

    public int insertSysTreeData(SysTreeData sysTreeData);

    public int updateSysTreeData(SysTreeData sysTreeData);

    public int deleteSysTreeDataById(Long id);

    public int deleteSysTreeDataByIds(Long[] ids);
}
