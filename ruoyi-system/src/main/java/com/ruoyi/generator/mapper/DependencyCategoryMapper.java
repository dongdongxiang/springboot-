package com.ruoyi.generator.mapper;

import java.util.List;
import com.ruoyi.generator.domain.DependencyCategory;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Select;

/**
 * 依赖库分类Mapper接口
 *
 * @author ruoyi
 * @date 2024-08-03
 */
public interface DependencyCategoryMapper
{
    /**
     * 查询依赖库分类
     *
     * @param id 依赖库分类主键
     * @return 依赖库分类
     */
    public DependencyCategory selectDependencyCategoryById(Long id);

    /**
     * 查询依赖库分类列表
     *
     * @param dependencyCategory 依赖库分类
     * @return 依赖库分类集合
     */
    public List<DependencyCategory> selectDependencyCategoryList(DependencyCategory dependencyCategory);

    /**
     * 查询所有启用的依赖库分类（按排序）
     *
     * @return 依赖库分类集合
     */
    public List<DependencyCategory> selectActiveDependencyCategoriesOrdered();

    /**
     * 新增依赖库分类
     *
     * @param dependencyCategory 依赖库分类
     * @return 结果
     */
    public int insertDependencyCategory(DependencyCategory dependencyCategory);

    /**
     * 修改依赖库分类
     *
     * @param dependencyCategory 依赖库分类
     * @return 结果
     */
    public int updateDependencyCategory(DependencyCategory dependencyCategory);

    /**
     * 删除依赖库分类
     *
     * @param id 依赖库分类主键
     * @return 结果
     */
    public int deleteDependencyCategoryByCategoryId(Long id);

    /**
     * 批量删除依赖库分类
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteDependencyCategoryByCategoryIds(Long[] ids);
}
