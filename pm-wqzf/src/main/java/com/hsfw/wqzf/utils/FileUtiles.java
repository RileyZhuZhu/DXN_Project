/**
 * @title 文件上传工具类
 * @description 实现文件批量上传、文件名解析、别名生成防止重名等功能
 * @author huangyy
 * @date 2026年1月04日
 * @version 1.0
 */
package com.hsfw.wqzf.utils;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.web.multipart.MultipartFile;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.attribute.FileTime;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;
import org.springframework.core.io.Resource;
import org.springframework.core.io.ResourceLoader;

/**
 * 文件上传工具类
 */
public class FileUtiles {

    private static final Logger logger = LoggerFactory.getLogger(FileUtiles.class);
    // 1. 线程安全缓存：文件匹配结果 + 最后修改时间（核心：规避重复大文件IO）
    private static final ConcurrentHashMap<String, Object[]> RESULT_CACHE = new ConcurrentHashMap<>();
    // 2. 线程安全缓存：过滤后的有效字段列表
    private static final ConcurrentHashMap<String, List<String>> VALID_FIELDS_CACHE = new ConcurrentHashMap<>();

    @Autowired
    private static ResourceLoader resourceLoader;

    /**
     * 文件上传信息类
     */
    public static class FileInfo {
        /**
         * 原始文件名
         */
        private String originalFileName;

        /**
         * 文件别名（防止重名）
         */
        private String aliasFileName;

        /**
         * 文件扩展名
         */
        private String fileExtension;

        /**
         * 完整文件路径（绝对路径）
         */
        private String filePath;

        /**
         * 相对文件路径（相对于项目根路径）
         */
        private String relativePath;

        /**
         * 文件大小（字节）
         */
        private long fileSize;

        /**
         * 上传状态
         */
        private boolean success;

        /**
         * 错误信息
         */
        private String errorMessage;

        public FileInfo() {
        }

        public FileInfo(String originalFileName, String aliasFileName, String fileExtension,
                String filePath, String relativePath, long fileSize, boolean success, String errorMessage) {
            this.originalFileName = originalFileName;
            this.aliasFileName = aliasFileName;
            this.fileExtension = fileExtension;
            this.filePath = filePath;
            this.relativePath = relativePath;
            this.fileSize = fileSize;
            this.success = success;
            this.errorMessage = errorMessage;
        }

        // Getter and Setter methods
        public String getOriginalFileName() {
            return originalFileName;
        }

        public void setOriginalFileName(String originalFileName) {
            this.originalFileName = originalFileName;
        }

        public String getAliasFileName() {
            return aliasFileName;
        }

        public void setAliasFileName(String aliasFileName) {
            this.aliasFileName = aliasFileName;
        }

        public String getFileExtension() {
            return fileExtension;
        }

        public void setFileExtension(String fileExtension) {
            this.fileExtension = fileExtension;
        }

        public String getFilePath() {
            return filePath;
        }

        public void setFilePath(String filePath) {
            this.filePath = filePath;
        }

        public String getRelativePath() {
            return relativePath;
        }

        public void setRelativePath(String relativePath) {
            this.relativePath = relativePath;
        }

        public long getFileSize() {
            return fileSize;
        }

        public void setFileSize(long fileSize) {
            this.fileSize = fileSize;
        }

        public boolean isSuccess() {
            return success;
        }

        public void setSuccess(boolean success) {
            this.success = success;
        }

        public String getErrorMessage() {
            return errorMessage;
        }

        public void setErrorMessage(String errorMessage) {
            this.errorMessage = errorMessage;
        }

        @Override
        public String toString() {
            return "FileInfo{" +
                    "originalFileName='" + originalFileName + '\'' +
                    ", aliasFileName='" + aliasFileName + '\'' +
                    ", fileExtension='" + fileExtension + '\'' +
                    ", filePath='" + filePath + '\'' +
                    ", relativePath='" + relativePath + '\'' +
                    ", fileSize=" + fileSize +
                    ", success=" + success +
                    ", errorMessage='" + errorMessage + '\'' +
                    '}';
        }
    }

    /**
     * 批量上传文件
     * 
     * @param files   文件列表
     * @param fileUrl 存放路径（相对于项目根路径）
     * @return 上传结果列表
     */
    public static List<FileInfo> uploadFiles(List<MultipartFile> files, String fileUrl) {
        List<FileInfo> resultList = new ArrayList<>();

        if (files == null || files.isEmpty()) {
            logger.warn("上传文件列表为空");
            return resultList;
        }

        // 获取项目根路径
        String projectRootPath = System.getProperty("user.dir");

        // 构建完整目录路径（绝对路径）
        String absoluteDirPath = projectRootPath + File.separator + fileUrl;

        // 检查并创建目标目录
        File targetDir = new File(absoluteDirPath);
        if (!targetDir.exists()) {
            boolean created = targetDir.mkdirs();
            if (!created) {
                logger.error("创建目标目录失败: {}", absoluteDirPath);
                for (MultipartFile file : files) {
                    FileInfo fileInfo = new FileInfo();
                    fileInfo.setOriginalFileName(file.getOriginalFilename());
                    fileInfo.setSuccess(false);
                    fileInfo.setErrorMessage("创建目标目录失败");
                    resultList.add(fileInfo);
                }
                return resultList;
            }
        }

        // 遍历上传每个文件
        for (MultipartFile file : files) {
            FileInfo fileInfo = uploadSingleFile(file, fileUrl);
            resultList.add(fileInfo);
        }

        return resultList;
    }

    /**
     * 上传单个文件
     * 
     * @param file    上传的文件
     * @param fileUrl 存放路径（相对于项目根路径）
     * @return 上传结果
     */
    public static FileInfo uploadSingleFile(MultipartFile file, String fileUrl) {
        FileInfo fileInfo = new FileInfo();

        try {
            // 检查文件是否为空
            if (file == null || file.isEmpty()) {
                fileInfo.setSuccess(false);
                fileInfo.setErrorMessage("文件为空");
                logger.warn("上传文件为空");
                return fileInfo;
            }

            // 获取原始文件名
            String originalFileName = file.getOriginalFilename();
            fileInfo.setOriginalFileName(originalFileName);

            // 检查文件名是否有效
            if (originalFileName == null || originalFileName.isEmpty()) {
                fileInfo.setSuccess(false);
                fileInfo.setErrorMessage("文件名为空");
                logger.warn("上传文件名为空");
                return fileInfo;
            }

            // 获取文件扩展名
            String fileExtension = getFileExtension(originalFileName);
            fileInfo.setFileExtension(fileExtension);

            // 生成文件别名（防止重名）
            String aliasFileName = generateAliasFileName(fileExtension);
            fileInfo.setAliasFileName(aliasFileName);

            // 获取项目根路径
            String projectRootPath = System.getProperty("user.dir");

            // 构建完整目录路径（绝对路径）
            String absoluteDirPath = projectRootPath + File.separator + fileUrl;
            
            // 检查并创建目标目录
            File targetDir = new File(absoluteDirPath);
            if (!targetDir.exists()) {
                boolean created = targetDir.mkdirs();
                if (!created) {
                    fileInfo.setSuccess(false);
                    fileInfo.setErrorMessage("创建目标目录失败: " + absoluteDirPath);
                    logger.error("创建目标目录失败: {}", absoluteDirPath);
                    return fileInfo;
                }
                logger.info("创建目标目录成功: {}", absoluteDirPath);
            }

            // 构建完整文件路径（绝对路径）
            String absolutePath = absoluteDirPath + File.separator + aliasFileName;
            fileInfo.setFilePath(absolutePath);

            // 构建相对文件路径（相对于项目根路径）
            String relativePath = fileUrl + File.separator + aliasFileName;
            fileInfo.setRelativePath(relativePath);

            // 获取文件大小
            long fileSize = file.getSize();
            fileInfo.setFileSize(fileSize);

            // 保存文件
            File targetFile = new File(absolutePath);
            file.transferTo(targetFile);

            fileInfo.setSuccess(true);
            logger.info("文件上传成功: 原始文件名={}, 别名={}, 绝对路径={}, 相对路径={}, 大小={}字节",
                    originalFileName, aliasFileName, absolutePath, relativePath, fileSize);

        } catch (IOException e) {
            fileInfo.setSuccess(false);
            fileInfo.setErrorMessage("文件上传失败: " + e.getMessage());
            logger.error("文件上传失败: {}", e.getMessage(), e);
        } catch (Exception e) {
            fileInfo.setSuccess(false);
            fileInfo.setErrorMessage("文件上传异常: " + e.getMessage());
            logger.error("文件上传异常: {}", e.getMessage(), e);
        }

        return fileInfo;
    }

    /**
     * 获取文件扩展名
     * 
     * @param fileName 文件名
     * @return 文件扩展名（包含点号），如果没有扩展名则返回空字符串
     */
    public static String getFileExtension(String fileName) {
        if (fileName == null || fileName.isEmpty()) {
            return "";
        }

        int lastDotIndex = fileName.lastIndexOf('.');
        if (lastDotIndex == -1 || lastDotIndex == fileName.length() - 1) {
            return "";
        }

        return fileName.substring(lastDotIndex);
    }

    /**
     * 生成文件别名（防止重名）
     * 使用时间戳 + UUID + 随机数组合生成唯一文件名
     * 
     * @param fileExtension 文件扩展名
     * @return 文件别名
     */
    public static String generateAliasFileName(String fileExtension) {
        // 生成时间戳（精确到毫秒）
        String timestamp = new SimpleDateFormat("yyyyMMddHHmmssSSS").format(new Date());

        // 生成UUID（取前8位）
        String uuid = UUID.randomUUID().toString().replace("-", "").substring(0, 8);

        // 生成随机数（4位）
        String randomNum = String.format("%04d", (int) (Math.random() * 10000));

        // 组合生成别名：时间戳 + UUID + 随机数 + 扩展名
        return timestamp + "_" + uuid + "_" + randomNum + fileExtension;
    }

    /**
     * 生成文件别名（自定义格式）
     * 
     * @param fileExtension 文件扩展名
     * @param prefix        文件名前缀
     * @return 文件别名
     */
    public static String generateAliasFileName(String fileExtension, String prefix) {
        String timestamp = new SimpleDateFormat("yyyyMMddHHmmssSSS").format(new Date());
        String uuid = UUID.randomUUID().toString().replace("-", "").substring(0, 8);
        String randomNum = String.format("%04d", (int) (Math.random() * 10000));

        return prefix + "_" + timestamp + "_" + uuid + "_" + randomNum + fileExtension;
    }

    /**
     * 删除文件
     * 
     * @param filePath 文件路径（可以是绝对路径或相对路径）
     * @return 删除是否成功
     */
    public static boolean deleteFile(String filePath) {
        if (filePath == null || filePath.isEmpty()) {
            logger.warn("文件路径为空");
            return false;
        }

        // 如果是相对路径，转换为绝对路径
        File file;
        if (filePath.startsWith("/") || filePath.contains(":")) {
            // 绝对路径
            file = new File(filePath);
        } else {
            // 相对路径，基于项目根路径
            String projectRootPath = System.getProperty("user.dir");
            String absolutePath = projectRootPath + File.separator + filePath;
            file = new File(absolutePath);
        }

        if (!file.exists()) {
            logger.warn("文件不存在: {}", file.getAbsolutePath());
            return false;
        }

        boolean deleted = file.delete();
        if (deleted) {
            logger.info("文件删除成功: {}", file.getAbsolutePath());
        } else {
            logger.error("文件删除失败: {}", file.getAbsolutePath());
        }

        return deleted;
    }

    /**
     * 批量删除文件
     * 
     * @param filePaths 文件路径列表
     * @return 删除成功的文件数量
     */
    public static int deleteFiles(List<String> filePaths) {
        if (filePaths == null || filePaths.isEmpty()) {
            logger.warn("文件路径列表为空");
            return 0;
        }

        int successCount = 0;
        for (String filePath : filePaths) {
            if (deleteFile(filePath)) {
                successCount++;
            }
        }

        return successCount;
    }

    /**
     * 检查文件是否存在
     * 
     * @param filePath 文件路径
     * @return 文件是否存在
     */
    public static boolean fileExists(String filePath) {
        if (filePath == null || filePath.isEmpty()) {
            return false;
        }
        return new File(filePath).exists();
    }

    /**
     * 获取文件大小
     * 
     * @param filePath 文件路径
     * @return 文件大小（字节），如果文件不存在返回-1
     */
    public static long getFileSize(String filePath) {
        if (filePath == null || filePath.isEmpty()) {
            return -1;
        }

        File file = new File(filePath);
        if (!file.exists()) {
            return -1;
        }

        return file.length();
    }

    /**
     * 解析文件路径，支持从resources文件夹加载
     * 
     * @param filePath 文件路径或文件名
     * @return 解析后的文件路径
     */
    private static Path resolveResourceFilePath(String filePath) {

        ClassPathResource classPathResource = new ClassPathResource(filePath);
        try {
            InputStream inputStream = classPathResource.getInputStream();
        } catch (IOException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }

        // 检查是否为绝对路径
        Path path = Paths.get(filePath);
        if (path.isAbsolute()) {
            return path;
        }

        // 尝试从项目根路径的resources文件夹加载
        String projectRootPath = System.getProperty("user.dir");
        Path resourcesPath = Paths.get(projectRootPath, "src", "main", "resources", filePath);
        if (Files.exists(resourcesPath)) {
            return resourcesPath;
        }

        // 尝试从编译后的target/classes目录加载
        Path targetClassesPath = Paths.get(projectRootPath, "target", "classes", filePath);
        if (Files.exists(targetClassesPath)) {
            return targetClassesPath;
        }

        // 作为最后尝试，直接返回原始路径
        return path;
    }

    /**
     * 高频调用：高效判断大文件是否包含字段列表中的任意一个字段
     * 
     * @param filePath       文件完整路径或resources文件夹中的文件名
     * @param targetFields   目标字段列表
     * @param fieldsCacheKey 字段列表唯一标识
     * @return 包含任意一个字段返回 true，否则返回 false
     * @throws IOException
     */
    public static boolean isBigFileContainsAnyField(String filePath, List<String> targetFields, String fieldsCacheKey) {

        ClassPathResource classPathResource = new ClassPathResource(filePath);
        try {
            InputStream inputStream = classPathResource.getInputStream();

            // 步骤1：缓存并获取有效字段列表（避免重复过滤）
            List<String> validFields = VALID_FIELDS_CACHE.computeIfAbsent(fieldsCacheKey, key -> targetFields.stream()
                    .filter(field -> field != null && !field.trim().isEmpty())
                    .collect(Collectors.toList()));
            if (validFields.isEmpty()) {
                return false;
            }
            // 步骤3：缓存无效/无缓存，逐行读取大文件并匹配（高效缓冲流+双重短路）
            boolean matchResult = false;

            try (BufferedReader br = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8))) {
                String line;
                while ((line = br.readLine()) != null) {
                    for (String field : validFields) {
                        if (line.contains(field)) {
                            matchResult = true;
                            // 双重短路：立即终止所有循环，不读取剩余内容
                            break;
                        }
                    }
                    if (matchResult) {
                        break;
                    }
                }
            }
            // 步骤4：更新缓存，供后续高频调用复用
            // RESULT_CACHE.put(filePath, new Object[]{matchResult,
            // currentFileLastModified});
            return matchResult;
        } catch (IOException e) {
            // 异常时移除无效缓存，避免后续复用
            RESULT_CACHE.remove(filePath);
            return false;
        }
    }
}
