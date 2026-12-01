package com.ruoyi.order.mapper;

import java.util.List;
import com.ruoyi.order.domain.SmbmsBill;

/**
 * 【请填写功能名称】Mapper接口
 * 
 * @author ruoyi
 * @date 2026-12-01
 */
public interface SmbmsBillMapper 
{
    /**
     * 查询【请填写功能名称】
     * 
     * @param id 【请填写功能名称】主键
     * @return 【请填写功能名称】
     */
    public SmbmsBill selectSmbmsBillById(Long id);

    /**
     * 查询【请填写功能名称】列表
     * 
     * @param smbmsBill 【请填写功能名称】
     * @return 【请填写功能名称】集合
     */
    public List<SmbmsBill> selectSmbmsBillList(SmbmsBill smbmsBill);

    /**
     * 新增【请填写功能名称】
     * 
     * @param smbmsBill 【请填写功能名称】
     * @return 结果
     */
    public int insertSmbmsBill(SmbmsBill smbmsBill);

    /**
     * 修改【请填写功能名称】
     * 
     * @param smbmsBill 【请填写功能名称】
     * @return 结果
     */
    public int updateSmbmsBill(SmbmsBill smbmsBill);

    /**
     * 删除【请填写功能名称】
     * 
     * @param id 【请填写功能名称】主键
     * @return 结果
     */
    public int deleteSmbmsBillById(Long id);

    /**
     * 批量删除【请填写功能名称】
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteSmbmsBillByIds(Long[] ids);
}
