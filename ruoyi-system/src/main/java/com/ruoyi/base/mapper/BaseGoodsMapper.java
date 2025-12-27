package com.ruoyi.base.mapper;

import java.util.List;
import com.ruoyi.base.domain.BaseGoods;

public interface BaseGoodsMapper 
{
    public BaseGoods selectBaseGoodsById(Long id);

    public List<BaseGoods> selectBaseGoodsList(BaseGoods baseGoods);

    public int insertBaseGoods(BaseGoods baseGoods);

    public int updateBaseGoods(BaseGoods baseGoods);

    public int deleteBaseGoodsById(Long id);

    public int deleteBaseGoodsByIds(Long[] ids);
}
