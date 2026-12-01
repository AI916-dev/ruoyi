package com.ruoyi.web.controller.provider;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.domain.entity.SysRole;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.provider.domain.SmbmsProvider;
import com.ruoyi.provider.service.ProService;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/provider/pro")
public class SmbmsProviderController  extends BaseController {
    @Autowired
    private ProService proService;

    @PreAuthorize("@ss.hasPermi('provider:pro:list')")
    @GetMapping("/list")
    public TableDataInfo list(SmbmsProvider smbmsProvider){
        startPage();
        List<SmbmsProvider> list = proService.selectSmbmsProviderList(smbmsProvider);
        return getDataTable(list);
    }
    @PreAuthorize("@ss.hasPermi('provider:pro:add')")
    @Log(title = "供应商管理", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    public AjaxResult add(@Validated @RequestBody SmbmsProvider smbmsProvider)
    {
        return toAjax(proService.add(smbmsProvider));

    }
    /**
     * 根据供应商编号获取详细信息
     */
    @PreAuthorize("@ss.hasPermi('provider:pro:query')")
    @GetMapping(value = "/{proId}")
    public AjaxResult getInfo(@PathVariable Long proId)
    {
        proService.checkSmbmsProviderDataScope(proId);
        return success(proService.selectSmbmsProviderById(proId));
    }

    /**
     * 修改保存供应商
     */
    @PreAuthorize("@ss.hasPermi('provider:pro:edit')")
    @Log(title = "供应商管理", businessType = BusinessType.UPDATE)
    @PutMapping("/update")
    public AjaxResult edit(@Validated @RequestBody SmbmsProvider smbmsProvider)
    {
        return toAjax(proService.updatePro(smbmsProvider));
    }
    /**
     * 删除供应商
     */
    @PreAuthorize("@ss.hasPermi('provider:pro:remove')")
    @Log(title = "供应商管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/{proIds}")
    public AjaxResult remove(@PathVariable Long[] proIds)
    {
        return toAjax(proService.deleteSmbmsProviderByIds(proIds));
    }

    @Log(title = "供应商管理", businessType = BusinessType.EXPORT)
    @PreAuthorize("@ss.hasPermi('provider:pro:export')")
    @PostMapping("/export")
    public void export(HttpServletResponse response, SmbmsProvider smbmsProvider)
    {
        List<SmbmsProvider> list = proService.selectSmbmsProviderList(smbmsProvider);
        ExcelUtil<SmbmsProvider> util = new ExcelUtil<SmbmsProvider>(SmbmsProvider.class);
        util.exportExcel(response, list, "供应商数据");
    }

}
