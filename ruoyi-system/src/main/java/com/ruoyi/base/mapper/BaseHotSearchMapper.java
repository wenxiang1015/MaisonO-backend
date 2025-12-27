package com.ruoyi.base.mapper;

import com.ruoyi.base.domain.BaseHotSearch;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface BaseHotSearchMapper 
{

    public BaseHotSearch selectBaseHotSearchById(Long id);

    public List<BaseHotSearch> selectBaseHotSearchList(BaseHotSearch baseHotSearch);

    public int insertBaseHotSearch(BaseHotSearch baseHotSearch);

    public int updateBaseHotSearch(BaseHotSearch baseHotSearch);

    public int deleteBaseHotSearchByIds(Long[] ids);

    BaseHotSearch selectBaseHotSearchByWord(@Param("word") String word);

}
