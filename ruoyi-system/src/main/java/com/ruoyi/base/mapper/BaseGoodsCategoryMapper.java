package com.ruoyi.base.mapper;

import com.ruoyi.base.domain.BaseGoodsCategory;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface BaseGoodsCategoryMapper 
{

    List<BaseGoodsCategory> selectBaseGoodsCategoryList(BaseGoodsCategory baseGoodsCategory);

    List<Long> selectCategoryIdsByGoodsId(@Param("goodsId")Long goodsId);

    int deleteBaseGoodsCategoryByGoodsId(@Param("goodsId") Long goodsId);

    void batchInsertBaseGoodsCategory(@Param("goodsId")Long goodsId,@Param("categoryIds") List<Long> categoryIds);

}
