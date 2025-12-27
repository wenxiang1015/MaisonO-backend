package com.ruoyi.base.service;

import com.ruoyi.base.domain.BaseGoods;

public interface IBaseGoodsService 
{

    BaseGoods selectBaseGoodsById(Long id);

    public void insertBaseGoods(BaseGoods baseGoods);

    public void updateBaseGoods(BaseGoods baseGoods);

}
