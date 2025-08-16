package com.ruoyi.generator.config.strategies;

import com.ruoyi.generator.config.ConfigurationData;
import com.ruoyi.generator.domain.Dependency;
import com.ruoyi.generator.domain.ProjectGenerationRequest;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 数据库配置策略
 * 
 * @author ruoyi
 */
public class DatabaseConfigurationStrategy extends BaseConfigurationStrategy {
    
    @Override
    public boolean supports(Dependency dependency) {
        String artifactId = dependency.getArtifactId();
        return "mysql-connector-java".equals(artifactId) || 
               "mysql-connector-j".equals(artifactId) ||
               "postgresql".equals(artifactId) ||
               "h2".equals(artifactId) ||
               "oracle".equals(artifactId);
    }
    
    @Override
    public int getPriority() {
        return 10; // 高优先级
    }
    
    @Override
    protected void addSpecificConfig(ConfigurationData configData, List<Dependency> dependencies, ProjectGenerationRequest request) {
        Map<String, Object> datasourceConfig = new HashMap<>();
        
        for (Dependency dependency : dependencies) {
            if (supports(dependency)) {
                addDatabaseSpecificConfig(datasourceConfig, dependency, request);
                break; // 只配置第一个找到的数据库
            }
        }
        
        if (!datasourceConfig.isEmpty()) {
            configData.putSpringConfig("datasource", datasourceConfig);
        }
    }
    
    private void addDatabaseSpecificConfig(Map<String, Object> datasourceConfig, Dependency dependency, ProjectGenerationRequest request) {
        String artifactId = dependency.getArtifactId();
        String databaseName = request.getDatabaseName() != null ? request.getDatabaseName() : request.getArtifactId();
        
        switch (artifactId) {
            case "mysql-connector-java":
            case "mysql-connector-j":
                datasourceConfig.put("driver-class-name", "com.mysql.cj.jdbc.Driver");
                datasourceConfig.put("url", "jdbc:mysql://localhost:3306/" + databaseName + 
                    "?useUnicode=true&characterEncoding=utf8&serverTimezone=Asia/Shanghai&useSSL=false");
                datasourceConfig.put("username", "root");
                datasourceConfig.put("password", "123456");
                
                // 添加连接池配置
                Map<String, Object> hikariConfig = new HashMap<>();
                hikariConfig.put("minimum-idle", 5);
                hikariConfig.put("maximum-pool-size", 20);
                hikariConfig.put("connection-timeout", 30000);
                hikariConfig.put("idle-timeout", 600000);
                hikariConfig.put("max-lifetime", 1800000);
                datasourceConfig.put("hikari", hikariConfig);
                break;
                
            case "postgresql":
                datasourceConfig.put("driver-class-name", "org.postgresql.Driver");
                datasourceConfig.put("url", "jdbc:postgresql://localhost:5432/" + databaseName);
                datasourceConfig.put("username", "postgres");
                datasourceConfig.put("password", "123456");
                break;
                
            case "h2":
                datasourceConfig.put("driver-class-name", "org.h2.Driver");
                datasourceConfig.put("url", "jdbc:h2:mem:" + databaseName + ";DB_CLOSE_DELAY=-1;DB_CLOSE_ON_EXIT=FALSE");
                datasourceConfig.put("username", "sa");
                datasourceConfig.put("password", "");
                
                // H2 控制台配置
                Map<String, Object> h2Config = new HashMap<>();
                h2Config.put("enabled", true);
                h2Config.put("path", "/h2-console");
                Map<String, Object> h2ConsoleWrapper = new HashMap<>();
                h2ConsoleWrapper.put("console", h2Config);
                datasourceConfig.put("h2", h2ConsoleWrapper);
                break;
                
            case "oracle":
                datasourceConfig.put("driver-class-name", "oracle.jdbc.OracleDriver");
                datasourceConfig.put("url", "jdbc:oracle:thin:@localhost:1521:" + databaseName);
                datasourceConfig.put("username", "system");
                datasourceConfig.put("password", "oracle");
                break;
        }
    }
}