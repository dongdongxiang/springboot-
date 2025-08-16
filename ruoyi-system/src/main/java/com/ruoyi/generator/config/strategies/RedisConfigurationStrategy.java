package com.ruoyi.generator.config.strategies;

import com.ruoyi.generator.config.ConfigurationData;
import com.ruoyi.generator.domain.Dependency;
import com.ruoyi.generator.domain.ProjectGenerationRequest;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Redis配置策略
 * 
 * @author ruoyi
 */
public class RedisConfigurationStrategy extends BaseConfigurationStrategy {
    
    @Override
    public boolean supports(Dependency dependency) {
        return "spring-boot-starter-data-redis".equals(dependency.getArtifactId());
    }
    
    @Override
    public int getPriority() {
        return 30;
    }
    
    @Override
    protected void addSpecificConfig(ConfigurationData configData, List<Dependency> dependencies, ProjectGenerationRequest request) {
        Map<String, Object> redisConfig = new HashMap<>();
        
        // 基础配置
        redisConfig.put("host", "localhost");
        redisConfig.put("port", 6379);
        redisConfig.put("database", 0);
        redisConfig.put("password", "");
        redisConfig.put("timeout", "10s");
        
        // 连接池配置
        Map<String, Object> jedisConfig = new HashMap<>();
        Map<String, Object> poolConfig = new HashMap<>();
        poolConfig.put("max-active", 50);
        poolConfig.put("max-idle", 20);
        poolConfig.put("min-idle", 5);
        poolConfig.put("max-wait", "10s");
        jedisConfig.put("pool", poolConfig);
        redisConfig.put("jedis", jedisConfig);
        
        // 序列化配置（通过自定义配置添加注释）
        Map<String, Object> customConfig = new HashMap<>();
        customConfig.put("redis-serialization-comment", 
            "# Redis序列化配置建议在代码中通过@Configuration类配置\n" +
            "# 推荐使用Jackson2JsonRedisSerializer或GenericJackson2JsonRedisSerializer");
        
        configData.putSpringConfig("redis", redisConfig);
        configData.putCustomConfig("redis-config-notes", customConfig);
    }
}