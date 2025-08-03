package com.ruoyi.generator.service;

import com.ruoyi.generator.domain.ProjectGenerationRequest;

/**
 * 项目生成Service接口
 *
 * @author ruoyi
 * @date 2024-08-03
 */
public interface IProjectGenerationService 
{
    /**
     * 检查依赖冲突
     *
     * @param selectedDependencies 选择的依赖ID列表
     * @param springBootVersion Spring Boot版本
     * @return 冲突检查结果
     */
    public String checkDependencyConflicts(String selectedDependencies, String springBootVersion);

    /**
     * 生成项目结构
     *
     * @param request 项目生成请求
     * @return 生成的项目文件路径
     */
    public String generateProject(ProjectGenerationRequest request);

    /**
     * 生成pom.xml文件内容
     *
     * @param request 项目生成请求
     * @return pom.xml内容
     */
    public String generatePomXml(ProjectGenerationRequest request);

    /**
     * 生成application.yml配置文件内容
     *
     * @param request 项目生成请求
     * @return application.yml内容
     */
    public String generateApplicationYml(ProjectGenerationRequest request);

    /**
     * 生成启动类内容
     *
     * @param request 项目生成请求
     * @return 启动类内容
     */
    public String generateMainClass(ProjectGenerationRequest request);
}