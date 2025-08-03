package com.ruoyi.generator.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.generator.mapper.DependencyMapper;
import com.ruoyi.generator.domain.Dependency;
import com.ruoyi.generator.service.IDependencyService;

/**
 * 依赖库Service业务层处理
 *
 * @author ruoyi
 * @date 2024-08-03
 */
@Service
public class DependencyServiceImpl implements IDependencyService 
{
    @Autowired
    private DependencyMapper dependencyMapper;

    /**
     * 查询依赖库
     *
     * @param id 依赖库主键
     * @return 依赖库
     */
    @Override
    public Dependency selectDependencyById(Long id)
    {
        return dependencyMapper.selectDependencyById(id);
    }

    /**
     * 查询依赖库列表
     *
     * @param dependency 依赖库
     * @return 依赖库
     */
    @Override
    public List<Dependency> selectDependencyList(Dependency dependency)
    {
        return dependencyMapper.selectDependencyList(dependency);
    }

    /**
     * 查询指定分类下的所有启用依赖库
     *
     * @param categoryId 分类ID
     * @return 依赖库集合
     */
    @Override
    public List<Dependency> selectDependenciesByCategory(Long categoryId)
    {
        return dependencyMapper.selectDependenciesByCategory(categoryId);
    }

    /**
     * 查询所有启用的依赖库（含分类信息）
     *
     * @return 依赖库集合
     */
    @Override
    public List<Dependency> selectActiveDependenciesWithCategory()
    {
        return dependencyMapper.selectActiveDependenciesWithCategory();
    }

    /**
     * 根据依赖ID列表查询依赖库
     *
     * @param ids 依赖ID列表
     * @return 依赖库集合
     */
    @Override
    public List<Dependency> selectDependenciesByIds(List<Long> ids)
    {
        return dependencyMapper.selectDependenciesByIds(ids);
    }

    /**
     * 新增依赖库
     *
     * @param dependency 依赖库
     * @return 结果
     */
    @Override
    public int insertDependency(Dependency dependency)
    {
        return dependencyMapper.insertDependency(dependency);
    }

    /**
     * 修改依赖库
     *
     * @param dependency 依赖库
     * @return 结果
     */
    @Override
    public int updateDependency(Dependency dependency)
    {
        return dependencyMapper.updateDependency(dependency);
    }

    /**
     * 批量删除依赖库
     *
     * @param ids 需要删除的依赖库主键
     * @return 结果
     */
    @Override
    public int deleteDependencyByIds(Long[] ids)
    {
        return dependencyMapper.deleteDependencyByIds(ids);
    }

    /**
     * 删除依赖库信息
     *
     * @param id 依赖库主键
     * @return 结果
     */
    @Override
    public int deleteDependencyById(Long id)
    {
        return dependencyMapper.deleteDependencyById(id);
    }
}