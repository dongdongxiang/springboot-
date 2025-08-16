package com.ruoyi.generator.service;

import com.ruoyi.generator.domain.RecommendedVersion;
import com.ruoyi.generator.domain.SpringBootVersion;
import com.ruoyi.generator.domain.VersionCompatibility;
import java.util.List;

/**
 * 版本兼容性Service接口
 * 
 * @author ruoyi
 * @date 2024-08-16
 */
public interface IVersionCompatibilityService
{
    /**
     * 检查Java版本和Spring Boot版本的兼容性
     * 
     * @param javaVersion Java版本
     * @param springBootVersion Spring Boot版本
     * @return 兼容性结果
     */
    VersionCompatibility checkCompatibility(String javaVersion, String springBootVersion);
    
    /**
     * 根据Java版本获取支持的Spring Boot版本列表
     * 
     * @param javaVersion Java版本
     * @return Spring Boot版本列表
     */
    List<SpringBootVersion> getSupportedSpringBootVersions(String javaVersion);
    
    /**
     * 获取推荐的版本组合
     * 
     * @return 推荐版本列表
     */
    List<RecommendedVersion> getRecommendedVersions();
}