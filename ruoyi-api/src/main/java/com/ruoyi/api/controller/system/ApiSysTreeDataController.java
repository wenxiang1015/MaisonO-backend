package com.ruoyi.api.controller.system;

import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.system.domain.SysTreeData;
import com.ruoyi.system.mapper.SysTreeDataMapper;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/system/treeData")
public class ApiSysTreeDataController extends BaseController
{
    @Resource
    private SysTreeDataMapper mapper;

    @GetMapping("all")
    public List<SysTreeData> all(SysTreeData sysTreeData)
    {
        return mapper.selectSysTreeDataList(sysTreeData);
    }

}
