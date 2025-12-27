package com.ruoyi.web.controller.base;

import com.ruoyi.base.domain.BaseSwiper;
import com.ruoyi.base.mapper.BaseSwiperMapper;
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
@RequestMapping("/base/swiper")
public class BaseSwiperController extends BaseController
{
    @Resource
    private BaseSwiperMapper mapper;

    @PreAuthorize("@ss.hasPermi('base:swiper:list')")
    @GetMapping("/list")
    public TableDataInfo list(BaseSwiper baseSwiper)
    {
        startPage();
        List<BaseSwiper> list = mapper.selectBaseSwiperList(baseSwiper);
        return getDataTable(list);
    }

    @PreAuthorize("@ss.hasPermi('base:swiper:export')")
    @Log(title = "轮播图", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BaseSwiper baseSwiper)
    {
        List<BaseSwiper> list = mapper.selectBaseSwiperList(baseSwiper);
        ExcelUtil<BaseSwiper> util = new ExcelUtil<BaseSwiper>(BaseSwiper.class);
        util.exportExcel(response, list, "轮播图数据");
    }

    @PreAuthorize("@ss.hasPermi('base:swiper:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(mapper.selectBaseSwiperById(id));
    }

    @PreAuthorize("@ss.hasPermi('base:swiper:add')")
    @Log(title = "轮播图", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BaseSwiper baseSwiper)
    {
        try {
            baseSwiper.setCreateBy(SecurityUtils.getUsername());
            baseSwiper.setCreateTime(DateUtils.getNowDate());
            mapper.insertBaseSwiper(baseSwiper);
            return AjaxResult.success();
        } catch (Exception e) {
            e.printStackTrace();
            return AjaxResult.error(e.getMessage());
        }
    }

    @PreAuthorize("@ss.hasPermi('base:swiper:edit')")
    @Log(title = "轮播图", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BaseSwiper baseSwiper)
    {
        try {
            baseSwiper.setUpdateBy(SecurityUtils.getUsername());
            baseSwiper.setUpdateTime(DateUtils.getNowDate());
            mapper.updateBaseSwiper(baseSwiper);
            return AjaxResult.success();
        } catch (Exception e) {
            e.printStackTrace();
            return AjaxResult.error(e.getMessage());
        }
    }

    @PreAuthorize("@ss.hasPermi('base:swiper:remove')")
    @Log(title = "轮播图", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(mapper.deleteBaseSwiperByIds(ids));
    }

    @GetMapping("all")
    public List<BaseSwiper> all(BaseSwiper baseSwiper)
    {
        return mapper.selectBaseSwiperList(baseSwiper);
    }

}
