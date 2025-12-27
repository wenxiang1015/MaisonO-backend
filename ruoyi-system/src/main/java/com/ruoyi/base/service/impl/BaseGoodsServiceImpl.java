package com.ruoyi.base.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.ruoyi.base.domain.BaseGoods;
import com.ruoyi.base.mapper.BaseGoodsCategoryMapper;
import com.ruoyi.base.mapper.BaseGoodsMapper;
import com.ruoyi.base.service.IBaseGoodsService;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.SecurityUtils;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class BaseGoodsServiceImpl implements IBaseGoodsService 
{
    @Resource
    private BaseGoodsMapper mapper;
    @Resource
    private BaseGoodsCategoryMapper categoryMapper;

    @Override
    public BaseGoods selectBaseGoodsById(Long id) {
        BaseGoods baseGoods = mapper.selectBaseGoodsById(id);
        List<Long> categoryIds = categoryMapper.selectCategoryIdsByGoodsId(id);
        if(CollUtil.isNotEmpty(categoryIds)){
            baseGoods.setCategoryIds(categoryIds);
        }
        return baseGoods;
    }

    @Transactional
    @Override
    public void insertBaseGoods(BaseGoods baseGoods)
    {
        baseGoods.setCreateBy(SecurityUtils.getUsername());
        baseGoods.setCreateTime(DateUtils.getNowDate());
        mapper.insertBaseGoods(baseGoods);

        if(CollUtil.isNotEmpty(baseGoods.getCategoryIds())) {
            categoryMapper.batchInsertBaseGoodsCategory(baseGoods.getId(),baseGoods.getCategoryIds());
        }
    }

    @Transactional
    @Override
    public void updateBaseGoods(BaseGoods baseGoods)
    {
        baseGoods.setUpdateBy(SecurityUtils.getUsername());
        baseGoods.setUpdateTime(DateUtils.getNowDate());
        mapper.updateBaseGoods(baseGoods);

        categoryMapper.deleteBaseGoodsCategoryByGoodsId(baseGoods.getId());
        if(CollUtil.isNotEmpty(baseGoods.getCategoryIds())) {
            categoryMapper.batchInsertBaseGoodsCategory(baseGoods.getId(),baseGoods.getCategoryIds());
        }
    }

}
