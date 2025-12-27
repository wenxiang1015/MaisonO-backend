package com.ruoyi.api.controller.base;

import com.ruoyi.base.domain.BaseHotSearch;
import com.ruoyi.base.mapper.BaseHotSearchMapper;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.utils.DateUtils;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("api/base/search")
public class ApiBaseHotSearchController extends BaseController
{
    @Resource
    private BaseHotSearchMapper mapper;

    @GetMapping("all")
    public List<BaseHotSearch> all(BaseHotSearch baseHotSearch)
    {
        return mapper.selectBaseHotSearchList(baseHotSearch);
    }

    @PutMapping("addNums")
    public AjaxResult addNums(@RequestBody BaseHotSearch baseHotSearch)
    {
        try {
            BaseHotSearch search = mapper.selectBaseHotSearchByWord(baseHotSearch.getWord());
            if(search != null) {
                BaseHotSearch params = new BaseHotSearch();
                params.setId(search.getId());
                params.setNums(search.getNums().add(BigDecimal.ONE));
                mapper.updateBaseHotSearch(params);
                return AjaxResult.success();
            } else {
                baseHotSearch.setNums(BigDecimal.ONE);
                baseHotSearch.setCreateTime(DateUtils.getNowDate());
                mapper.insertBaseHotSearch(baseHotSearch);
            }
            return AjaxResult.success();
        } catch (Exception e) {
            e.printStackTrace();
            return AjaxResult.error(e.getMessage());
        }
    }

}
