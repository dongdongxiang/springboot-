package com.ruoyi.generator.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.generator.mapper.SpringBootVersionMapper;
import com.ruoyi.generator.domain.SpringBootVersion;
import com.ruoyi.generator.service.ISpringBootVersionService;

/**
 * Spring Boot版本Service业务层处理
 *
 * @author ruoyi
 * @date 2024-08-03
 */
@Service
public class SpringBootVersionServiceImpl implements ISpringBootVersionService 
{
    @Autowired
    private SpringBootVersionMapper springBootVersionMapper;

    /**
     * 查询Spring Boot版本
     *
     * @param id Spring Boot版本主键
     * @return Spring Boot版本
     */
    @Override
    public SpringBootVersion selectSpringBootVersionById(Long id)
    {
        return springBootVersionMapper.selectSpringBootVersionById(id);
    }

    /**
     * 查询Spring Boot版本列表
     *
     * @param springBootVersion Spring Boot版本
     * @return Spring Boot版本
     */
    @Override
    public List<SpringBootVersion> selectSpringBootVersionList(SpringBootVersion springBootVersion)
    {
        return springBootVersionMapper.selectSpringBootVersionList(springBootVersion);
    }

    /**
     * 查询所有启用的Spring Boot版本
     *
     * @return Spring Boot版本集合
     */
    @Override
    public List<SpringBootVersion> selectActiveSpringBootVersions()
    {
        return springBootVersionMapper.selectActiveSpringBootVersions();
    }

    /**
     * 新增Spring Boot版本
     *
     * @param springBootVersion Spring Boot版本
     * @return 结果
     */
    @Override
    public int insertSpringBootVersion(SpringBootVersion springBootVersion)
    {
        return springBootVersionMapper.insertSpringBootVersion(springBootVersion);
    }

    /**
     * 修改Spring Boot版本
     *
     * @param springBootVersion Spring Boot版本
     * @return 结果
     */
    @Override
    public int updateSpringBootVersion(SpringBootVersion springBootVersion)
    {
        return springBootVersionMapper.updateSpringBootVersion(springBootVersion);
    }

    /**
     * 批量删除Spring Boot版本
     *
     * @param ids 需要删除的Spring Boot版本主键
     * @return 结果
     */
    @Override
    public int deleteSpringBootVersionByIds(Long[] ids)
    {
        return springBootVersionMapper.deleteSpringBootVersionByIds(ids);
    }

    /**
     * 删除Spring Boot版本信息
     *
     * @param id Spring Boot版本主键
     * @return 结果
     */
    @Override
    public int deleteSpringBootVersionById(Long id)
    {
        return springBootVersionMapper.deleteSpringBootVersionById(id);
    }
}