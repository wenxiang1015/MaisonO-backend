package com.ruoyi.api.controller.base;

import com.ruoyi.base.domain.BaseGoodsSpec;
import com.ruoyi.base.mapper.BaseGoodsSpecMapper;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.SecurityUtils;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/base/goodsSpec")
public class ApiBaseGoodsSpecController extends BaseController
{
    @Resource
    private BaseGoodsSpecMapper mapper;

    @GetMapping("list")
    public TableDataInfo list(BaseGoodsSpec baseGoodsSpec)
    {
        startPage();
        List<BaseGoodsSpec> list = mapper.selectBaseGoodsSpecList(baseGoodsSpec);
        return getDataTable(list);
    }

    @GetMapping(value = "{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(mapper.selectBaseGoodsSpecById(id));
    }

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

    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(mapper.deleteBaseGoodsSpecByIds(ids));
    }

    @GetMapping("all")
    public List<BaseGoodsSpec> all(BaseGoodsSpec baseGoodsSpec)
    {
        return mapper.selectBaseGoodsSpecList(baseGoodsSpec);
    }

}
