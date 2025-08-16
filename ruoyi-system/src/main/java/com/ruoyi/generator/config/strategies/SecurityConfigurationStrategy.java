package com.ruoyi.generator.config.strategies;

import com.ruoyi.generator.config.ConfigurationData;
import com.ruoyi.generator.domain.Dependency;
import com.ruoyi.generator.domain.ProjectGenerationRequest;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 安全配置策略
 * 
 * @author ruoyi
 */
public class SecurityConfigurationStrategy extends BaseConfigurationStrategy {
    
    @Override
    public boolean supports(Dependency dependency) {
        String artifactId = dependency.getArtifactId();
        return "spring-boot-starter-security".equals(artifactId) ||
               "spring-security-oauth2-resource-server".equals(artifactId) ||
               "spring-security-oauth2-client".equals(artifactId);
    }
    
    @Override
    public int getPriority() {
        return 60;
    }
    
    @Override
    protected void addSpecificConfig(ConfigurationData configData, List<Dependency> dependencies, ProjectGenerationRequest request) {
        Map<String, Object> securityConfig = new HashMap<>();
        
        for (Dependency dependency : dependencies) {
            String artifactId = dependency.getArtifactId();
            
            if ("spring-boot-starter-security".equals(artifactId)) {
                addBasicSecurityConfig(securityConfig);
            } else if ("spring-security-oauth2-resource-server".equals(artifactId)) {
                addOAuth2ResourceServerConfig(securityConfig);
            } else if ("spring-security-oauth2-client".equals(artifactId)) {
                addOAuth2ClientConfig(securityConfig);
            }
        }
        
        if (!securityConfig.isEmpty()) {
            configData.putSpringConfig("security", securityConfig);
        }
        
        // 添加配置说明
        Map<String, Object> securityNotes = new HashMap<>();
        securityNotes.put("security-config-note", 
            "# Spring Security配置说明:\n" +
            "# 1. 默认用户名: user, 密码: 在启动日志中查看\n" +
            "# 2. 建议在SecurityConfig类中自定义安全配置\n" +
            "# 3. 生产环境请配置强密码和HTTPS");
        configData.putCustomConfig("security-notes", securityNotes);
    }
    
    private void addBasicSecurityConfig(Map<String, Object> securityConfig) {
        Map<String, Object> userConfig = new HashMap<>();
        userConfig.put("name", "admin");
        userConfig.put("password", "admin123");
        userConfig.put("roles", Arrays.asList("ADMIN", "USER"));
        securityConfig.put("user", userConfig);
    }
    
    private void addOAuth2ResourceServerConfig(Map<String, Object> securityConfig) {
        Map<String, Object> oauth2Config = new HashMap<>();
        Map<String, Object> resourceServerConfig = new HashMap<>();
        Map<String, Object> jwtConfig = new HashMap<>();
        
        jwtConfig.put("issuer-uri", "http://localhost:8080/auth/realms/demo");
        // 或者使用 jwk-set-uri
        // jwtConfig.put("jwk-set-uri", "http://localhost:8080/auth/realms/demo/protocol/openid_connect/certs");
        
        resourceServerConfig.put("jwt", jwtConfig);
        oauth2Config.put("resourceserver", resourceServerConfig);
        securityConfig.put("oauth2", oauth2Config);
    }
    
    private void addOAuth2ClientConfig(Map<String, Object> securityConfig) {
        Map<String, Object> oauth2Config = new HashMap<>();
        Map<String, Object> clientConfig = new HashMap<>();
        
        // 示例：Google OAuth2配置
        Map<String, Object> registrationConfig = new HashMap<>();
        Map<String, Object> googleConfig = new HashMap<>();
        googleConfig.put("client-id", "your-google-client-id");
        googleConfig.put("client-secret", "your-google-client-secret");
        googleConfig.put("scope", Arrays.asList("openid", "profile", "email"));
        
        registrationConfig.put("google", googleConfig);
        clientConfig.put("registration", registrationConfig);
        
        oauth2Config.put("client", clientConfig);
        securityConfig.put("oauth2", oauth2Config);
    }
}