package com.ruoyi.web.controller.generator;

import java.util.List;
import javax.servlet.http.HttpServletResponse;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.generator.domain.SpringBootVersion;
import com.ruoyi.generator.service.ISpringBootVersionService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * Spring Boot版本Controller
 *
 * @author ruoyi
 * @date 2024-08-03
 */
@RestController
@RequestMapping("/generator/springBootVersion")
public class SpringBootVersionController extends BaseController
{
    @Autowired
    private ISpringBootVersionService springBootVersionService;

    /**
     * 查询Spring Boot版本列表
     */
    @PreAuthorize("@ss.hasPermi('generator:springBootVersion:list')")
    @GetMapping("/list")
    public TableDataInfo list(SpringBootVersion springBootVersion)
    {
        startPage();
        List<SpringBootVersion> list = springBootVersionService.selectSpringBootVersionList(springBootVersion);
        return getDataTable(list);
    }

    /**
     * 查询所有启用的Spring Boot版本（用于前端生成器页面）
     */
    @GetMapping("/active")
    public AjaxResult getActiveVersions()
    {
        List<SpringBootVersion> list = springBootVersionService.selectActiveSpringBootVersions();
        return AjaxResult.success(list);
    }

    /**
     * 导出Spring Boot版本列表
     */
    @PreAuthorize("@ss.hasPermi('generator:springBootVersion:export')")
    @Log(title = "Spring Boot版本", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, SpringBootVersion springBootVersion)
    {
        List<SpringBootVersion> list = springBootVersionService.selectSpringBootVersionList(springBootVersion);
        ExcelUtil<SpringBootVersion> util = new ExcelUtil<SpringBootVersion>(SpringBootVersion.class);
        util.exportExcel(response, list, "Spring Boot版本数据");
    }

    /**
     * 获取Spring Boot版本详细信息
     */
    @PreAuthorize("@ss.hasPermi('generator:springBootVersion:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return AjaxResult.success(springBootVersionService.selectSpringBootVersionById(id));
    }

    /**
     * 新增Spring Boot版本
     */
    @PreAuthorize("@ss.hasPermi('generator:springBootVersion:add')")
    @Log(title = "Spring Boot版本", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody SpringBootVersion springBootVersion)
    {
        return toAjax(springBootVersionService.insertSpringBootVersion(springBootVersion));
    }

    /**
     * 修改Spring Boot版本
     */
    @PreAuthorize("@ss.hasPermi('generator:springBootVersion:edit')")
    @Log(title = "Spring Boot版本", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody SpringBootVersion springBootVersion)
    {
        return toAjax(springBootVersionService.updateSpringBootVersion(springBootVersion));
    }

    /**
     * 删除Spring Boot版本
     */
    @PreAuthorize("@ss.hasPermi('generator:springBootVersion:remove')")
    @Log(title = "Spring Boot版本", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(springBootVersionService.deleteSpringBootVersionByIds(ids));
    }
}