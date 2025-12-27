package com.ruoyi.api.controller.base;

import com.ruoyi.base.domain.BaseSwiper;
import com.ruoyi.base.mapper.BaseSwiperMapper;
import com.ruoyi.common.core.controller.BaseController;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/base/swiper")
public class ApiBaseSwiperController extends BaseController
{
    @Resource
    private BaseSwiperMapper mapper;

    @GetMapping("all")
    public List<BaseSwiper> all(BaseSwiper baseSwiper)
    {
        return mapper.selectBaseSwiperList(baseSwiper);
    }

}
