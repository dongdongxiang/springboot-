package com.ruoyi.generator.mapper;

import java.util.List;
import com.ruoyi.generator.domain.SpringBootVersion;

/**
 * Spring Boot版本Mapper接口
 *
 * @author ruoyi
 * @date 2024-08-03
 */
public interface SpringBootVersionMapper 
{
    /**
     * 查询Spring Boot版本
     *
     * @param id Spring Boot版本主键
     * @return Spring Boot版本
     */
    public SpringBootVersion selectSpringBootVersionById(Long id);

    /**
     * 查询Spring Boot版本列表
     *
     * @param springBootVersion Spring Boot版本
     * @return Spring Boot版本集合
     */
    public List<SpringBootVersion> selectSpringBootVersionList(SpringBootVersion springBootVersion);

    /**
     * 查询所有启用的Spring Boot版本
     *
     * @return Spring Boot版本集合
     */
    public List<SpringBootVersion> selectActiveSpringBootVersions();

    /**
     * 新增Spring Boot版本
     *
     * @param springBootVersion Spring Boot版本
     * @return 结果
     */
    public int insertSpringBootVersion(SpringBootVersion springBootVersion);

    /**
     * 修改Spring Boot版本
     *
     * @param springBootVersion Spring Boot版本
     * @return 结果
     */
    public int updateSpringBootVersion(SpringBootVersion springBootVersion);

    /**
     * 删除Spring Boot版本
     *
     * @param id Spring Boot版本主键
     * @return 结果
     */
    public int deleteSpringBootVersionById(Long id);

    /**
     * 批量删除Spring Boot版本
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteSpringBootVersionByIds(Long[] ids);
}