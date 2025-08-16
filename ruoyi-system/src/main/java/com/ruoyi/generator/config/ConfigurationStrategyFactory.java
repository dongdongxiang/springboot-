package com.ruoyi.generator.config;

import com.ruoyi.generator.config.strategies.*;
import com.ruoyi.generator.domain.Dependency;
import org.springframework.stereotype.Component;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 配置策略工厂
 * 
 * @author ruoyi
 */
@Component
public class ConfigurationStrategyFactory {
    
    private final List<ConfigurationStrategy> strategies;
    
    public ConfigurationStrategyFactory() {
        this.strategies = initializeStrategies();
    }
    
    /**
     * 初始化所有配置策略
     */
    private List<ConfigurationStrategy> initializeStrategies() {
        List<ConfigurationStrategy> strategies = new ArrayList<>();
        
        // 添加各种配置策略
        strategies.add(new DatabaseConfigurationStrategy());
        strategies.add(new JpaConfigurationStrategy());
        strategies.add(new RedisConfigurationStrategy());
        strategies.add(new MessageQueueConfigurationStrategy());
        strategies.add(new ActuatorConfigurationStrategy());
        strategies.add(new SecurityConfigurationStrategy());
        
        // 按优先级排序
        strategies.sort(Comparator.comparingInt(ConfigurationStrategy::getPriority));
        
        return strategies;
    }
    
    /**
     * 根据依赖列表获取适用的配置策略
     * 
     * @param dependencies 依赖列表
     * @return 适用的配置策略列表
     */
    public List<ConfigurationStrategy> getApplicableStrategies(List<Dependency> dependencies) {
        List<ConfigurationStrategy> applicableStrategies = new ArrayList<>();
        
        for (ConfigurationStrategy strategy : strategies) {
            boolean applicable = dependencies.stream()
                    .anyMatch(strategy::supports);
            
            if (applicable) {
                applicableStrategies.add(strategy);
            }
        }
        
        return applicableStrategies;
    }
    
    /**
     * 获取所有策略
     * 
     * @return 所有策略列表
     */
    public List<ConfigurationStrategy> getAllStrategies() {
        return new ArrayList<>(strategies);
    }
    
    /**
     * 根据优先级获取策略
     * 
     * @param dependencies 依赖列表
     * @return 按优先级排序的适用策略列表
     */
    public List<ConfigurationStrategy> getStrategiesByPriority(List<Dependency> dependencies) {
        return getApplicableStrategies(dependencies)
                .stream()
                .sorted(Comparator.comparingInt(ConfigurationStrategy::getPriority))
                .collect(Collectors.toList());
    }
}