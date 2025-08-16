package com.ruoyi.generator.config;

import java.util.HashMap;
import java.util.Map;

/**
 * 配置数据模型
 * 
 * @author ruoyi
 */
public class ConfigurationData {
    
    private Map<String, Object> serverConfig = new HashMap<>();
    private Map<String, Object> springConfig = new HashMap<>();
    private Map<String, Object> loggingConfig = new HashMap<>();
    private Map<String, Object> managementConfig = new HashMap<>();
    private Map<String, Object> customConfigs = new HashMap<>();
    
    public void putServerConfig(String key, Object value) {
        serverConfig.put(key, value);
    }
    
    public void putSpringConfig(String key, Object value) {
        springConfig.put(key, value);
    }
    
    public void putLoggingConfig(String key, Object value) {
        loggingConfig.put(key, value);
    }
    
    public void putManagementConfig(String key, Object value) {
        managementConfig.put(key, value);
    }
    
    public void putCustomConfig(String key, Object value) {
        customConfigs.put(key, value);
    }
    
    public Map<String, Object> getServerConfig() {
        return serverConfig;
    }
    
    public Map<String, Object> getSpringConfig() {
        return springConfig;
    }
    
    public Map<String, Object> getLoggingConfig() {
        return loggingConfig;
    }
    
    public Map<String, Object> getManagementConfig() {
        return managementConfig;
    }
    
    public Map<String, Object> getCustomConfigs() {
        return customConfigs;
    }
    
    /**
     * 合并另一个配置数据
     */
    public void merge(ConfigurationData other) {
        this.serverConfig.putAll(other.serverConfig);
        this.springConfig.putAll(other.springConfig);
        this.loggingConfig.putAll(other.loggingConfig);
        this.managementConfig.putAll(other.managementConfig);
        this.customConfigs.putAll(other.customConfigs);
    }
}