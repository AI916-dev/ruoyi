package com.ruoyi.provider.service;

import com.ruoyi.provider.domain.SmbmsProvider;

import java.util.List;


public interface ProService {
    /**
     * 查询供应商列表
     * @return 供应商对象集合
     */
    public List<SmbmsProvider> selectSmbmsProviderList(SmbmsProvider smbmsProvider);

    public int add(SmbmsProvider smbmsProvider);
    public void checkSmbmsProviderDataScope(Long... proIds);
    public SmbmsProvider selectSmbmsProviderById(Long id);
    public int updatePro(SmbmsProvider smbmsProvider);
    public int deleteSmbmsProviderByIds(Long[] ids);
}
