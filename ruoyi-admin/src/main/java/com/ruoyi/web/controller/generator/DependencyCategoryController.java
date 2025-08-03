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
import com.ruoyi.generator.domain.DependencyCategory;
import com.ruoyi.generator.service.IDependencyCategoryService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 依赖分类Controller
 * 
 * @author ruoyi
 * @date 2024-01-01
 */
@RestController
@RequestMapping("/generator/category")
public class DependencyCategoryController extends BaseController
{
    @Autowired
    private IDependencyCategoryService dependencyCategoryService;

    /**
     * 查询依赖分类列表
     */
    @PreAuthorize("@ss.hasPermi('generator:category:list')")
    @GetMapping("/list")
    public TableDataInfo list(DependencyCategory dependencyCategory)
    {
        startPage();
        List<DependencyCategory> list = dependencyCategoryService.selectDependencyCategoryList(dependencyCategory);
        return getDataTable(list);
    }

    /**
     * 导出依赖分类列表
     */
    @PreAuthorize("@ss.hasPermi('generator:category:export')")
    @Log(title = "依赖分类", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, DependencyCategory dependencyCategory)
    {
        List<DependencyCategory> list = dependencyCategoryService.selectDependencyCategoryList(dependencyCategory);
        ExcelUtil<DependencyCategory> util = new ExcelUtil<DependencyCategory>(DependencyCategory.class);
        util.exportExcel(response, list, "依赖分类数据");
    }

    /**
     * 获取依赖分类详细信息
     */
    @PreAuthorize("@ss.hasPermi('generator:category:query')")
    @GetMapping(value = "/{categoryId}")
    public AjaxResult getInfo(@PathVariable("categoryId") Long categoryId)
    {
        return success(dependencyCategoryService.selectDependencyCategoryByCategoryId(categoryId));
    }

    /**
     * 新增依赖分类
     */
    @PreAuthorize("@ss.hasPermi('generator:category:add')")
    @Log(title = "依赖分类", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody DependencyCategory dependencyCategory)
    {
        return toAjax(dependencyCategoryService.insertDependencyCategory(dependencyCategory));
    }

    /**
     * 修改依赖分类
     */
    @PreAuthorize("@ss.hasPermi('generator:category:edit')")
    @Log(title = "依赖分类", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody DependencyCategory dependencyCategory)
    {
        return toAjax(dependencyCategoryService.updateDependencyCategory(dependencyCategory));
    }

    /**
     * 删除依赖分类
     */
    @PreAuthorize("@ss.hasPermi('generator:category:remove')")
    @Log(title = "依赖分类", businessType = BusinessType.DELETE)
	@DeleteMapping("/{categoryIds}")
    public AjaxResult remove(@PathVariable Long[] categoryIds)
    {
        return toAjax(dependencyCategoryService.deleteDependencyCategoryByCategoryIds(categoryIds));
    }
}