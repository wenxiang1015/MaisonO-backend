package com.ruoyi.web.controller.base;

import java.util.List;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.poi.ExcelUtil;
import jakarta.annotation.Resource;
import com.ruoyi.base.domain.BaseGoodsSpec;
import com.ruoyi.base.mapper.BaseGoodsSpecMapper;

@RestController
@RequestMapping("/base/goodsSpec")
public class BaseGoodsSpecController extends BaseController
{
    @Resource
    private BaseGoodsSpecMapper mapper;

    @PreAuthorize("@ss.hasPermi('base:goodsSpec:list')")
    @GetMapping("/list")
    public TableDataInfo list(BaseGoodsSpec baseGoodsSpec)
    {
        startPage();
        List<BaseGoodsSpec> list = mapper.selectBaseGoodsSpecList(baseGoodsSpec);
        return getDataTable(list);
    }

    @PreAuthorize("@ss.hasPermi('base:goodsSpec:export')")
    @Log(title = "商品规格", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BaseGoodsSpec baseGoodsSpec)
    {
        List<BaseGoodsSpec> list = mapper.selectBaseGoodsSpecList(baseGoodsSpec);
        ExcelUtil<BaseGoodsSpec> util = new ExcelUtil<BaseGoodsSpec>(BaseGoodsSpec.class);
        util.exportExcel(response, list, "商品规格数据");
    }

    @PreAuthorize("@ss.hasPermi('base:goodsSpec:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(mapper.selectBaseGoodsSpecById(id));
    }

    @PreAuthorize("@ss.hasPermi('base:goodsSpec:add')")
    @Log(title = "商品规格", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BaseGoodsSpec baseGoodsSpec)
    {
        try {
            baseGoodsSpec.setCreateBy(SecurityUtils.getUsername());
            baseGoodsSpec.setCreateTime(DateUtils.getNowDate());
            mapper.insertBaseGoodsSpec(baseGoodsSpec);
            return AjaxResult.success();
        } catch (Exception e) {
            e.printStackTrace();
            return AjaxResult.error(e.getMessage());
        }
    }

    @PreAuthorize("@ss.hasPermi('base:goodsSpec:edit')")
    @Log(title = "商品规格", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BaseGoodsSpec baseGoodsSpec)
    {
        try {
            baseGoodsSpec.setUpdateBy(SecurityUtils.getUsername());
            baseGoodsSpec.setUpdateTime(DateUtils.getNowDate());
            mapper.updateBaseGoodsSpec(baseGoodsSpec);
            return AjaxResult.success();
        } catch (Exception e) {
            e.printStackTrace();
            return AjaxResult.error(e.getMessage());
        }
    }

    @PreAuthorize("@ss.hasPermi('base:goodsSpec:remove')")
    @Log(title = "商品规格", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(mapper.deleteBaseGoodsSpecByIds(ids));
    }

}
