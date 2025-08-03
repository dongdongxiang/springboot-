package com.ruoyi.generator.mapper;

import java.util.List;
import com.ruoyi.generator.domain.Dependency;
import org.apache.ibatis.annotations.Param;

/**
 * 依赖库Mapper接口
 *
 * @author ruoyi
 * @date 2024-08-03
 */
public interface DependencyMapper 
{
    /**
     * 查询依赖库
     *
     * @param id 依赖库主键
     * @return 依赖库
     */
    public Dependency selectDependencyById(Long id);

    /**
     * 查询依赖库列表
     *
     * @param dependency 依赖库
     * @return 依赖库集合
     */
    public List<Dependency> selectDependencyList(Dependency dependency);

    /**
     * 查询指定分类下的所有启用依赖库
     *
     * @param categoryId 分类ID
     * @return 依赖库集合
     */
    public List<Dependency> selectDependenciesByCategory(@Param("categoryId") Long categoryId);

    /**
     * 查询所有启用的依赖库（含分类信息）
     *
     * @return 依赖库集合
     */
    public List<Dependency> selectActiveDependenciesWithCategory();

    /**
     * 根据依赖ID列表查询依赖库
     *
     * @param ids 依赖ID列表
     * @return 依赖库集合
     */
    public List<Dependency> selectDependenciesByIds(@Param("ids") List<Long> ids);

    /**
     * 新增依赖库
     *
     * @param dependency 依赖库
     * @return 结果
     */
    public int insertDependency(Dependency dependency);

    /**
     * 修改依赖库
     *
     * @param dependency 依赖库
     * @return 结果
     */
    public int updateDependency(Dependency dependency);

    /**
     * 删除依赖库
     *
     * @param id 依赖库主键
     * @return 结果
     */
    public int deleteDependencyById(Long id);

    /**
     * 批量删除依赖库
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteDependencyByIds(Long[] ids);
}