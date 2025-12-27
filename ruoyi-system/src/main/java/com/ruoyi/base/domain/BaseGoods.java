package com.ruoyi.base.domain;

import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.List;

public class BaseGoods extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    private Long id;

    @Excel(name = "商品编号")
    private String code;

    @Excel(name = "商品名称")
    private String name;

    @Excel(name = "封面图")
    private String img;

    @Excel(name = "轮播图")
    private String swiperImgs;

    @Excel(name = "详情图")
    private String detailImgs;

    @Excel(name = "视频")
    private String video;

    @Excel(name = "简述")
    private String label;

    @Excel(name = "产品描述")
    private String description;

    /**
     * treeData type = 0
     */
    private List<Long> categoryIds;

    private Long categoryId;

    private String delFlag;

    public Long getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(Long categoryId) {
        this.categoryId = categoryId;
    }

    public List<Long> getCategoryIds() {
        return categoryIds;
    }

    public void setCategoryIds(List<Long> categoryIds) {
        this.categoryIds = categoryIds;
    }

    public void setId(Long id)
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }

    public void setCode(String code) 
    {
        this.code = code;
    }

    public String getCode() 
    {
        return code;
    }

    public void setName(String name) 
    {
        this.name = name;
    }

    public String getName() 
    {
        return name;
    }

    public void setImg(String img) 
    {
        this.img = img;
    }

    public String getImg() 
    {
        return img;
    }

    public void setSwiperImgs(String swiperImgs) 
    {
        this.swiperImgs = swiperImgs;
    }

    public String getSwiperImgs() 
    {
        return swiperImgs;
    }

    public void setDetailImgs(String detailImgs) 
    {
        this.detailImgs = detailImgs;
    }

    public String getDetailImgs() 
    {
        return detailImgs;
    }

    public void setVideo(String video) 
    {
        this.video = video;
    }

    public String getVideo() 
    {
        return video;
    }

    public void setLabel(String label) 
    {
        this.label = label;
    }

    public String getLabel() 
    {
        return label;
    }

    public void setDescription(String description) 
    {
        this.description = description;
    }

    public String getDescription() 
    {
        return description;
    }

    public void setDelFlag(String delFlag) 
    {
        this.delFlag = delFlag;
    }

    public String getDelFlag() 
    {
        return delFlag;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("code", getCode())
            .append("name", getName())
            .append("img", getImg())
            .append("swiperImgs", getSwiperImgs())
            .append("detailImgs", getDetailImgs())
            .append("video", getVideo())
            .append("label", getLabel())
            .append("description", getDescription())
            .append("delFlag", getDelFlag())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .append("remark", getRemark())
            .toString();
    }
}
