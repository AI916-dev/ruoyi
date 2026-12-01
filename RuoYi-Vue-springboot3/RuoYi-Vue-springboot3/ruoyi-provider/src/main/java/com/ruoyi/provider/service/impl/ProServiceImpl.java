package com.ruoyi.provider.service.impl;

import com.ruoyi.common.core.domain.entity.SysRole;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.spring.SpringUtils;
import com.ruoyi.provider.domain.SmbmsProvider;
import com.ruoyi.provider.mapper.ProMapper;
import com.ruoyi.provider.service.ProService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProServiceImpl implements ProService {
    @Autowired
    private ProMapper proMapper;
    @Override
    public List<SmbmsProvider> selectSmbmsProviderList(SmbmsProvider smbmsProvider) {
        return proMapper.selectSmbmsProviderList(smbmsProvider);
    }

    @Override
    public int add(SmbmsProvider smbmsProvider) {
        return proMapper.add(smbmsProvider);
    }
    /**
     * 校验供应商是否有数据权限
     *
     * @param proIds 供应商id
     */
    @Override
    public void checkSmbmsProviderDataScope(Long... proIds)
    {
        if (!SecurityUtils.isAdmin())
        {
            for (Long proId : proIds)
            {
                SmbmsProvider smbmsProvider = new SmbmsProvider();
                smbmsProvider.setId(proId);
                List<SmbmsProvider>  smbmsProviders =SpringUtils.getAopProxy(this).selectSmbmsProviderList(smbmsProvider);

                if (StringUtils.isEmpty(smbmsProviders))
                {
                    throw new ServiceException("没有权限访问角色数据！");
                }
            }
        }
    }

    @Override
    public SmbmsProvider selectSmbmsProviderById(Long id) {
        return proMapper.selectSmbmsProviderById(id);
    }

    @Override
    public int updatePro(SmbmsProvider smbmsProvider) {
        return proMapper.updatePro(smbmsProvider);
    }

    @Override
    public int deleteSmbmsProviderByIds(Long[] ids) {
        return proMapper.deleteSmbmsProviderByIds(ids);
    }


}
