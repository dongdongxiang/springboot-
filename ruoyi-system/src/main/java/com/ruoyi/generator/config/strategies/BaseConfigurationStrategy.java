package com.ruoyi.generator.config.strategies;

import com.ruoyi.generator.config.ConfigurationData;
import com.ruoyi.generator.config.ConfigurationStrategy;
import com.ruoyi.generator.domain.Dependency;
import com.ruoyi.generator.domain.ProjectGenerationRequest;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 基础配置策略抽象类
 * 
 * @author ruoyi
 */
public abstract class BaseConfigurationStrategy implements ConfigurationStrategy {
    
    @Override
    public Map<String, Object> generateConfigData(List<Dependency> dependencies, ProjectGenerationRequest request) {
        ConfigurationData configData = new ConfigurationData();
        
        // 添加基础server配置
        addBasicServerConfig(configData, request);
        
        // 添加基础spring配置
        addBasicSpringConfig(configData, request);
        
        // 子类添加特定配置
        addSpecificConfig(configData, dependencies, request);
        
        // 转换为Map返回
        Map<String, Object> result = new HashMap<>();
        if (!configData.getServerConfig().isEmpty()) {
            result.put("server", configData.getServerConfig());
        }
        if (!configData.getSpringConfig().isEmpty()) {
            result.put("spring", configData.getSpringConfig());
        }
        if (!configData.getLoggingConfig().isEmpty()) {
            result.put("logging", configData.getLoggingConfig());
        }
        if (!configData.getManagementConfig().isEmpty()) {
            result.put("management", configData.getManagementConfig());
        }
        result.putAll(configData.getCustomConfigs());
        
        return result;
    }
    
    /**
     * 添加基础server配置
     */
    protected void addBasicServerConfig(ConfigurationData configData, ProjectGenerationRequest request) {
        // 由于基础配置在主配置中处理，这里保持空实现
    }
    
    /**
     * 添加基础spring配置
     */
    protected void addBasicSpringConfig(ConfigurationData configData, ProjectGenerationRequest request) {
        // 由于基础配置在主配置中处理，这里保持空实现
    }
    
    /**
     * 子类实现特定配置
     */
    protected abstract void addSpecificConfig(ConfigurationData configData, List<Dependency> dependencies, ProjectGenerationRequest request);
}