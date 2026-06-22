package com.hsfw.pmbasicdata.service.impl;

import cn.hutool.core.io.IoUtil;
import com.hsfw.dbmodule.dao.FileDao;
import com.hsfw.dbmodule.dao.LoginDao;
import com.hsfw.dbmodule.entity.FileInfoDO;
import com.hsfw.dbmodule.entity.FileInfoQuery;
import com.hsfw.dbmodule.entity.UserDetail;
import com.hsfw.dbmodule.mongodb.TemplateDao;
import com.hsfw.dbmodule.utils.JWTUtil;
import com.hsfw.pmbasicdata.service.FileService;
import com.hsfw.pmbasicdata.utils.EnumOptionType;
import com.hsfw.pmbasicdata.utils.SystemUtils;
import org.apache.commons.io.FileUtils;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.util.ResourceUtils;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletRequest;
import java.io.*;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.*;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipOutputStream;

/**
 * @author 邓康欣
 * @date 20201029
 * @description 文档管理的业务实现类
 */
@Service
public class FileServiceImpl implements FileService {
    @Autowired
    FileDao fileDao;
    @Autowired
    TemplateDao mongoTemplateDao;
    @Autowired
    JWTUtil jwtUtil;
    @Autowired
    LoginDao loginDao;
    @Autowired
    SystemUtils systemUtils;

    public String fileServer;

    /**
     * @param typeCode 类别的code编号
     * @author 邓康欣
     * @date 20201029
     * @description 根据文件类别获取当前类下的下拉框数据
     */
    @Override
    public HashMap<String, Object> getDropdownData(String typeCode) {
        List<Map<String, Object>> sourceData = fileDao.selectSourceDataByCategory(typeCode);
        List<Map<String, Object>> formatData = fileDao.selectFormatDataByCategory(typeCode);
        HashMap<String, Object> dropdownData = new HashMap<>();
        // key 为前台需要的key
        dropdownData.put("sourceOptions", sourceData);
        dropdownData.put("formatOptions", formatData);
        return dropdownData;
    }

    /**
     * @author 邓康欣
     * @date 20201029
     * @description 获取文件类别数据
     */
    @Override
    public List<Map<String, Object>> getCategoryData() {
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
        String userId = "admin";
        Integer isOpen = jwtUtil.getUserFromToken(request).getIsOpen();
        if(isOpen == 1){
            userId = jwtUtil.getUserFromToken(request).getAccount();
        }
        return fileDao.selectCategoryData(userId);
    }

    /**
     * @return 类型为List<Map<String,Object>>的类别数据
     * @author 邓康欣
     * @date 20201104
     * @description 获取文件来源数据
     */
    @Override
    public List<Map<String, Object>> getSourceData() {
        // 不用搜索条件
        List<Map<String, Object>> sourceData = fileDao.selectSourceDataByCategory(null);
        return sourceData;
    }

    /**
     * @param query 文件条件筛选对象
     * @return 类型为HashMap<String,Object>的文件分页数据
     * @author 邓康欣
     * @date 20201029
     * @description 根据筛选条件查询文件分页数据
     */
    @Override
    public HashMap<String, Object> getFileData(FileInfoQuery query) {
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
        String userId = "admin";
        Integer isOpen = jwtUtil.getUserFromToken(request).getIsOpen();
        if(isOpen == 1){
            userId = jwtUtil.getUserFromToken(request).getAccount();
        }
        HashMap<String, Object> returnData = new HashMap<>();
        query.setCreateUser(userId);
        int count = fileDao.selectFileDataCount(query);
        returnData.put("num", count);
        List<Map<String, Object>> fileData = new ArrayList<>();
        if (count == 0) {
            returnData.put("data", fileData);
        } else {
            fileData = fileDao.selectFileData(query);
            returnData.put("data", fileData);
        }
        return returnData;
    }

    /**
     * @param ids 文件id集合
     * @return 是否删除成功
     * @author 邓康欣
     * @date 20201029
     * @description 根据id集合删除文件
     */
    @Override
    public Boolean deleteFileByIds(List<Integer> ids) {
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
        String userId = "admin";
        Integer isOpen = jwtUtil.getUserFromToken(request).getIsOpen();
        if(isOpen == 1){
            userId = jwtUtil.getUserFromToken(request).getAccount();
        }
        // 先删除文件资源
//        List<String> gridfsids = fileDao.getGridfsidByIds(ids,userId);
//        if (gridfsids.size() > 0) {
//            mongoTemplateDao.removeFile(gridfsids);
//        } else {
//            return false;
//        }

        int b = fileDao.deleteFileByIds(ids,userId);
        if (b > 0) {
            return true;
        } else {
            return false;
        }
    }

    /**
     * @param query 文件信息
     * @return 是否更新成功
     * @author 邓康欣
     * @date 20201029
     * @description 根据id更新文件
     */
    @Override
    public Boolean updateFileById(FileInfoQuery query) {
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
//        String account = jwtUtil.getUserFromToken(request).getAccount();
        String account = "admin";
        Integer isOpen = jwtUtil.getUserFromToken(request).getIsOpen();
        if(isOpen == 1){
            account = jwtUtil.getUserFromToken(request).getAccount();
        }
        List<UserDetail> list = loginDao.findUserByAccountAllStatus(account);
        for (int i = 0; i < list.size(); i++) {
            query.setModifyid(list.get(i).getId());
        }
        query.setUpdateUser(account);
        int b = fileDao.updateFileById(query);
        if (b > 0) {
            return true;
        } else {
            return false;
        }
    }

    /**
     * @param enumType 枚举类型
     * @param enumName 新增枚举名称
     * @return 是否新增成功
     * @author 邓康欣
     * @date 20201030
     * @description 新增枚举数据
     */
    @Override
    public Boolean addEnumData(String enumType, String enumName) {
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
        String userId = "admin";
        Integer isOpen = jwtUtil.getUserFromToken(request).getIsOpen();
        if(isOpen == 1){
            userId = jwtUtil.getUserFromToken(request).getAccount();
        }
        String tableName = "";
        EnumOptionType[] enumOptionTypeValues = EnumOptionType.values();
        for (EnumOptionType enumOptionType : enumOptionTypeValues) {
            if (enumOptionType.getStatusCode().equalsIgnoreCase(enumType)) {
                tableName = enumOptionType.getStatusMsg();
            }
        }

        String typeCode = fileDao.enumIsExist(tableName.toUpperCase(), enumName);
        if (StringUtils.isEmpty(typeCode)) {
            // 如果数据库中不存在同名的枚举数据，则把信息插入数据库
            int n = fileDao.insertEnumData(tableName.toUpperCase(), enumName,userId);
            if (n > 0) {
                return true;
            }
        } else {
            // 否则，提示用户已存在不可插入
            throw new RuntimeException("已存在该类型，不可重复插入");
        }
        return false;
    }

    /**
     * @param enumType 枚举类型
     * @param enumType 枚举编号
     * @param enumName 新增枚举名称
     * @return 是否编辑成功
     * @author 邓康欣
     * @date 20201030
     * @description 编辑枚举数据
     */
    @Override
    public Boolean editEnumData(String enumType, Integer enumId, String enumName) {
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
        String userId = "admin";
        Integer isOpen = jwtUtil.getUserFromToken(request).getIsOpen();
        if(isOpen == 1){
            userId = jwtUtil.getUserFromToken(request).getAccount();
        }
        String tableName = "";
        EnumOptionType[] enumOptionTypeValues = EnumOptionType.values();
        for (EnumOptionType enumOptionType : enumOptionTypeValues) {
            if (enumOptionType.getStatusCode().equalsIgnoreCase(enumType)) {
                tableName = enumOptionType.getStatusMsg();
            }
        }

        String typeCode = fileDao.enumIsExist(tableName.toUpperCase(), enumName);
        if (StringUtils.isEmpty(typeCode)) {
            // 如果数据库中不存在同名的枚举数据，则更新信息
            int n = fileDao.updateEnumDataById(tableName.toUpperCase(), enumId, enumName,userId);
            if (n > 0) {
                return true;
            }
        } else {
            // 否则，提示用户已存在不可插入
            throw new RuntimeException("已存在该类型，请重新输入");
        }
        return false;
    }

    /**
     * @param enumType 枚举类型
     * @param enumId   枚举编号
     * @param typeCode 枚举typeCode
     * @return 是否删除成功
     * @author 邓康欣
     * @date 20201030
     * @description 根据id删除枚举数据
     */
    @Override
    public Boolean deleteEnumData(String enumType, Integer enumId, String typeCode) {
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
        String userId = "admin";
        Integer isOpen = jwtUtil.getUserFromToken(request).getIsOpen();
        if(isOpen == 1){
            userId = jwtUtil.getUserFromToken(request).getAccount();
        }
        String tableName = "";
        EnumOptionType[] enumOptionTypeValues = EnumOptionType.values();
        for (EnumOptionType enumOptionType : enumOptionTypeValues) {
            if (enumOptionType.getStatusCode().equalsIgnoreCase(enumType)) {
                tableName = enumOptionType.getStatusMsg();
            }
        }

        int count = fileDao.enumIsUsed(tableName, typeCode);
        if (count == 0) {
            // 如果枚举数据未被使用则删除
            int n = fileDao.deleteEnumDataById(tableName.toUpperCase(), enumId,userId);
            if (n > 0) {
                return true;
            }
        } else {
            // 否则，提示用户已存在不可插入
            throw new RuntimeException("该分类正在被使用！如需删除，请先把当前分类的资料移动到其他分类。");
        }
        return false;
    }

    /**
     * @param files 导入资料文件
     * @return 是否导入成功
     * @author 邓康欣
     * @date 20201103
     * @description 导入文件资料
     * @param category 文件类别
     * @param source 文件来源
     * @param objType 是否是obj对象
     * @param files 导入资料文件
     * @return 是否导入成功
     * */
    @Override
    public Boolean addFileData(String category, String source, Integer objType, MultipartFile[] files, HttpServletRequest request) {
        HttpServletRequest request1 = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
        String account = jwtUtil.getUserFromToken(request).getAccount();
        int x = 0;
        try {
            for (MultipartFile uploadFile : files) {
                FileInfoDO entity = new FileInfoDO();
                entity.setCategory(category);
                entity.setSource(source);
                // 当前用户id
                Integer userId = jwtUtil.getUserFromToken(request).getId();
                entity.setUploadId(userId);
                entity.setUploadTime(new Date());
                entity.setModifyId(userId);
                entity.setModifyTime(new Date());
                // 转成MB
                entity.setSize((double) uploadFile.getSize() / 1024 / 1024);
                String fileName = uploadFile.getOriginalFilename();
                entity.setName(fileName.substring(0, fileName.lastIndexOf(".")));
                // 取该格式对应的枚举typeCode，如文件格式枚举数据不存在，则插入
                String suffix = fileName.substring(fileName.lastIndexOf(".") + 1);

                // 文件预览需要的返回头
                if (1 == objType) {
                    entity.setContentType("application/obj");
                } else {
                    entity.setContentType(this.getContentType(suffix));
                }

                String typeCode = fileDao.enumIsExist("FILE_FORMAT", suffix);
                if (StringUtils.isEmpty(typeCode)) {
                    fileDao.insertEnumData("FILE_FORMAT", suffix,account);
                    entity.setFormat(fileDao.enumIsExist("FILE_FORMAT", suffix));
                } else {
                    entity.setFormat(typeCode);
                }
//                // 把文档数据插入mongodb数据库
//                InputStream inputStream = uploadFile.getInputStream();
//                String gridfsid = mongoTemplateDao.uploadFileToGridFS(inputStream, uploadFile.getContentType());
//                entity.setGridfsid(gridfsid);
                File filepath = new File(ResourceUtils.getURL("").getPath());
                String pathStr = filepath.getAbsolutePath();
                String newPath = "";
                boolean isWindows = systemUtils.isWindows();
                boolean isKylin = systemUtils.isKylinOS();
                if(isWindows){
                    newPath = pathStr + "\\scenarioFile\\" + fileName;
                }
                if(isKylin){
                    newPath = pathStr + "/scenarioFile/" + fileName;
                }

                File newFile = new File(newPath);
                if (!newFile.getParentFile().exists()) {
                    newFile.getParentFile().mkdirs();
                }
                InputStream inputStream = uploadFile.getInputStream();
                OutputStream out = new FileOutputStream(newPath);
                byte[] bytes = new byte[2048];
                int n = -1;
                while ((n = inputStream.read(bytes, 0, bytes.length)) != -1) {
                    out.write(bytes, 0, n);
                }
                // 文档信息插入mysql数据库
                entity.setCreateUser(account);
                entity.setFilePath(newPath);
                fileDao.insertFileData(entity);
                x++;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        if (x == files.length) {
            return true;
        } else {
            return false;
        }
    }

    /**
     * @param suffix 文件后缀
     * @return 文件返回头类型
     * @author 邓康欣
     * @date 20201112
     * @description 根据文件类型获取文件返回头类型
     */
    private String getContentType(String suffix) {
        if (suffix.equalsIgnoreCase("JPEG") || suffix.equalsIgnoreCase("JPG")
                || suffix.equalsIgnoreCase("PNG") || suffix.equalsIgnoreCase("BMP")
                || suffix.equalsIgnoreCase("GIF")) {
            return "image/jpeg";
        } else if (suffix.equalsIgnoreCase("XML")) {
            return "text/xml";
        } else if (suffix.equalsIgnoreCase("TXT")) {
            return "text/plain";
        } else if (suffix.equalsIgnoreCase("MP4")) {
            return "video/mp4";
        } else if (suffix.equalsIgnoreCase("PDF")) {
            return "application/pdf";
        } else if (suffix.equalsIgnoreCase("DOCX") || suffix.equalsIgnoreCase("DOC")) {
            return "application/msword";
        } else if (suffix.equalsIgnoreCase("xlsx") || suffix.equalsIgnoreCase("xls")) {
            return "application/vnd.ms-excel";
        } else if (suffix.equalsIgnoreCase("obj")) {
            // 三维模型类型
            return "application/obj";
        }

        return "unknown";
    }


    /**
     * @param ids 文件编号集合
     * @return 导出文件的输入流数据
     * @author 邓康欣
     * @date 20201103
     * @description 批量导出文件资料
     */
    @Override
    public File exportFiles(List<Integer> ids) {
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
        String userId = "admin";
        Integer isOpen = jwtUtil.getUserFromToken(request).getIsOpen();
        if(isOpen == 1){
            userId = jwtUtil.getUserFromToken(request).getAccount();
        }
        List<Map<String, Object>> fileData = new ArrayList<>();
        // 根据文件id集合获取文件信息
        List<FileInfoDO> files = fileDao.selectFilesByIds(ids,userId);
        for (FileInfoDO eachFile : files) {
            Map<String, Object> eachMap = new HashMap<>();
            // 加后缀名的表名
            eachMap.put("fileName", eachFile.getName() + "." + eachFile.getFormat());
            File file = new File(eachFile.getFilePath());
            try {
                FileInputStream is = new FileInputStream(file);
                eachMap.put("fileStream", is);
            } catch (FileNotFoundException e) {
                e.printStackTrace();
            }
            fileData.add(eachMap);
        }
        return generateZipFile(fileData);
    }

    /**
     * @param fileList 文件信息集合
     * @return 导出文件的输入流数据
     * @author 邓康欣
     * @date 20201105
     * @description 把多个需要导出的文件集合在一起，生成一个zip文件
     */
    private File generateZipFile(List<Map<String, Object>> fileList) {
        File zipFile = new File("文档资料.zip");
        ZipOutputStream zipOutputStream;
        try {
            zipOutputStream = new ZipOutputStream(new FileOutputStream(zipFile));
            for (Map<String, Object> eachMap : fileList) {
                // 创建zip实体（一个文件对应一个ZipEntry）
                ZipEntry entry = new ZipEntry(String.valueOf(eachMap.get("fileName")));
                // 获取需要下载的文件流
                BufferedInputStream bufferedInputStream = new BufferedInputStream((InputStream) eachMap.get("fileStream"));
                zipOutputStream.putNextEntry(entry);
                //文件流循环写入ZipOutputStream
                int len;
                byte[] buffer = new byte[1024];
                while ((len = bufferedInputStream.read(buffer)) != -1) {
                    zipOutputStream.write(buffer, 0, len);
                }
            }
            // 输入流必须关闭，否则zip解压出错
            zipOutputStream.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        return zipFile;
    }

    /**
     * @author 邓康欣
     * @date 20201109
     * @description 获取文件预览数据
     * @param fileId 文件编号
     * @return 文件对象数据
     * */
    @Override
    public FileInfoDO getFileDataForView(Integer fileId) {
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
        String userId = "admin";
        Integer isOpen = jwtUtil.getUserFromToken(request).getIsOpen();
        if(isOpen == 1){
            userId = jwtUtil.getUserFromToken(request).getAccount();
        }
        List<Integer> fileIdList = new ArrayList<>();
        fileIdList.add(fileId);
        // 根据文件id集合获取文件信息
        List<FileInfoDO> files = fileDao.selectFilesByIds(fileIdList,userId);
        // 取出来的文件对象只会有一个
        FileInfoDO fileData = files.get(0);
//        InputStream inputStream = mongoTemplateDao.getFileById(fileData.getGridfsid());
        File f = new File(fileData.getFilePath());
        FileInputStream is = null;
        try {
             is = new FileInputStream(f);
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }

        String contentType = fileData.getContentType();
        if (contentType.equalsIgnoreCase("application/msword")
                || contentType.equalsIgnoreCase("application/vnd.ms-excel")) {

            // 预览doc文件需要先转成pdf
            FileOutputStream os = null;
            try {
                File filepath = new File(ResourceUtils.getURL("").getPath());
                String pathStr = "";
                boolean isWindows = systemUtils.isWindows();
                boolean isKylin = systemUtils.isKylinOS();
                if(isWindows){
                    pathStr = filepath.getAbsolutePath()+"\\pdf\\";
                }
                if(isKylin){
                    pathStr = filepath.getAbsolutePath()+"/pdf/";
                }
                File newFile = new File(pathStr);
                //临时文件，可以放在项目目录下，用完删除，但一定要有文件夹，没有的话需要创建
                File changedFile = new File(pathStr + "test.pdf");
                if(!newFile.exists() && !newFile.isDirectory()){
                    newFile.mkdirs();
                }
                File PdfFile = null;
                // Aspose conversion is not available in this environment
                // Word and Excel to PDF conversion has been disabled
                
                fileData.setFormat("pdf");
                if (PdfFile != null) {
                    fileData.setContent(IoUtil.readBytes(Files.newInputStream(PdfFile.toPath())));
                }
            } catch (Exception e) {
                e.printStackTrace();
            }finally {
                if(os != null){
                    try {
                        os.close();
                        //关闭输出流删除临时文件
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }
                if(is != null){
                    try {
                        //关闭输入流
                        is.close();
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }
            }
        } else if (contentType.equalsIgnoreCase("application/obj")) {
            // 无需返回数据
            fileData.setContent(new byte[]{});
            String path = "";
            boolean isWindows = systemUtils.isWindows();
            boolean isKylin = systemUtils.isKylinOS();
            if(isWindows){
                path = fileServer + "\\3Dmodel\\";
            }
            if(isKylin){
                path = fileServer + "/3Dmodel/";
            }
            File zipFile = null;
            ZipFile zip = null;
            InputStream in;
            OutputStream out;
            try {
                // 待解压的文件
                zipFile = new File(path + fileData.getName() + "." + fileData.getFormat());
                if (is != null) {
                    FileUtils.copyInputStreamToFile(is, zipFile);
                }

                File pathFile = new File(path);
                if(!pathFile.exists()) {
                    // 生成路径不存在，则生成
                    pathFile.mkdirs();
                }
                // 解决zip文件中有中文目录或者中文文件
                zip = new ZipFile(zipFile, Charset.forName("GBK"));
                Enumeration<? extends ZipEntry> entries = zip.entries();
                while (entries.hasMoreElements()) {
                    ZipEntry entry = (ZipEntry)entries.nextElement();
                    String zipEntryName = entry.getName();
                    // 获取压缩文件的inputstream
                    in = zip.getInputStream(entry);
                    String outPath = "";
                    if(isWindows){
                        outPath = (path + zipEntryName).replaceAll("\\*", "/");
                    }
                    if(isKylin){
                        outPath = (path + zipEntryName).replaceAll("/*", "/");
                    }

                    // 判断路径是否存在,不存在则创建文件路径
                    File file = new File(outPath.substring(0, outPath.lastIndexOf('/')));
                    if (!file.exists()) {
                        file.mkdirs();
                    }
                    // 判断文件全路径是否为文件夹,如果是上面已经上传,不需要解压
                    if (new File(outPath).isDirectory()) {
                        continue;
                    }
                    out = Files.newOutputStream(Paths.get(outPath));
                    byte[] buf = new byte[1024];
                    int len;
                    while ((len = in.read(buf)) > 0) {
                        out.write(buf,0,len);
                    }
                    in.close();
                    out.close();
                }
            } catch (Exception e) {
                e.printStackTrace();
            } finally {
                try {
                    if (zip != null) {
                        zip.close();
                    }
                    zipFile.delete();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        } else {
            if (is != null) {
                fileData.setContent(IoUtil.readBytes(is));
            }
        }
        return fileData;
    }

    /**
     * 下载视频文件
     *
     * @param fileId
     * @param name
     * @param pathString
     * @author Ly
     * @DATE 2021-01-13
     */
    @Override
    public void downloadVideoForView(Integer fileId, String name) {
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
        String userId = "admin";
        Integer isOpen = jwtUtil.getUserFromToken(request).getIsOpen();
        if(isOpen == 1){
            userId = jwtUtil.getUserFromToken(request).getAccount();
        }
        try {
            List<Integer> fileIdList = new ArrayList<>();
            fileIdList.add(fileId);
            // 根据文件id集合获取文件信息
            List<FileInfoDO> files = fileDao.selectFilesByIds(fileIdList,userId);
            // 取出来的文件对象只会有一个
            FileInfoDO fileData = files.get(0);
//            InputStream inputStream = mongoTemplateDao.getFileById(fileData.getGridfsid());
            File f = new File(fileData.getFilePath());
            FileInputStream is = null;
            try {
                is = new FileInputStream(f);
            } catch (FileNotFoundException e) {
                e.printStackTrace();
            }
            File middleFile = new File(ResourceUtils.getURL("").getPath());
            String pathStr = middleFile.getAbsolutePath();
            File videoFile = null;
            boolean isWindows = systemUtils.isWindows();
            boolean isKylin = systemUtils.isKylinOS();
            if(isWindows){
                videoFile = new File(pathStr + "\\video" + "\\" + fileData.getName() + ".mp4");
            }
            if(isKylin){
                videoFile = new File(pathStr + "/video" + "/" + fileData.getName() + ".mp4");
            }

          /*  File middleFile = new File(ResourceUtils.getURL("").getPath());
            String pathStr = middleFile.getAbsolutePath();
            pathStr = pathStr.replace("\\backend", "");
            pathStr = pathStr.replace("\\bin", "");
            File videoFile = new File(pathStr + "\\frontend\\nginx-1.18.0\\html\\static\\video" + "\\" + fileData.getName() + ".mp4");*/
            FileUtils.copyInputStreamToFile(is, videoFile);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
      * 使用wps可以后端打开文档
      *@author xupei
      *@date 2023/12/27 14:39
      *@param
      *@return void
    */
    public void openDocument(String filePath){
        String os = System.getProperty("os.name").toLowerCase();
        try{
            if(os.contains("win")){
                ProcessBuilder pd = new ProcessBuilder("cmd","/c","start",filePath);
                pd.start();
            }else {
                ProcessBuilder pd = new ProcessBuilder("xgd-open",filePath);
                pd.start();
            }
        }catch (IOException e){
            e.printStackTrace();
        }

    }
    /**
      * 转pdf验证
      *@author xupei
      *@date 2023/12/27 19:27
      *@param
      *@return boolean
    */



    public void setFileServer(String fileServer) {
        this.fileServer = fileServer;
    }

    public String getFileServer() {
        return fileServer;
    }
}