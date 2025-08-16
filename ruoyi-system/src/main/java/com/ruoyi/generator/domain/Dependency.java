package com.ruoyi.generator.domain;

import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.List;

/**
 * 依赖库对象 dependencies
 *
 * @author ruoyi
 * @date 2024-08-03
 */
public class Dependency extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** ID */
    private Long id;

    /** Maven构件ID */
    @Excel(name = "Maven构件ID")
    private String artifactId;

    /** Maven组ID */
    @Excel(name = "Maven组ID")
    private String groupId;

    /** 依赖名称 */
    @Excel(name = "依赖名称")
    private String name;

    /** 依赖描述 */
    @Excel(name = "依赖描述")
    private String description;

    /** 分类ID */
    @Excel(name = "分类ID")
    private Long categoryId;

    /** 是否是spring-boot-starter（0否 1是） */
    @Excel(name = "是否是spring-boot-starter", readConverterExp = "0=否,1=是")
    private String isStarter;

    /** 是否官方依赖（0否 1是） */
    @Excel(name = "是否官方依赖", readConverterExp = "0=否,1=是")
    private String isOfficial;

    /** 是否启用（0否 1是） */
    @Excel(name = "是否启用", readConverterExp = "0=否,1=是")
    private String isActive;

    /** 分类信息 */
    private DependencyCategory category;

    /** 版本列表 */
    @JsonIgnore
    private List<DependencyVersion> versions;

    public void setId(Long id)
    {
        this.id = id;
    }

    public Long getId()
    {
        return id;
    }

    public void setArtifactId(String artifactId)
    {
        this.artifactId = artifactId;
    }

    public String getArtifactId()
    {
        return artifactId;
    }

    public void setGroupId(String groupId)
    {
        this.groupId = groupId;
    }

    public String getGroupId()
    {
        return groupId;
    }

    public void setName(String name)
    {
        this.name = name;
    }

    public String getName()
    {
        return name;
    }

    public void setDescription(String description)
    {
        this.description = description;
    }

    public String getDescription()
    {
        return description;
    }

    public void setCategoryId(Long categoryId)
    {
        this.categoryId = categoryId;
    }

    public Long getCategoryId()
    {
        return categoryId;
    }

    public void setIsStarter(String isStarter)
    {
        this.isStarter = isStarter;
    }

    public String getIsStarter()
    {
        return isStarter;
    }

    public void setIsOfficial(String isOfficial)
    {
        this.isOfficial = isOfficial;
    }

    public String getIsOfficial()
    {
        return isOfficial;
    }

    public void setIsActive(String isActive)
    {
        this.isActive = isActive;
    }

    public String getIsActive()
    {
        return isActive;
    }

    public DependencyCategory getCategory() {
        return category;
    }

    public void setCategory(DependencyCategory category) {
        this.category = category;
    }

    public List<DependencyVersion> getVersions() {
        return versions;
    }

    public void setVersions(List<DependencyVersion> versions) {
        this.versions = versions;
    }

    @Override
    public String toString() {
        return "Dependency{" +
                "id=" + id +
                ", artifactId='" + artifactId + '\'' +
                ", groupId='" + groupId + '\'' +
                ", name='" + name + '\'' +
                ", description='" + description + '\'' +
                ", categoryId=" + categoryId +
                ", isStarter='" + isStarter + '\'' +
                ", isOfficial='" + isOfficial + '\'' +
                ", isActive='" + isActive + '\'' +
                '}';
    }
}