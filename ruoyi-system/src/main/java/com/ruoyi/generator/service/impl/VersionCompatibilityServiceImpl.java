package com.ruoyi.generator.service.impl;

import com.ruoyi.generator.domain.RecommendedVersion;
import com.ruoyi.generator.domain.SpringBootVersion;
import com.ruoyi.generator.domain.VersionCompatibility;
import com.ruoyi.generator.service.ISpringBootVersionService;
import com.ruoyi.generator.service.IVersionCompatibilityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 版本兼容性Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-08-16
 */
@Service
public class VersionCompatibilityServiceImpl implements IVersionCompatibilityService
{
    @Autowired
    private ISpringBootVersionService springBootVersionService;
    
    /**
     * 检查Java版本和Spring Boot版本的兼容性
     */
    @Override
    public VersionCompatibility checkCompatibility(String javaVersion, String springBootVersion)
    {
        try
        {
            // 获取所有Spring Boot版本
            List<SpringBootVersion> allVersions = springBootVersionService.selectSpringBootVersionList(new SpringBootVersion());
            
            // 查找指定的Spring Boot版本
            SpringBootVersion targetVersion = allVersions.stream()
                    .filter(v -> springBootVersion.equals(v.getVersion()))
                    .findFirst()
                    .orElse(null);
            
            if (targetVersion == null)
            {
                return new VersionCompatibility(false, "不支持的Spring Boot版本", "请选择支持的版本");
            }
            
            // 检查Java版本兼容性
            int javaVersionInt = parseJavaVersion(javaVersion);
            
            // 解析支持的Java版本
            String[] supportedVersions = targetVersion.getJavaVersions().split(",");
            boolean isCompatible = false;
            int minSupported = Integer.MAX_VALUE;
            int maxSupported = Integer.MIN_VALUE;
            
            for (String supportedVersion : supportedVersions)
            {
                try
                {
                    int supportedVersionInt = parseJavaVersion(supportedVersion.trim());
                    minSupported = Math.min(minSupported, supportedVersionInt);
                    maxSupported = Math.max(maxSupported, supportedVersionInt);
                    
                    if (javaVersionInt == supportedVersionInt)
                    {
                        isCompatible = true;
                        break;
                    }
                }
                catch (Exception e)
                {
                    // 忽略解析错误的版本
                }
            }
            
            if (!isCompatible)
            {
                if (javaVersionInt < minSupported)
                {
                    return new VersionCompatibility(false, 
                        String.format("Java %s版本过低，Spring Boot %s最低需要Java %s", 
                            javaVersion, springBootVersion, minSupported),
                        String.format("建议升级到Java %s或更高版本", minSupported));
                }
                else if (javaVersionInt > maxSupported)
                {
                    return new VersionCompatibility(false,
                        String.format("Java %s版本过高，Spring Boot %s最高支持Java %s", 
                            javaVersion, springBootVersion, maxSupported),
                        String.format("建议使用Java %s或降级Spring Boot版本", maxSupported));
                }
                else
                {
                    return new VersionCompatibility(false,
                        String.format("Java %s不在Spring Boot %s的支持列表中", javaVersion, springBootVersion),
                        String.format("支持的Java版本: %s", targetVersion.getJavaVersions()));
                }
            }
            
            // 兼容
            String recommendation = getCompatibilityRecommendation(javaVersionInt, minSupported, maxSupported, targetVersion);
            return new VersionCompatibility(true, "兼容", recommendation);
        }
        catch (Exception e)
        {
            return new VersionCompatibility(false, "版本格式错误", "请检查版本号格式");
        }
    }
    
    /**
     * 根据Java版本获取支持的Spring Boot版本列表
     */
    @Override
    public List<SpringBootVersion> getSupportedSpringBootVersions(String javaVersion)
    {
        try
        {
            int javaVersionInt = parseJavaVersion(javaVersion);
            
            // 获取所有激活的Spring Boot版本
            SpringBootVersion query = new SpringBootVersion();
            query.setIsActive("1");
            List<SpringBootVersion> allVersions = springBootVersionService.selectSpringBootVersionList(query);
            
            // 过滤出支持指定Java版本的Spring Boot版本
            return allVersions.stream()
                    .filter(v -> {
                        try
                        {
                            if (v.getJavaVersions() == null || v.getJavaVersions().trim().isEmpty())
                            {
                                return false;
                            }
                            
                            String[] supportedVersions = v.getJavaVersions().split(",");
                            for (String supportedVersion : supportedVersions)
                            {
                                int supportedVersionInt = parseJavaVersion(supportedVersion.trim());
                                if (javaVersionInt == supportedVersionInt)
                                {
                                    return true;
                                }
                            }
                            return false;
                        }
                        catch (Exception e)
                        {
                            return false;
                        }
                    })
                    .collect(Collectors.toList());
        }
        catch (Exception e)
        {
            return new ArrayList<>();
        }
    }
    
    /**
     * 获取推荐的版本组合
     */
    @Override
    public List<RecommendedVersion> getRecommendedVersions()
    {
        List<RecommendedVersion> recommendations = new ArrayList<>();
        
        // 推荐组合1：Java 17 + Spring Boot 3.x (最新稳定)
        recommendations.add(new RecommendedVersion("17", "3.1.5", "推荐组合 - 最新稳定版本", true));
        
        // 推荐组合2：Java 11 + Spring Boot 2.7.x (长期支持)
        recommendations.add(new RecommendedVersion("11", "2.7.18", "长期支持组合 - 适合生产环境", false));
        
        // 推荐组合3：Java 8 + Spring Boot 2.7.x (兼容性最好)
        recommendations.add(new RecommendedVersion("8", "2.7.18", "兼容性组合 - 最大兼容性", false));
        
        // 推荐组合4：Java 21 + Spring Boot 3.x (前沿技术)
        recommendations.add(new RecommendedVersion("21", "3.1.5", "前沿技术组合 - 最新特性", false));
        
        return recommendations;
    }
    
    /**
     * 解析Java版本号为整数
     */
    private int parseJavaVersion(String version)
    {
        if (version == null || version.trim().isEmpty())
        {
            throw new IllegalArgumentException("Java版本不能为空");
        }
        
        // 处理 "1.8" 格式
        if (version.startsWith("1."))
        {
            return Integer.parseInt(version.substring(2));
        }
        
        // 处理 "8", "11", "17" 等格式
        return Integer.parseInt(version.trim());
    }
    
    /**
     * 获取兼容性推荐信息
     */
    private String getCompatibilityRecommendation(int javaVersion, int minJava, int maxJava, SpringBootVersion springBootVersion)
    {
        if (javaVersion == minJava && javaVersion == maxJava)
        {
            return "完美匹配";
        }
        else if (javaVersion == minJava)
        {
            return "推荐组合 - 最低版本";
        }
        else if (javaVersion == maxJava)
        {
            return "推荐组合 - 最高版本";
        }
        else if (springBootVersion.getVersion().contains("2.7") || springBootVersion.getVersion().contains("3.0"))
        {
            return "推荐组合 - LTS版本";
        }
        else
        {
            return "兼容组合";
        }
    }
}