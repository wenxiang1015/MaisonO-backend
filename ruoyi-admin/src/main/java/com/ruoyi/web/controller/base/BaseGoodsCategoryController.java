package com.ruoyi.web.controller.base;

import com.ruoyi.base.domain.BaseGoodsCategory;
import com.ruoyi.base.mapper.BaseGoodsCategoryMapper;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/base/goodsCategory")
public class BaseGoodsCategoryController extends BaseController
{
    @Resource
    private BaseGoodsCategoryMapper mapper;

    @PreAuthorize("@ss.hasPermi('base:goodsCategory:list')")
    @GetMapping("/list")
    public TableDataInfo list(BaseGoodsCategory baseGoodsCategory)
    {
        startPage();
        List<BaseGoodsCategory> list = mapper.selectBaseGoodsCategoryList(baseGoodsCategory);
        return getDataTable(list);
    }

    @PreAuthorize("@ss.hasPermi('base:goodsCategory:export')")
    @Log(title = "商品类别关系", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BaseGoodsCategory baseGoodsCategory)
    {
        List<BaseGoodsCategory> list = mapper.selectBaseGoodsCategoryList(baseGoodsCategory);
        ExcelUtil<BaseGoodsCategory> util = new ExcelUtil<BaseGoodsCategory>(BaseGoodsCategory.class);
        util.exportExcel(response, list, "商品类别关系数据");
    }

}
