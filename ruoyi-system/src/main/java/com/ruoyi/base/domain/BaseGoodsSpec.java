package com.ruoyi.base.domain;

import com.ruoyi.common.annotation.Excel;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.math.BigDecimal;

public class BaseGoodsSpec extends BaseGoods
{
    private static final long serialVersionUID = 1L;

    private Long id;

    private Long goodsId;

    @Excel(name = "规格")
    private String spec;

    @Excel(name = "库存数量")
    private BigDecimal nums;

    @Excel(name = "成本价")
    private BigDecimal costPrice;

    @Excel(name = "含税价")
    private BigDecimal price;

    @Excel(name = "销售价")
    private BigDecimal salePrice;

    @Excel(name = "会员价")
    private BigDecimal memberPrice;

    private String delFlag;

    public Long getGoodsId() {
        return goodsId;
    }

    public void setGoodsId(Long goodsId) {
        this.goodsId = goodsId;
    }

    public void setId(Long id)
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }

    public void setSpec(String spec) 
    {
        this.spec = spec;
    }

    public String getSpec() 
    {
        return spec;
    }

    public void setNums(BigDecimal nums) 
    {
        this.nums = nums;
    }

    public BigDecimal getNums() 
    {
        return nums;
    }

    public void setCostPrice(BigDecimal costPrice) 
    {
        this.costPrice = costPrice;
    }

    public BigDecimal getCostPrice() 
    {
        return costPrice;
    }

    public void setPrice(BigDecimal price) 
    {
        this.price = price;
    }

    public BigDecimal getPrice() 
    {
        return price;
    }

    public void setSalePrice(BigDecimal salePrice) 
    {
        this.salePrice = salePrice;
    }

    public BigDecimal getSalePrice() 
    {
        return salePrice;
    }

    public void setMemberPrice(BigDecimal memberPrice) 
    {
        this.memberPrice = memberPrice;
    }

    public BigDecimal getMemberPrice() 
    {
        return memberPrice;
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
            .append("spec", getSpec())
            .append("nums", getNums())
            .append("costPrice", getCostPrice())
            .append("price", getPrice())
            .append("salePrice", getSalePrice())
            .append("memberPrice", getMemberPrice())
            .append("delFlag", getDelFlag())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .append("remark", getRemark())
            .toString();
    }
}
