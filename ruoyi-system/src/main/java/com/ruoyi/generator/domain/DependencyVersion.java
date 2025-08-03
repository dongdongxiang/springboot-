package com.ruoyi.generator.domain;

import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 依赖版本对象 dependency_versions
 *
 * @author ruoyi
 * @date 2024-08-03
 */
public class DependencyVersion extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** ID */
    private Long id;

    /** 依赖库ID */
    @Excel(name = "依赖库ID")
    private Long dependencyId;

    /** 依赖版本 */
    @Excel(name = "依赖版本")
    private String version;

    /** 适配的Spring Boot版本 */
    @Excel(name = "适配的Spring Boot版本")
    private String springBootVersion;

    /** 是否推荐版本（0否 1是） */
    @Excel(name = "是否推荐版本", readConverterExp = "0=否,1=是")
    private String isRecommended;

    /** 是否启用（0否 1是） */
    @Excel(name = "是否启用", readConverterExp = "0=否,1=是")
    private String isActive;

    public void setId(Long id)
    {
        this.id = id;
    }

    public Long getId()
    {
        return id;
    }

    public void setDependencyId(Long dependencyId)
    {
        this.dependencyId = dependencyId;
    }

    public Long getDependencyId()
    {
        return dependencyId;
    }

    public void setVersion(String version)
    {
        this.version = version;
    }

    public String getVersion()
    {
        return version;
    }

    public void setSpringBootVersion(String springBootVersion)
    {
        this.springBootVersion = springBootVersion;
    }

    public String getSpringBootVersion()
    {
        return springBootVersion;
    }

    public void setIsRecommended(String isRecommended)
    {
        this.isRecommended = isRecommended;
    }

    public String getIsRecommended()
    {
        return isRecommended;
    }

    public void setIsActive(String isActive)
    {
        this.isActive = isActive;
    }

    public String getIsActive()
    {
        return isActive;
    }

    @Override
    public String toString() {
        return "DependencyVersion{" +
                "id=" + id +
                ", dependencyId=" + dependencyId +
                ", version='" + version + '\'' +
                ", springBootVersion='" + springBootVersion + '\'' +
                ", isRecommended='" + isRecommended + '\'' +
                ", isActive='" + isActive + '\'' +
                '}';
    }
}