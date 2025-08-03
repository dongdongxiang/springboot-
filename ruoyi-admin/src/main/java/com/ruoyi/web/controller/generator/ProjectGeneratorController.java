package com.ruoyi.web.controller.generator;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import javax.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.generator.domain.ProjectGenerationRequest;
import com.ruoyi.generator.service.IProjectGenerationService;

/**
 * 项目生成器Controller
 *
 * @author ruoyi
 * @date 2024-08-03
 */
@RestController
@RequestMapping("/generator/project")
public class ProjectGeneratorController extends BaseController
{
    @Autowired
    private IProjectGenerationService projectGenerationService;

    /**
     * 检查依赖冲突
     */
    @PostMapping("/checkConflicts")
    public AjaxResult checkConflicts(@RequestParam String selectedDependencies, 
                                   @RequestParam String springBootVersion)
    {
        String result = projectGenerationService.checkDependencyConflicts(selectedDependencies, springBootVersion);
        if ("success".equals(result))
        {
            return AjaxResult.success("依赖检查通过");
        }
        else
        {
            return AjaxResult.warn(result);
        }
    }

    /**
     * 预览pom.xml内容
     */
    @PostMapping("/previewPom")
    public AjaxResult previewPom(@RequestBody ProjectGenerationRequest request)
    {
        try
        {
            String pomContent = projectGenerationService.generatePomXml(request);
            return AjaxResult.success("获取成功", pomContent);
        }
        catch (Exception e)
        {
            return AjaxResult.error("生成pom.xml失败: " + e.getMessage());
        }
    }

    /**
     * 预览application.yml内容
     */
    @PostMapping("/previewConfig")
    public AjaxResult previewConfig(@RequestBody ProjectGenerationRequest request)
    {
        try
        {
            String configContent = projectGenerationService.generateApplicationYml(request);
            return AjaxResult.success("获取成功", configContent);
        }
        catch (Exception e)
        {
            return AjaxResult.error("生成配置文件失败: " + e.getMessage());
        }
    }

    /**
     * 预览启动类内容
     */
    @PostMapping("/previewMainClass")
    public AjaxResult previewMainClass(@RequestBody ProjectGenerationRequest request)
    {
        try
        {
            String mainClassContent = projectGenerationService.generateMainClass(request);
            return AjaxResult.success("获取成功", mainClassContent);
        }
        catch (Exception e)
        {
            return AjaxResult.error("生成启动类失败: " + e.getMessage());
        }
    }

    /**
     * 生成并下载项目
     */
    @Log(title = "项目生成器", businessType = BusinessType.GENCODE)
    @PostMapping("/generate")
    public void generateProject(@RequestBody ProjectGenerationRequest request, 
                              HttpServletResponse response) throws IOException
    {
        try
        {
            // 生成项目
            String projectPath = projectGenerationService.generateProject(request);
            
            // 设置响应头
            response.setContentType("application/zip");
            response.setHeader("Content-Disposition", 
                             "attachment; filename=\"" + request.getArtifactId() + ".zip\"");
            
            // 压缩并返回项目文件
            try (ZipOutputStream zipOut = new ZipOutputStream(response.getOutputStream()))
            {
                File projectDir = new File(projectPath);
                zipDirectory(projectDir, projectDir.getName(), zipOut);
                zipOut.finish();
            }
            
            // 清理临时文件
            deleteDirectory(new File(projectPath));
        }
        catch (Exception e)
        {
            logger.error("项目生成失败", e);
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            response.getWriter().write("项目生成失败: " + e.getMessage());
        }
    }

    /**
     * 压缩目录到ZIP
     */
    private void zipDirectory(File sourceDir, String zipDirName, ZipOutputStream zipOut) throws IOException
    {
        File[] files = sourceDir.listFiles();
        if (files != null)
        {
            for (File file : files)
            {
                if (file.isDirectory())
                {
                    zipDirectory(file, zipDirName + "/" + file.getName(), zipOut);
                }
                else
                {
                    try (FileInputStream fis = new FileInputStream(file))
                    {
                        ZipEntry zipEntry = new ZipEntry(zipDirName + "/" + file.getName());
                        zipOut.putNextEntry(zipEntry);
                        
                        byte[] buffer = new byte[1024];
                        int length;
                        while ((length = fis.read(buffer)) > 0)
                        {
                            zipOut.write(buffer, 0, length);
                        }
                        zipOut.closeEntry();
                    }
                }
            }
        }
    }

    /**
     * 删除目录
     */
    private void deleteDirectory(File directory)
    {
        if (directory.exists())
        {
            File[] files = directory.listFiles();
            if (files != null)
            {
                for (File file : files)
                {
                    if (file.isDirectory())
                    {
                        deleteDirectory(file);
                    }
                    else
                    {
                        file.delete();
                    }
                }
            }
            directory.delete();
        }
    }
}