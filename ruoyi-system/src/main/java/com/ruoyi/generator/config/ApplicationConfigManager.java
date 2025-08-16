package com.ruoyi.generator.config;

import com.ruoyi.generator.domain.Dependency;
import com.ruoyi.generator.domain.ProjectGenerationRequest;
import freemarker.template.Configuration;
import freemarker.template.Template;
import freemarker.template.TemplateException;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.io.StringWriter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 应用配置管理器
 * 使用策略模式和Freemarker模板生成application.yml配置
 * 
 * @author ruoyi
 */
@Component
public class ApplicationConfigManager {
    
    private final ConfigurationStrategyFactory strategyFactory;
    private final Configuration freemarkerConfig;
    
    public ApplicationConfigManager() {
        this.strategyFactory = new ConfigurationStrategyFactory();
        this.freemarkerConfig = initializeFreemarkerConfig();
    }
    
    /**
     * 生成application.yml配置内容
     * 
     * @param dependencies 依赖列表
     * @param request 项目生成请求
     * @return application.yml内容
     * @throws IOException 模板读取异常
     * @throws TemplateException 模板处理异常
     */
    public String generateApplicationConfig(List<Dependency> dependencies, ProjectGenerationRequest request) 
            throws IOException, TemplateException {
        
        // 构建基础配置数据
        Map<String, Object> configData = buildBaseConfigData(request);
        
        // 获取适用的策略并生成配置
        List<ConfigurationStrategy> strategies = strategyFactory.getStrategiesByPriority(dependencies);
        
        for (ConfigurationStrategy strategy : strategies) {
            Map<String, Object> strategyConfig = strategy.generateConfigData(dependencies, request);
            mergeConfigData(configData, strategyConfig);
        }
        
        // 使用Freemarker模板生成最终配置
        return renderTemplate(configData);
    }
    
    /**
     * 构建基础配置数据
     */
    private Map<String, Object> buildBaseConfigData(ProjectGenerationRequest request) {
        Map<String, Object> configData = new HashMap<>();
        
        // 服务器配置
        configData.put("serverPort", request.getServerPort() != null ? request.getServerPort() : 8080);
        
        // 应用名称
        configData.put("applicationName", request.getArtifactId());
        
        return configData;
    }
    
    /**
     * 合并配置数据
     */
    private void mergeConfigData(Map<String, Object> target, Map<String, Object> source) {
        for (Map.Entry<String, Object> entry : source.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            
            if (target.containsKey(key) && target.get(key) instanceof Map && value instanceof Map) {
                // 递归合并Map
                @SuppressWarnings("unchecked")
                Map<String, Object> targetMap = (Map<String, Object>) target.get(key);
                @SuppressWarnings("unchecked")
                Map<String, Object> sourceMap = (Map<String, Object>) value;
                mergeConfigData(targetMap, sourceMap);
            } else {
                target.put(key, value);
            }
        }
    }
    
    /**
     * 使用Freemarker模板渲染配置
     */
    private String renderTemplate(Map<String, Object> configData) throws IOException, TemplateException {
        Template template = freemarkerConfig.getTemplate("application.yml.ftl");
        StringWriter writer = new StringWriter();
        template.process(configData, writer);
        return writer.toString();
    }
    
    /**
     * 初始化Freemarker配置
     */
    private Configuration initializeFreemarkerConfig() {
        Configuration config = new Configuration(Configuration.VERSION_2_3_31);
        
        try {
            // 设置模板加载路径
            config.setClassForTemplateLoading(this.getClass(), "/templates/generator");
            config.setDefaultEncoding("UTF-8");
            config.setNumberFormat("0.######");
            
            // 设置异常处理器
            config.setTemplateExceptionHandler(new freemarker.template.TemplateExceptionHandler() {
                @Override
                public void handleTemplateException(freemarker.template.TemplateException te, 
                                                  freemarker.core.Environment env, 
                                                  java.io.Writer out) throws freemarker.template.TemplateException {
                    throw new RuntimeException("Freemarker template error: " + te.getMessage(), te);
                }
            });
            
        } catch (Exception e) {
            throw new RuntimeException("Failed to initialize Freemarker configuration", e);
        }
        
        return config;
    }
}
