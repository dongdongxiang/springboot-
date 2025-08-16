package com.ruoyi.generator.domain;

/**
 * 推荐版本组合对象
 * 
 * @author ruoyi
 * @date 2024-08-16
 */
public class RecommendedVersion
{
    private String javaVersion;
    private String springBootVersion;
    private String description;
    private boolean isDefault;
    
    public RecommendedVersion()
    {
    }
    
    public RecommendedVersion(String javaVersion, String springBootVersion, String description, boolean isDefault)
    {
        this.javaVersion = javaVersion;
        this.springBootVersion = springBootVersion;
        this.description = description;
        this.isDefault = isDefault;
    }
    
    public String getJavaVersion()
    {
        return javaVersion;
    }
    
    public void setJavaVersion(String javaVersion)
    {
        this.javaVersion = javaVersion;
    }
    
    public String getSpringBootVersion()
    {
        return springBootVersion;
    }
    
    public void setSpringBootVersion(String springBootVersion)
    {
        this.springBootVersion = springBootVersion;
    }
    
    public String getDescription()
    {
        return description;
    }
    
    public void setDescription(String description)
    {
        this.description = description;
    }
    
    public boolean isDefault()
    {
        return isDefault;
    }
    
    public void setDefault(boolean isDefault)
    {
        this.isDefault = isDefault;
    }
    
    @Override
    public String toString()
    {
        return "RecommendedVersion{" +
                "javaVersion='" + javaVersion + '\'' +
                ", springBootVersion='" + springBootVersion + '\'' +
                ", description='" + description + '\'' +
                ", isDefault=" + isDefault +
                '}';
    }
}