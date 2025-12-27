package com.ruoyi.api.controller.base;

import com.ruoyi.base.domain.BaseGoods;
import com.ruoyi.base.mapper.BaseGoodsMapper;
import com.ruoyi.base.service.IBaseGoodsService;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/base/goods")
public class ApiBaseGoodsController extends BaseController
{
    @Resource
    private BaseGoodsMapper mapper;
    @Resource
    private IBaseGoodsService service;

    @GetMapping("/list")
    public TableDataInfo list(BaseGoods baseGoods)
    {
        startPage();
        List<BaseGoods> list = mapper.selectBaseGoodsList(baseGoods);
        return getDataTable(list);
    }

    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(service.selectBaseGoodsById(id));
    }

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

    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(mapper.deleteBaseGoodsByIds(ids));
    }

}
