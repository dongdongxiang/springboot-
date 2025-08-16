package com.ruoyi.generator.service.impl;

import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.generator.config.ApplicationConfigManager;
import com.ruoyi.generator.domain.Dependency;
import com.ruoyi.generator.domain.ProjectGenerationRequest;
import com.ruoyi.generator.service.IDependencyService;
import com.ruoyi.generator.service.IProjectGenerationService;
import freemarker.template.Configuration;
import freemarker.template.Template;
import freemarker.template.TemplateException;

/**
 * 项目生成Service业务层处理
 *
 * @author ruoyi
 * @date 2024-08-03
 */
@Service
public class ProjectGenerationServiceImpl implements IProjectGenerationService 
{
    @Autowired
    private IDependencyService dependencyService;
    
    @Autowired
    private ApplicationConfigManager applicationConfigManager;

    /**
     * 检查依赖冲突
     *
     * @param selectedDependencies 选择的依赖ID列表
     * @param springBootVersion Spring Boot版本
     * @return 冲突检查结果
     */
    @Override
    public String checkDependencyConflicts(String selectedDependencies, String springBootVersion)
    {
        if (StringUtils.isEmpty(selectedDependencies))
        {
            return "success";
        }

        // 解析依赖ID列表
        List<Long> dependencyIds = Arrays.stream(selectedDependencies.split(","))
                .map(Long::valueOf)
                .collect(Collectors.toList());

        // 查询选择的依赖
        List<Dependency> dependencies = dependencyService.selectDependenciesByIds(dependencyIds);
        
        // 检查冲突规则
        StringBuilder conflicts = new StringBuilder();
        
        // 检查Web框架冲突 (Spring MVC vs WebFlux)
        boolean hasSpringMvc = dependencies.stream()
                .anyMatch(dep -> "spring-boot-starter-web".equals(dep.getArtifactId()));
        boolean hasWebFlux = dependencies.stream()
                .anyMatch(dep -> "spring-boot-starter-webflux".equals(dep.getArtifactId()));
        
        if (hasSpringMvc && hasWebFlux)
        {
            conflicts.append("Spring MVC 和 WebFlux 不能同时使用，请选择其中一个;");
        }
        
        // 检查数据库驱动冲突提示
        long databaseDriverCount = dependencies.stream()
                .filter(dep -> dep.getCategoryId() != null && dep.getCategoryId() == 2) // 数据库分类
                .filter(dep -> dep.getArtifactId().contains("connector") || dep.getArtifactId().contains("driver"))
                .count();
        
        if (databaseDriverCount > 1)
        {
            conflicts.append("选择了多个数据库驱动，请确认是否需要多数据源配置;");
        }

        return conflicts.length() > 0 ? conflicts.toString() : "success";
    }

    /**
     * 生成项目结构
     *
     * @param request 项目生成请求
     * @return 生成的项目文件路径
     */
    @Override
    public String generateProject(ProjectGenerationRequest request)
    {
        try {
            // 创建临时目录
            String tempDir = System.getProperty("java.io.tmpdir") + File.separator + 
                           "spring_generator_" + System.currentTimeMillis();
            File projectDir = new File(tempDir);
            projectDir.mkdirs();

            // 创建项目结构
            createProjectStructure(projectDir, request);
            
            // 生成文件内容
            generateProjectFiles(projectDir, request);
            
            return projectDir.getAbsolutePath();
        } catch (Exception e) {
            throw new RuntimeException("项目生成失败: " + e.getMessage(), e);
        }
    }

    /**
     * 创建项目目录结构
     */
    private void createProjectStructure(File projectDir, ProjectGenerationRequest request)
    {
        String packagePath = request.getGroupId().replace(".", File.separator);
        
        // 创建Maven标准目录结构
        new File(projectDir, "src/main/java/" + packagePath).mkdirs();
        new File(projectDir, "src/main/resources").mkdirs();
        new File(projectDir, "src/main/resources/static").mkdirs();
        new File(projectDir, "src/main/resources/templates").mkdirs();
        new File(projectDir, "src/test/java/" + packagePath).mkdirs();
    }

    /**
     * 生成项目文件
     */
    private void generateProjectFiles(File projectDir, ProjectGenerationRequest request) throws IOException
    {
        // 生成pom.xml
        writeFile(projectDir, "pom.xml", generatePomXml(request));
        
        // 生成application.yml
        writeFile(projectDir, "src/main/resources/application.yml", generateApplicationYml(request));
        
        // 生成启动类
        String packagePath = request.getGroupId().replace(".", File.separator);
        String mainClassPath = "src/main/java/" + packagePath + "/" + 
                              StringUtils.capitalize(request.getArtifactId()) + "Application.java";
        writeFile(projectDir, mainClassPath, generateMainClass(request));
        
        // 生成README.md
        writeFile(projectDir, "README.md", generateReadme(request));
    }

    /**
     * 写入文件
     */
    private void writeFile(File projectDir, String filePath, String content) throws IOException
    {
        File file = new File(projectDir, filePath);
        file.getParentFile().mkdirs();
        java.nio.file.Files.write(file.toPath(), content.getBytes("UTF-8"));
    }

    /**
     * 生成pom.xml文件内容
     */
    @Override
    public String generatePomXml(ProjectGenerationRequest request)
    {
        StringBuilder pom = new StringBuilder();
        
        // 解析选择的依赖
        List<Dependency> dependencies = getSelectedDependencies(request.getSelectedDependencies());
        
        pom.append("<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n");
        pom.append("<project xmlns=\"http://maven.apache.org/POM/4.0.0\"\n");
        pom.append("         xmlns:xsi=\"http://www.w3.org/2001/XMLSchema-instance\"\n");
        pom.append("         xsi:schemaLocation=\"http://maven.apache.org/POM/4.0.0 http://maven.apache.org/xsd/maven-4.0.0.xsd\">\n");
        pom.append("    <modelVersion>4.0.0</modelVersion>\n\n");
        
        pom.append("    <parent>\n");
        pom.append("        <groupId>org.springframework.boot</groupId>\n");
        pom.append("        <artifactId>spring-boot-starter-parent</artifactId>\n");
        pom.append("        <version>").append(request.getSpringBootVersion()).append("</version>\n");
        pom.append("        <relativePath/>\n");
        pom.append("    </parent>\n\n");
        
        pom.append("    <groupId>").append(request.getGroupId()).append("</groupId>\n");
        pom.append("    <artifactId>").append(request.getArtifactId()).append("</artifactId>\n");
        pom.append("    <version>1.0.0</version>\n");
        pom.append("    <packaging>jar</packaging>\n\n");
        
        pom.append("    <name>").append(request.getProjectName()).append("</name>\n");
        pom.append("    <description>").append(request.getDescription()).append("</description>\n\n");
        
        pom.append("    <properties>\n");
        pom.append("        <java.version>").append(request.getJavaVersion()).append("</java.version>\n");
        pom.append("        <maven.compiler.source>").append(request.getJavaVersion()).append("</maven.compiler.source>\n");
        pom.append("        <maven.compiler.target>").append(request.getJavaVersion()).append("</maven.compiler.target>\n");
        pom.append("        <project.build.sourceEncoding>UTF-8</project.build.sourceEncoding>\n");
        pom.append("    </properties>\n\n");
        
        pom.append("    <dependencies>\n");
        
        // 添加选择的依赖
        for (Dependency dependency : dependencies)
        {
            pom.append("        <dependency>\n");
            pom.append("            <groupId>").append(dependency.getGroupId()).append("</groupId>\n");
            pom.append("            <artifactId>").append(dependency.getArtifactId()).append("</artifactId>\n");
            pom.append("        </dependency>\n");
        }
        
        pom.append("    </dependencies>\n\n");
        
        pom.append("    <build>\n");
        pom.append("        <plugins>\n");
        pom.append("            <plugin>\n");
        pom.append("                <groupId>org.springframework.boot</groupId>\n");
        pom.append("                <artifactId>spring-boot-maven-plugin</artifactId>\n");
        pom.append("            </plugin>\n");
        pom.append("        </plugins>\n");
        pom.append("    </build>\n\n");
        
        pom.append("</project>\n");
        
        return pom.toString();
    }

    /**
     * 生成application.yml配置文件内容
     */
    @Override
    public String generateApplicationYml(ProjectGenerationRequest request)
    {
        try 
        {
            // 解析选择的依赖
            List<Dependency> dependencies = getSelectedDependencies(request.getSelectedDependencies());
            
            // 使用配置管理器生成配置
            return applicationConfigManager.generateApplicationConfig(dependencies, request);
        } 
        catch (Exception e) 
        {
            // 如果新方法失败，回退到原始实现
            return generateApplicationYmlFallback(request);
        }
    }
    
    /**
     * 回退的配置生成方法（保留原有逻辑作为备用）
     */
    private String generateApplicationYmlFallback(ProjectGenerationRequest request)
    {
        StringBuilder yml = new StringBuilder();
        
        // 解析选择的依赖
        List<Dependency> dependencies = getSelectedDependencies(request.getSelectedDependencies());
        
        yml.append("server:\n");
        yml.append("  port: ").append(request.getServerPort() != null ? request.getServerPort() : 8080).append("\n\n");
        
        yml.append("spring:\n");
        yml.append("  application:\n");
        yml.append("    name: ").append(request.getArtifactId()).append("\n");
        
        // 数据库配置
        boolean hasDatabase = dependencies.stream()
                .anyMatch(dep -> "mysql-connector-java".equals(dep.getArtifactId()) || 
                               "postgresql".equals(dep.getArtifactId()));
        
        if (hasDatabase)
        {
            yml.append("  datasource:\n");
            
            boolean hasMysql = dependencies.stream()
                    .anyMatch(dep -> "mysql-connector-java".equals(dep.getArtifactId()));
            
            if (hasMysql)
            {
                yml.append("    driver-class-name: com.mysql.cj.jdbc.Driver\n");
                yml.append("    url: jdbc:mysql://localhost:3306/").append(request.getDatabaseName() != null ? request.getDatabaseName() : request.getArtifactId()).append("?useUnicode=true&characterEncoding=utf8&serverTimezone=Asia/Shanghai\n");
                yml.append("    username: root\n");
                yml.append("    password: 123456\n");
            }
            
            boolean hasPostgres = dependencies.stream()
                    .anyMatch(dep -> "postgresql".equals(dep.getArtifactId()));
            
            if (hasPostgres)
            {
                yml.append("    driver-class-name: org.postgresql.Driver\n");
                yml.append("    url: jdbc:postgresql://localhost:5432/").append(request.getDatabaseName() != null ? request.getDatabaseName() : request.getArtifactId()).append("\n");
                yml.append("    username: postgres\n");
                yml.append("    password: 123456\n");
            }
        }
        
        // JPA配置
        boolean hasJpa = dependencies.stream()
                .anyMatch(dep -> "spring-boot-starter-data-jpa".equals(dep.getArtifactId()));
        
        if (hasJpa)
        {
            yml.append("  jpa:\n");
            yml.append("    hibernate:\n");
            yml.append("      ddl-auto: update\n");
            yml.append("    show-sql: true\n");
        }
        
        // Redis配置
        boolean hasRedis = dependencies.stream()
                .anyMatch(dep -> "spring-boot-starter-data-redis".equals(dep.getArtifactId()));
        
        if (hasRedis)
        {
            yml.append("  redis:\n");
            yml.append("    host: localhost\n");
            yml.append("    port: 6379\n");
            yml.append("    database: 0\n");
        }
        
        return yml.toString();
    }

    /**
     * 生成启动类内容
     */
    @Override
    public String generateMainClass(ProjectGenerationRequest request)
    {
        StringBuilder mainClass = new StringBuilder();
        
        mainClass.append("package ").append(request.getGroupId()).append(";\n\n");
        mainClass.append("import org.springframework.boot.SpringApplication;\n");
        mainClass.append("import org.springframework.boot.autoconfigure.SpringBootApplication;\n\n");
        
        mainClass.append("/**\n");
        mainClass.append(" * ").append(request.getProjectName()).append("启动类\n");
        mainClass.append(" *\n");
        mainClass.append(" * @author Generator\n");
        mainClass.append(" */\n");
        mainClass.append("@SpringBootApplication\n");
        mainClass.append("public class ").append(StringUtils.capitalize(request.getArtifactId())).append("Application {\n\n");
        mainClass.append("    public static void main(String[] args) {\n");
        mainClass.append("        SpringApplication.run(").append(StringUtils.capitalize(request.getArtifactId())).append("Application.class, args);\n");
        mainClass.append("        System.out.println(\"").append(request.getProjectName()).append(" 启动成功!\");\n");
        mainClass.append("    }\n\n");
        mainClass.append("}\n");
        
        return mainClass.toString();
    }

    /**
     * 生成README.md
     */
    private String generateReadme(ProjectGenerationRequest request)
    {
        StringBuilder readme = new StringBuilder();
        
        readme.append("# ").append(request.getProjectName()).append("\n\n");
        readme.append("## 项目描述\n");
        readme.append(request.getDescription()).append("\n\n");
        readme.append("## 技术栈\n");
        readme.append("- Java ").append(request.getJavaVersion()).append("\n");
        readme.append("- Spring Boot ").append(request.getSpringBootVersion()).append("\n");
        readme.append("- Maven\n\n");
        readme.append("## 运行方式\n");
        readme.append("```bash\n");
        readme.append("# 编译项目\n");
        readme.append("mvn clean compile\n\n");
        readme.append("# 运行项目\n");
        readme.append("mvn spring-boot:run\n");
        readme.append("```\n\n");
        readme.append("访问地址: http://localhost:").append(request.getServerPort() != null ? request.getServerPort() : 8080).append("\n");
        
        return readme.toString();
    }

    /**
     * 获取选择的依赖列表
     */
    private List<Dependency> getSelectedDependencies(String selectedDependencies)
    {
        if (StringUtils.isEmpty(selectedDependencies))
        {
            return Arrays.asList();
        }
        
        List<Long> dependencyIds = Arrays.stream(selectedDependencies.split(","))
                .map(Long::valueOf)
                .collect(Collectors.toList());
        
        return dependencyService.selectDependenciesByIds(dependencyIds);
    }
}