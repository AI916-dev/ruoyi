package com.ruoyi.provider.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 【请填写功能名称】对象 smbms_provider
 *
 * @author ruoyi
 * @date 2026-11-26
 */
public class SmbmsProvider extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 主键ID */
    private Long id;

    /** 供应商编码 */
    @Excel(name = "供应商编码")
    private String proCode;

    /** 供应商名称 */
    @Excel(name = "供应商名称")
    private String proName;

    /** 供应商详细描述 */
    @Excel(name = "供应商详细描述")
    private String proDesc;

    /** 供应商联系人 */
    @Excel(name = "供应商联系人")
    private String proContact;

    /** 联系电话 */
    @Excel(name = "联系电话")
    private String proPhone;

    /** 地址 */
    @Excel(name = "地址")
    private String proAddress;

    /** 传真 */
    @Excel(name = "传真")
    private String proFax;

    private String status;

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setId(Long id)
    {
        this.id = id;
    }

    public Long getId()
    {
        return id;
    }

    public void setProCode(String proCode)
    {
        this.proCode = proCode;
    }

    public String getProCode()
    {
        return proCode;
    }

    public void setProName(String proName)
    {
        this.proName = proName;
    }

    public String getProName()
    {
        return proName;
    }

    public void setProDesc(String proDesc)
    {
        this.proDesc = proDesc;
    }

    public String getProDesc()
    {
        return proDesc;
    }

    public void setProContact(String proContact)
    {
        this.proContact = proContact;
    }

    public String getProContact()
    {
        return proContact;
    }

    public void setProPhone(String proPhone)
    {
        this.proPhone = proPhone;
    }

    public String getProPhone()
    {
        return proPhone;
    }

    public void setProAddress(String proAddress)
    {
        this.proAddress = proAddress;
    }

    public String getProAddress()
    {
        return proAddress;
    }

    public void setProFax(String proFax)
    {
        this.proFax = proFax;
    }

    public String getProFax()
    {
        return proFax;
    }


    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("proCode", getProCode())
            .append("proName", getProName())
            .append("proDesc", getProDesc())
            .append("proContact", getProContact())
            .append("proPhone", getProPhone())
            .append("proAddress", getProAddress())
            .append("proFax", getProFax())
            .toString();
    }
}
