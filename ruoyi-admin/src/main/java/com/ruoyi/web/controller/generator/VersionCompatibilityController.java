package com.ruoyi.web.controller.generator;

import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.generator.domain.RecommendedVersion;
import com.ruoyi.generator.domain.SpringBootVersion;
import com.ruoyi.generator.domain.VersionCompatibility;
import com.ruoyi.generator.service.IVersionCompatibilityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * 版本兼容性Controller
 * 
 * @author ruoyi
 * @date 2024-08-16
 */
@RestController
@RequestMapping("/generator/project")
public class VersionCompatibilityController extends BaseController
{
    @Autowired
    private IVersionCompatibilityService versionCompatibilityService;
    
    /**
     * 版本兼容性查询接口
     * 
     * @param javaVersion Java版本
     * @param springBootVersion Spring Boot版本
     * @return 兼容性结果
     */
    @GetMapping("/compatibility")
    public AjaxResult checkCompatibility(@RequestParam String javaVersion, 
                                       @RequestParam String springBootVersion)
    {
        try
        {
            VersionCompatibility compatibility = versionCompatibilityService.checkCompatibility(javaVersion, springBootVersion);
            return AjaxResult.success(compatibility);
        }
        catch (Exception e)
        {
            logger.error("版本兼容性检查失败", e);
            return AjaxResult.error("版本兼容性检查失败: " + e.getMessage());
        }
    }
    
    /**
     * 根据Java版本获取兼容的Spring Boot版本
     * 
     * @param javaVersion Java版本
     * @return Spring Boot版本列表
     */
    @GetMapping("/supportedSpringBootVersions")
    public AjaxResult getSupportedSpringBootVersions(@RequestParam String javaVersion)
    {
        try
        {
            List<SpringBootVersion> versions = versionCompatibilityService.getSupportedSpringBootVersions(javaVersion);
            return AjaxResult.success(versions);
        }
        catch (Exception e)
        {
            logger.error("获取支持的Spring Boot版本失败", e);
            return AjaxResult.error("获取支持的Spring Boot版本失败: " + e.getMessage());
        }
    }
    
    /**
     * 版本推荐接口
     * 
     * @return 推荐版本组合列表
     */
    @GetMapping("/recommendedVersions")
    public AjaxResult getRecommendedVersions()
    {
        try
        {
            List<RecommendedVersion> recommendations = versionCompatibilityService.getRecommendedVersions();
            return AjaxResult.success("recommended", recommendations);
        }
        catch (Exception e)
        {
            logger.error("获取推荐版本失败", e);
            return AjaxResult.error("获取推荐版本失败: " + e.getMessage());
        }
    }
}