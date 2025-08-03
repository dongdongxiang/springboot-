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
import com.ruoyi.generator.domain.Dependency;
import com.ruoyi.generator.service.IDependencyService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 依赖库Controller
 *
 * @author ruoyi
 * @date 2024-08-03
 */
@RestController
@RequestMapping("/generator/dependency")
public class DependencyController extends BaseController
{
    @Autowired
    private IDependencyService dependencyService;

    /**
     * 查询依赖库列表
     */
    @PreAuthorize("@ss.hasPermi('generator:dependency:list')")
    @GetMapping("/list")
    public TableDataInfo list(Dependency dependency)
    {
        startPage();
        List<Dependency> list = dependencyService.selectDependencyList(dependency);
        return getDataTable(list);
    }

    /**
     * 查询所有启用的依赖库（用于前端生成器页面）
     */
    @GetMapping("/active")
    public AjaxResult getActiveDependencies()
    {
        List<Dependency> list = dependencyService.selectActiveDependenciesWithCategory();
        return AjaxResult.success(list);
    }

    /**
     * 查询指定分类下的依赖库
     */
    @GetMapping("/category/{categoryId}")
    public AjaxResult getDependenciesByCategory(@PathVariable Long categoryId)
    {
        List<Dependency> list = dependencyService.selectDependenciesByCategory(categoryId);
        return AjaxResult.success(list);
    }

    /**
     * 导出依赖库列表
     */
    @PreAuthorize("@ss.hasPermi('generator:dependency:export')")
    @Log(title = "依赖库", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Dependency dependency)
    {
        List<Dependency> list = dependencyService.selectDependencyList(dependency);
        ExcelUtil<Dependency> util = new ExcelUtil<Dependency>(Dependency.class);
        util.exportExcel(response, list, "依赖库数据");
    }

    /**
     * 获取依赖库详细信息
     */
    @PreAuthorize("@ss.hasPermi('generator:dependency:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return AjaxResult.success(dependencyService.selectDependencyById(id));
    }

    /**
     * 新增依赖库
     */
    @PreAuthorize("@ss.hasPermi('generator:dependency:add')")
    @Log(title = "依赖库", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody Dependency dependency)
    {
        return toAjax(dependencyService.insertDependency(dependency));
    }

    /**
     * 修改依赖库
     */
    @PreAuthorize("@ss.hasPermi('generator:dependency:edit')")
    @Log(title = "依赖库", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody Dependency dependency)
    {
        return toAjax(dependencyService.updateDependency(dependency));
    }

    /**
     * 删除依赖库
     */
    @PreAuthorize("@ss.hasPermi('generator:dependency:remove')")
    @Log(title = "依赖库", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(dependencyService.deleteDependencyByIds(ids));
    }
}
