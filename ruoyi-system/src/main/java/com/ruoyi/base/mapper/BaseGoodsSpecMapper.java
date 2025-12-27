package com.ruoyi.base.mapper;

import java.util.List;
import com.ruoyi.base.domain.BaseGoodsSpec;

public interface BaseGoodsSpecMapper 
{
    public BaseGoodsSpec selectBaseGoodsSpecById(Long id);

    public List<BaseGoodsSpec> selectBaseGoodsSpecList(BaseGoodsSpec baseGoodsSpec);

    public int insertBaseGoodsSpec(BaseGoodsSpec baseGoodsSpec);

    public int updateBaseGoodsSpec(BaseGoodsSpec baseGoodsSpec);

    public int deleteBaseGoodsSpecById(Long id);

    public int deleteBaseGoodsSpecByIds(Long[] ids);
}
