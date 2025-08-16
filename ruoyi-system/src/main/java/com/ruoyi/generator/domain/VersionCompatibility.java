package com.ruoyi.generator.domain;

/**
 * 版本兼容性对象
 * 
 * @author ruoyi
 * @date 2024-08-16
 */
public class VersionCompatibility
{
    private boolean compatible;
    private String message;
    private String recommendation;
    
    public VersionCompatibility()
    {
    }
    
    public VersionCompatibility(boolean compatible, String message, String recommendation)
    {
        this.compatible = compatible;
        this.message = message;
        this.recommendation = recommendation;
    }
    
    public boolean isCompatible()
    {
        return compatible;
    }
    
    public void setCompatible(boolean compatible)
    {
        this.compatible = compatible;
    }
    
    public String getMessage()
    {
        return message;
    }
    
    public void setMessage(String message)
    {
        this.message = message;
    }
    
    public String getRecommendation()
    {
        return recommendation;
    }
    
    public void setRecommendation(String recommendation)
    {
        this.recommendation = recommendation;
    }
    
    @Override
    public String toString()
    {
        return "VersionCompatibility{" +
                "compatible=" + compatible +
                ", message='" + message + '\'' +
                ", recommendation='" + recommendation + '\'' +
                '}';
    }
}