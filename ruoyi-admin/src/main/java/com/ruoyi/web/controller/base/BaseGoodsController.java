package com.ruoyi.web.controller.base;

import com.ruoyi.base.domain.BaseGoods;
import com.ruoyi.base.mapper.BaseGoodsMapper;
import com.ruoyi.base.service.IBaseGoodsService;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/base/goods")
public class BaseGoodsController extends BaseController
{
    @Resource
    private BaseGoodsMapper mapper;
    @Resource
    private IBaseGoodsService service;

    @PreAuthorize("@ss.hasPermi('base:goods:list')")
    @GetMapping("/list")
    public TableDataInfo list(BaseGoods baseGoods)
    {
        startPage();
        List<BaseGoods> list = mapper.selectBaseGoodsList(baseGoods);
        return getDataTable(list);
    }

    @PreAuthorize("@ss.hasPermi('base:goods:export')")
    @Log(title = "商品", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BaseGoods baseGoods)
    {
        List<BaseGoods> list = mapper.selectBaseGoodsList(baseGoods);
        ExcelUtil<BaseGoods> util = new ExcelUtil<BaseGoods>(BaseGoods.class);
        util.exportExcel(response, list, "商品数据");
    }

    @PreAuthorize("@ss.hasPermi('base:goods:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(service.selectBaseGoodsById(id));
    }

    @PreAuthorize("@ss.hasPermi('base:goods:add')")
    @Log(title = "商品", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BaseGoods baseGoods)
    {
        try {
            service.insertBaseGoods(baseGoods);
            return AjaxResult.success();
        } catch (Exception e) {
            e.printStackTrace();
            return AjaxResult.error(e.getMessage());
        }
    }

    @PreAuthorize("@ss.hasPermi('base:goods:edit')")
    @Log(title = "商品", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BaseGoods baseGoods)
    {
        try {
            service.updateBaseGoods(baseGoods);
            return AjaxResult.success();
        } catch (Exception e) {
            e.printStackTrace();
            return AjaxResult.error(e.getMessage());
        }
    }

    @PreAuthorize("@ss.hasPermi('base:goods:remove')")
    @Log(title = "商品", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(mapper.deleteBaseGoodsByIds(ids));
    }

}
