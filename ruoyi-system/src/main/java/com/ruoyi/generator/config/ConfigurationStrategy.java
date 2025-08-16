package com.ruoyi.generator.config;

import com.ruoyi.generator.domain.Dependency;
import com.ruoyi.generator.domain.ProjectGenerationRequest;
import java.util.List;
import java.util.Map;

/**
 * 配置生成策略接口
 * 
 * @author ruoyi
 */
public interface ConfigurationStrategy {
    
    /**
     * 判断是否支持该依赖
     * 
     * @param dependency 依赖
     * @return 是否支持
     */
    boolean supports(Dependency dependency);
    
    /**
     * 生成配置数据
     * 
     * @param dependencies 依赖列表
     * @param request 项目生成请求
     * @return 配置数据Map
     */
    Map<String, Object> generateConfigData(List<Dependency> dependencies, ProjectGenerationRequest request);
    
    /**
     * 获取配置的优先级，数字越小优先级越高
     * 
     * @return 优先级
     */
    default int getPriority() {
        return 100;
    }
}