package com.ruoyi.generator.domain;

import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * Spring Boot版本对象 spring_boot_versions
 *
 * @author ruoyi
 * @date 2024-08-03
 */
public class SpringBootVersion extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** ID */
    private Long id;

    /** Spring Boot版本号 */
    @Excel(name = "Spring Boot版本号")
    private String version;

    /** 支持的Java版本，逗号分隔 */
    @Excel(name = "支持的Java版本")
    private String javaVersions;

    /** 发布日期 */
    @Excel(name = "发布日期", width = 30, dateFormat = "yyyy-MM-dd")
    private String releaseDate;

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

    public void setVersion(String version)
    {
        this.version = version;
    }

    public String getVersion()
    {
        return version;
    }

    public void setJavaVersions(String javaVersions)
    {
        this.javaVersions = javaVersions;
    }

    public String getJavaVersions()
    {
        return javaVersions;
    }

    public void setReleaseDate(String releaseDate)
    {
        this.releaseDate = releaseDate;
    }

    public String getReleaseDate()
    {
        return releaseDate;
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
        return "SpringBootVersion{" +
                "id=" + id +
                ", version='" + version + '\'' +
                ", javaVersions='" + javaVersions + '\'' +
                ", releaseDate='" + releaseDate + '\'' +
                ", isActive='" + isActive + '\'' +
                '}';
    }
}