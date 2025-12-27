package com.ruoyi.web.controller.system;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.system.domain.SysTreeData;
import com.ruoyi.system.mapper.SysTreeDataMapper;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/system/treeData")
public class SysTreeDataController extends BaseController
{
    @Resource
    private SysTreeDataMapper mapper;

    @PreAuthorize("@ss.hasPermi('system:treeData:list')")
    @GetMapping("/list")
    public TableDataInfo list(SysTreeData sysTreeData)
    {
        startPage();
        List<SysTreeData> list = mapper.selectSysTreeDataList(sysTreeData);
        return getDataTable(list);
    }

    @PreAuthorize("@ss.hasPermi('system:treeData:export')")
    @Log(title = "树形结构", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, SysTreeData sysTreeData)
    {
        List<SysTreeData> list = mapper.selectSysTreeDataList(sysTreeData);
        ExcelUtil<SysTreeData> util = new ExcelUtil<SysTreeData>(SysTreeData.class);
        util.exportExcel(response, list, "树形结构数据");
    }

    @PreAuthorize("@ss.hasPermi('system:treeData:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(mapper.selectSysTreeDataById(id));
    }

    @PreAuthorize("@ss.hasPermi('system:treeData:add')")
    @Log(title = "树形结构", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody SysTreeData sysTreeData)
    {
        try {
            sysTreeData.setCreateBy(SecurityUtils.getUsername());
            sysTreeData.setCreateTime(DateUtils.getNowDate());
            mapper.insertSysTreeData(sysTreeData);
            return success();
        } catch (Exception e) {
            e.printStackTrace();
            return error(e.getMessage());
        }
    }

    @PreAuthorize("@ss.hasPermi('system:treeData:edit')")
    @Log(title = "树形结构", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody SysTreeData sysTreeData)
    {
        try {
            sysTreeData.setUpdateTime(DateUtils.getNowDate());
            sysTreeData.setUpdateBy(SecurityUtils.getUsername());
            mapper.updateSysTreeData(sysTreeData);
            return success();
        } catch (Exception e) {
            e.printStackTrace();
            return error(e.getMessage());
        }
    }

    @PreAuthorize("@ss.hasPermi('system:treeData:remove')")
    @Log(title = "树形结构", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(mapper.deleteSysTreeDataByIds(ids));
    }

    @GetMapping("all")
    public List<SysTreeData> all(SysTreeData sysTreeData)
    {
        return mapper.selectSysTreeDataList(sysTreeData);
    }

}
