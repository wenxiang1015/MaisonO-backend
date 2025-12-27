package com.ruoyi.web.controller.base;

import com.ruoyi.base.domain.BaseHotSearch;
import com.ruoyi.base.mapper.BaseHotSearchMapper;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.poi.ExcelUtil;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/base/search")
public class BaseHotSearchController extends BaseController
{
    @Resource
    private BaseHotSearchMapper mapper;

    @PreAuthorize("@ss.hasPermi('base:search:list')")
    @GetMapping("/list")
    public TableDataInfo list(BaseHotSearch baseHotSearch)
    {
        startPage();
        List<BaseHotSearch> list = mapper.selectBaseHotSearchList(baseHotSearch);
        return getDataTable(list);
    }

    @PreAuthorize("@ss.hasPermi('base:search:export')")
    @Log(title = "热门搜索", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BaseHotSearch baseHotSearch)
    {
        List<BaseHotSearch> list = mapper.selectBaseHotSearchList(baseHotSearch);
        ExcelUtil<BaseHotSearch> util = new ExcelUtil<BaseHotSearch>(BaseHotSearch.class);
        util.exportExcel(response, list, "热门搜索数据");
    }

    @PreAuthorize("@ss.hasPermi('base:search:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(mapper.selectBaseHotSearchById(id));
    }

    @PreAuthorize("@ss.hasPermi('base:search:add')")
    @Log(title = "热门搜索", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BaseHotSearch baseHotSearch)
    {
        try {
            baseHotSearch.setCreateBy(SecurityUtils.getUsername());
            baseHotSearch.setCreateTime(DateUtils.getNowDate());
            mapper.insertBaseHotSearch(baseHotSearch);
            return AjaxResult.success();
        } catch (Exception e) {
            e.printStackTrace();
            return AjaxResult.error(e.getMessage());
        }
    }

    @PreAuthorize("@ss.hasPermi('base:search:edit')")
    @Log(title = "热门搜索", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BaseHotSearch baseHotSearch)
    {
        try {
            baseHotSearch.setUpdateBy(SecurityUtils.getUsername());
            baseHotSearch.setUpdateTime(DateUtils.getNowDate());
            mapper.updateBaseHotSearch(baseHotSearch);
            return AjaxResult.success();
        } catch (Exception e) {
            e.printStackTrace();
            return AjaxResult.error(e.getMessage());
        }
    }

    @PreAuthorize("@ss.hasPermi('base:search:remove')")
    @Log(title = "热门搜索", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(mapper.deleteBaseHotSearchByIds(ids));
    }

}
