package com.ruoyi.provider.mapper;

import com.ruoyi.provider.domain.SmbmsProvider;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
@Mapper
public interface ProMapper{
    /**
     * 查询供应商列表
     * @return 供应商对象集合
     */
    public List<SmbmsProvider> selectSmbmsProviderList(SmbmsProvider smbmsProvider);
    public int add(SmbmsProvider smbmsProvider);
    public SmbmsProvider selectSmbmsProviderById(Long id);
    public int updatePro(SmbmsProvider smbmsProvider);
    public int deleteSmbmsProviderByIds(Long[] ids);
}
