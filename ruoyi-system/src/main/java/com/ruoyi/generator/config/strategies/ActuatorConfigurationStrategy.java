package com.ruoyi.generator.config.strategies;

import com.ruoyi.generator.config.ConfigurationData;
import com.ruoyi.generator.domain.Dependency;
import com.ruoyi.generator.domain.ProjectGenerationRequest;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Actuator监控配置策略
 * 
 * @author ruoyi
 */
public class ActuatorConfigurationStrategy extends BaseConfigurationStrategy {
    
    @Override
    public boolean supports(Dependency dependency) {
        return "spring-boot-starter-actuator".equals(dependency.getArtifactId());
    }
    
    @Override
    public int getPriority() {
        return 50;
    }
    
    @Override
    protected void addSpecificConfig(ConfigurationData configData, List<Dependency> dependencies, ProjectGenerationRequest request) {
        Map<String, Object> managementConfig = new HashMap<>();
        
        // 端点配置
        Map<String, Object> endpointsConfig = new HashMap<>();
        Map<String, Object> webConfig = new HashMap<>();
        
        // 暴露所有端点
        Map<String, Object> exposureConfig = new HashMap<>();
        exposureConfig.put("include", "*");
        exposureConfig.put("exclude", "shutdown");
        webConfig.put("exposure", exposureConfig);
        
        // 基础路径
        webConfig.put("base-path", "/actuator");
        
        endpointsConfig.put("web", webConfig);
        
        // 健康检查详细信息
        Map<String, Object> healthConfig = new HashMap<>();
        healthConfig.put("show-details", "when-authorized");
        healthConfig.put("show-components", "always");
        endpointsConfig.put("health", healthConfig);
        
        // 信息端点
        Map<String, Object> infoConfig = new HashMap<>();
        infoConfig.put("enabled", true);
        endpointsConfig.put("info", infoConfig);
        
        // 度量配置
        Map<String, Object> metricsConfig = new HashMap<>();
        metricsConfig.put("enabled", true);
        endpointsConfig.put("metrics", metricsConfig);
        
        managementConfig.put("endpoints", endpointsConfig);
        
        // 管理端口（可选，如果需要独立管理端口）
        // managementConfig.put("server", Map.of("port", 8081));
        
        configData.putManagementConfig("endpoints", endpointsConfig);
        
        // 添加info配置到spring配置中
        Map<String, Object> springInfoConfig = new HashMap<>();
        Map<String, Object> appInfoConfig = new HashMap<>();
        appInfoConfig.put("name", request.getProjectName());
        appInfoConfig.put("description", request.getDescription());
        appInfoConfig.put("version", "1.0.0");
        springInfoConfig.put("app", appInfoConfig);
        configData.putSpringConfig("info", springInfoConfig);
    }
}