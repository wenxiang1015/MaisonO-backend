package com.ruoyi.web.controller.base;

import com.ruoyi.base.domain.BaseUser;
import com.ruoyi.base.service.IBaseUserService;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 基础用户Controller
 * 
 * @author ruoyi
 * @date 2025-12-12
 */
@RestController
@RequestMapping("base/user")
public class BaseUserController extends BaseController
{
    @Resource
    private IBaseUserService baseUserService;

    @PreAuthorize("@ss.hasPermi('base:user:list')")
    @GetMapping("/list")
    public TableDataInfo list(BaseUser baseUser)
    {
        startPage();
        List<BaseUser> list = baseUserService.selectBaseUserList(baseUser);
        return getDataTable(list);
    }

    @PreAuthorize("@ss.hasPermi('base:user:export')")
    @Log(title = "基础用户", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BaseUser baseUser)
    {
        List<BaseUser> list = baseUserService.selectBaseUserList(baseUser);
        ExcelUtil<BaseUser> util = new ExcelUtil<BaseUser>(BaseUser.class);
        util.exportExcel(response, list, "基础用户数据");
    }

    @PreAuthorize("@ss.hasPermi('base:user:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(baseUserService.selectBaseUserById(id));
    }

    @PreAuthorize("@ss.hasPermi('base:user:add')")
    @Log(title = "基础用户", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BaseUser baseUser)
    {
        return toAjax(baseUserService.insertBaseUser(baseUser));
    }

    @PreAuthorize("@ss.hasPermi('base:user:edit')")
    @Log(title = "基础用户", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BaseUser baseUser)
    {
        return toAjax(baseUserService.updateBaseUser(baseUser));
    }

    @PreAuthorize("@ss.hasPermi('base:user:remove')")
    @Log(title = "基础用户", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(baseUserService.deleteBaseUserByIds(ids));
    }

}
