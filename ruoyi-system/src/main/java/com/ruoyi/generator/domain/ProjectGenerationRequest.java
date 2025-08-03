package com.ruoyi.generator.domain;

import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 项目生成请求对象
 *
 * @author ruoyi
 * @date 2024-08-03
 */
public class ProjectGenerationRequest extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 项目名称 */
    @Excel(name = "项目名称")
    private String projectName;

    /** 包名（Group ID） */
    @Excel(name = "包名")
    private String groupId;

    /** 构件名（Artifact ID） */
    @Excel(name = "构件名")
    private String artifactId;

    /** 项目描述 */
    @Excel(name = "项目描述")
    private String description;

    /** Java版本 */
    @Excel(name = "Java版本")
    private String javaVersion;

    /** Spring Boot版本 */
    @Excel(name = "Spring Boot版本")
    private String springBootVersion;

    /** 选择的依赖ID列表，逗号分隔 */
    @Excel(name = "选择的依赖")
    private String selectedDependencies;

    /** 服务器端口 */
    @Excel(name = "服务器端口")
    private Integer serverPort;

    /** 数据库名称 */
    @Excel(name = "数据库名称")
    private String databaseName;

    public void setProjectName(String projectName)
    {
        this.projectName = projectName;
    }

    public String getProjectName()
    {
        return projectName;
    }

    public void setGroupId(String groupId)
    {
        this.groupId = groupId;
    }

    public String getGroupId()
    {
        return groupId;
    }

    public void setArtifactId(String artifactId)
    {
        this.artifactId = artifactId;
    }

    public String getArtifactId()
    {
        return artifactId;
    }

    public void setDescription(String description)
    {
        this.description = description;
    }

    public String getDescription()
    {
        return description;
    }

    public void setJavaVersion(String javaVersion)
    {
        this.javaVersion = javaVersion;
    }

    public String getJavaVersion()
    {
        return javaVersion;
    }

    public void setSpringBootVersion(String springBootVersion)
    {
        this.springBootVersion = springBootVersion;
    }

    public String getSpringBootVersion()
    {
        return springBootVersion;
    }

    public void setSelectedDependencies(String selectedDependencies)
    {
        this.selectedDependencies = selectedDependencies;
    }

    public String getSelectedDependencies()
    {
        return selectedDependencies;
    }

    public void setServerPort(Integer serverPort)
    {
        this.serverPort = serverPort;
    }

    public Integer getServerPort()
    {
        return serverPort;
    }

    public void setDatabaseName(String databaseName)
    {
        this.databaseName = databaseName;
    }

    public String getDatabaseName()
    {
        return databaseName;
    }

    @Override
    public String toString() {
        return "ProjectGenerationRequest{" +
                "projectName='" + projectName + '\'' +
                ", groupId='" + groupId + '\'' +
                ", artifactId='" + artifactId + '\'' +
                ", description='" + description + '\'' +
                ", javaVersion='" + javaVersion + '\'' +
                ", springBootVersion='" + springBootVersion + '\'' +
                ", selectedDependencies='" + selectedDependencies + '\'' +
                ", serverPort=" + serverPort +
                ", databaseName='" + databaseName + '\'' +
                '}';
    }
}