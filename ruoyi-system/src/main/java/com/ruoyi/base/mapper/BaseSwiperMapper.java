package com.ruoyi.base.mapper;

import java.util.List;
import com.ruoyi.base.domain.BaseSwiper;

public interface BaseSwiperMapper 
{
    public BaseSwiper selectBaseSwiperById(Long id);

    public List<BaseSwiper> selectBaseSwiperList(BaseSwiper baseSwiper);

    public int insertBaseSwiper(BaseSwiper baseSwiper);

    public int updateBaseSwiper(BaseSwiper baseSwiper);

    public int deleteBaseSwiperById(Long id);

    public int deleteBaseSwiperByIds(Long[] ids);
}
