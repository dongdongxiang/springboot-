package com.ruoyi.generator.service;

import java.util.List;
import com.ruoyi.generator.domain.DependencyCategory;

/**
 * 依赖分类Service接口
 * 
 * @author ruoyi
 * @date 2024-01-01
 */
public interface IDependencyCategoryService 
{
    /**
     * 查询依赖分类
     * 
     * @param categoryId 依赖分类主键
     * @return 依赖分类
     */
    public DependencyCategory selectDependencyCategoryByCategoryId(Long categoryId);

    /**
     * 查询依赖分类列表
     * 
     * @param dependencyCategory 依赖分类
     * @return 依赖分类集合
     */
    public List<DependencyCategory> selectDependencyCategoryList(DependencyCategory dependencyCategory);

    /**
     * 新增依赖分类
     * 
     * @param dependencyCategory 依赖分类
     * @return 结果
     */
    public int insertDependencyCategory(DependencyCategory dependencyCategory);

    /**
     * 修改依赖分类
     * 
     * @param dependencyCategory 依赖分类
     * @return 结果
     */
    public int updateDependencyCategory(DependencyCategory dependencyCategory);

    /**
     * 批量删除依赖分类
     * 
     * @param categoryIds 需要删除的依赖分类主键集合
     * @return 结果
     */
    public int deleteDependencyCategoryByCategoryIds(Long[] categoryIds);

    /**
     * 删除依赖分类信息
     * 
     * @param categoryId 依赖分类主键
     * @return 结果
     */
    public int deleteDependencyCategoryByCategoryId(Long categoryId);
}