package com.ruoyi.order.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.order.mapper.SmbmsBillMapper;
import com.ruoyi.order.domain.SmbmsBill;
import com.ruoyi.order.service.ISmbmsBillService;

/**
 * 【请填写功能名称】Service业务层处理
 * 
 * @author ruoyi
 * @date 2026-12-01
 */
@Service
public class SmbmsBillServiceImpl implements ISmbmsBillService 
{
    @Autowired
    private SmbmsBillMapper smbmsBillMapper;

    /**
     * 查询【请填写功能名称】
     * 
     * @param id 【请填写功能名称】主键
     * @return 【请填写功能名称】
     */
    @Override
    public SmbmsBill selectSmbmsBillById(Long id)
    {
        return smbmsBillMapper.selectSmbmsBillById(id);
    }

    /**
     * 查询【请填写功能名称】列表
     * 
     * @param smbmsBill 【请填写功能名称】
     * @return 【请填写功能名称】
     */
    @Override
    public List<SmbmsBill> selectSmbmsBillList(SmbmsBill smbmsBill)
    {
        return smbmsBillMapper.selectSmbmsBillList(smbmsBill);
    }

    /**
     * 新增【请填写功能名称】
     * 
     * @param smbmsBill 【请填写功能名称】
     * @return 结果
     */
    @Override
    public int insertSmbmsBill(SmbmsBill smbmsBill)
    {
        return smbmsBillMapper.insertSmbmsBill(smbmsBill);
    }

    /**
     * 修改【请填写功能名称】
     * 
     * @param smbmsBill 【请填写功能名称】
     * @return 结果
     */
    @Override
    public int updateSmbmsBill(SmbmsBill smbmsBill)
    {
        return smbmsBillMapper.updateSmbmsBill(smbmsBill);
    }

    /**
     * 批量删除【请填写功能名称】
     * 
     * @param ids 需要删除的【请填写功能名称】主键
     * @return 结果
     */
    @Override
    public int deleteSmbmsBillByIds(Long[] ids)
    {
        return smbmsBillMapper.deleteSmbmsBillByIds(ids);
    }

    /**
     * 删除【请填写功能名称】信息
     * 
     * @param id 【请填写功能名称】主键
     * @return 结果
     */
    @Override
    public int deleteSmbmsBillById(Long id)
    {
        return smbmsBillMapper.deleteSmbmsBillById(id);
    }
}
