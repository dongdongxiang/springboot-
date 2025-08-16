package com.ruoyi.generator.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.generator.mapper.DependencyCategoryMapper;
import com.ruoyi.generator.domain.DependencyCategory;
import com.ruoyi.generator.service.IDependencyCategoryService;

/**
 * 依赖分类Service业务层处理
 *
 * @author ruoyi
 * @date 2024-01-01
 */
@Service
public class DependencyCategoryServiceImpl implements IDependencyCategoryService
{
    @Autowired
    private DependencyCategoryMapper dependencyCategoryMapper;

    /**
     * 查询依赖分类
     *
     * @param categoryId 依赖分类主键
     * @return 依赖分类
     */
    @Override
    public DependencyCategory selectDependencyCategoryByCategoryId(Long categoryId)
    {
        return dependencyCategoryMapper.selectDependencyCategoryById(categoryId);
    }

    /**
     * 查询依赖分类列表
     *
     * @param dependencyCategory 依赖分类
     * @return 依赖分类
     */
    @Override
    public List<DependencyCategory> selectDependencyCategoryList(DependencyCategory dependencyCategory)
    {
        return dependencyCategoryMapper.selectDependencyCategoryList(dependencyCategory);
    }

    /**
     * 新增依赖分类
     *
     * @param dependencyCategory 依赖分类
     * @return 结果
     */
    @Override
    public int insertDependencyCategory(DependencyCategory dependencyCategory)
    {
        dependencyCategory.setCreateTime(DateUtils.getNowDate());
        
        // 如果displayName为空，使用categoryName作为默认值
        if (dependencyCategory.getDisplayName() == null || dependencyCategory.getDisplayName().trim().isEmpty()) {
            dependencyCategory.setDisplayName(dependencyCategory.getCategoryName());
        }
        
        return dependencyCategoryMapper.insertDependencyCategory(dependencyCategory);
    }

    /**
     * 修改依赖分类
     *
     * @param dependencyCategory 依赖分类
     * @return 结果
     */
    @Override
    public int updateDependencyCategory(DependencyCategory dependencyCategory)
    {
        dependencyCategory.setUpdateTime(DateUtils.getNowDate());
        return dependencyCategoryMapper.updateDependencyCategory(dependencyCategory);
    }

    /**
     * 批量删除依赖分类
     *
     * @param categoryIds 需要删除的依赖分类主键
     * @return 结果
     */
    @Override
    public int deleteDependencyCategoryByCategoryIds(Long[] categoryIds)
    {
        return dependencyCategoryMapper.deleteDependencyCategoryByCategoryIds(categoryIds);
    }

    /**
     * 删除依赖分类信息
     *
     * @param categoryId 依赖分类主键
     * @return 结果
     */
    @Override
    public int deleteDependencyCategoryByCategoryId(Long categoryId)
    {
        return dependencyCategoryMapper.deleteDependencyCategoryByCategoryId(categoryId);
    }
}
