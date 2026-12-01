package com.ruoyi.order.domain;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 【请填写功能名称】对象 smbms_bill
 * 
 * @author ruoyi
 * @date 2026-12-01
 */
public class SmbmsBill extends BaseEntity
{
    private BillProvider provider;
    private static final long serialVersionUID = 1L;

    /** 主键ID */
    private Long id;

    /** 账单编码 */
    @Excel(name = "账单编码")
    private String billCode;

    /** 商品名称 */
    @Excel(name = "商品名称")
    private String productName;

    /** 商品描述 */
    @Excel(name = "商品描述")
    private String productDesc;

    /** 商品单位 */
    @Excel(name = "商品单位")
    private String productUnit;

    /** 商品数量 */
    @Excel(name = "商品数量")
    private BigDecimal productCount;

    /** 商品总额 */
    @Excel(name = "商品总额")
    private BigDecimal totalPrice;

    /** 是否支付（1：未支付 2：已支付） */
    @Excel(name = "是否支付", readConverterExp = "1=：未支付,2=：已支付")
    private Integer isPayment;

    /** 创建者（userId） */
    @Excel(name = "创建者", readConverterExp = "u=serId")
    private Long createdBy;

    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "创建时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date creationDate;

    /** 更新者（userId） */
    @Excel(name = "更新者", readConverterExp = "u=serId")
    private Long modifyBy;

    /** 更新时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "更新时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date modifyDate;

    /** 供应商ID */
    @Excel(name = "供应商ID")
    private Long providerId;

    public BillProvider getProvider(){return provider;}
    public void setProvider(BillProvider billProvider){this.provider = billProvider;}

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }

    public void setBillCode(String billCode) 
    {
        this.billCode = billCode;
    }

    public String getBillCode() 
    {
        return billCode;
    }

    public void setProductName(String productName) 
    {
        this.productName = productName;
    }

    public String getProductName() 
    {
        return productName;
    }

    public void setProductDesc(String productDesc) 
    {
        this.productDesc = productDesc;
    }

    public String getProductDesc() 
    {
        return productDesc;
    }

    public void setProductUnit(String productUnit) 
    {
        this.productUnit = productUnit;
    }

    public String getProductUnit() 
    {
        return productUnit;
    }

    public void setProductCount(BigDecimal productCount) 
    {
        this.productCount = productCount;
    }

    public BigDecimal getProductCount() 
    {
        return productCount;
    }

    public void setTotalPrice(BigDecimal totalPrice) 
    {
        this.totalPrice = totalPrice;
    }

    public BigDecimal getTotalPrice() 
    {
        return totalPrice;
    }

    public void setIsPayment(Integer isPayment) 
    {
        this.isPayment = isPayment;
    }

    public Integer getIsPayment() 
    {
        return isPayment;
    }

    public void setCreatedBy(Long createdBy) 
    {
        this.createdBy = createdBy;
    }

    public Long getCreatedBy() 
    {
        return createdBy;
    }

    public void setCreationDate(Date creationDate) 
    {
        this.creationDate = creationDate;
    }

    public Date getCreationDate() 
    {
        return creationDate;
    }

    public void setModifyBy(Long modifyBy) 
    {
        this.modifyBy = modifyBy;
    }

    public Long getModifyBy() 
    {
        return modifyBy;
    }

    public void setModifyDate(Date modifyDate) 
    {
        this.modifyDate = modifyDate;
    }

    public Date getModifyDate() 
    {
        return modifyDate;
    }

    public void setProviderId(Long providerId) 
    {
        this.providerId = providerId;
    }

    public Long getProviderId() 
    {
        return providerId;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("billCode", getBillCode())
            .append("productName", getProductName())
            .append("productDesc", getProductDesc())
            .append("productUnit", getProductUnit())
            .append("productCount", getProductCount())
            .append("totalPrice", getTotalPrice())
            .append("isPayment", getIsPayment())
            .append("createdBy", getCreatedBy())
            .append("creationDate", getCreationDate())
            .append("modifyBy", getModifyBy())
            .append("modifyDate", getModifyDate())
            .append("providerId", getProviderId())
            .toString();
    }
}
