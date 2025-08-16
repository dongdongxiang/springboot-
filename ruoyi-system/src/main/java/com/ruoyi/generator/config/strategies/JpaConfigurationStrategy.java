package com.ruoyi.generator.config.strategies;

import com.ruoyi.generator.config.ConfigurationData;
import com.ruoyi.generator.domain.Dependency;
import com.ruoyi.generator.domain.ProjectGenerationRequest;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * JPA配置策略
 * 
 * @author ruoyi
 */
public class JpaConfigurationStrategy extends BaseConfigurationStrategy {
    
    @Override
    public boolean supports(Dependency dependency) {
        return "spring-boot-starter-data-jpa".equals(dependency.getArtifactId());
    }
    
    @Override
    public int getPriority() {
        return 20;
    }
    
    @Override
    protected void addSpecificConfig(ConfigurationData configData, List<Dependency> dependencies, ProjectGenerationRequest request) {
        Map<String, Object> jpaConfig = new HashMap<>();
        
        // Hibernate配置
        Map<String, Object> hibernateConfig = new HashMap<>();
        hibernateConfig.put("ddl-auto", "update");
        Map<String, Object> namingConfig = new HashMap<>();
        namingConfig.put("physical-strategy", "org.hibernate.boot.model.naming.PhysicalNamingStrategyStandardImpl");
        namingConfig.put("implicit-strategy", "org.hibernate.boot.model.naming.ImplicitNamingStrategyLegacyJpaImpl");
        hibernateConfig.put("naming", namingConfig);
        jpaConfig.put("hibernate", hibernateConfig);
        
        // 显示SQL
        jpaConfig.put("show-sql", true);
        jpaConfig.put("open-in-view", false);
        
        // 数据库平台
        Map<String, Object> databaseConfig = new HashMap<>();
        databaseConfig.put("platform", "org.hibernate.dialect.MySQL8Dialect");
        jpaConfig.put("database-platform", "org.hibernate.dialect.MySQL8Dialect");
        
        // JPA属性
        Map<String, Object> propertiesConfig = new HashMap<>();
        propertiesConfig.put("hibernate.format_sql", true);
        propertiesConfig.put("hibernate.use_sql_comments", true);
        propertiesConfig.put("hibernate.jdbc.batch_size", 20);
        propertiesConfig.put("hibernate.jdbc.fetch_size", 50);
        jpaConfig.put("properties", propertiesConfig);
        
        configData.putSpringConfig("jpa", jpaConfig);
    }
}