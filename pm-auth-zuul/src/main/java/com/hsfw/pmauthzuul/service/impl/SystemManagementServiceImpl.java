package com.hsfw.pmauthzuul.service.impl;

import com.hsfw.dbmodule.dao.sys.SystemLogDao;
import com.hsfw.pmauthzuul.service.SystemManagementService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import freemarker.template.Configuration;
import freemarker.template.Template;
import java.io.*;
import java.text.SimpleDateFormat;
import java.util.*;

@Service
public class SystemManagementServiceImpl implements SystemManagementService {

    @Autowired
    SystemLogDao SystemLogDao;

    private static final Logger logger =LoggerFactory.getLogger(SystemManagementServiceImpl.class);

    private static Configuration configuration;
    static {
        configuration = new Configuration(Configuration.VERSION_2_3_23);
        configuration.setDefaultEncoding("UTF-8");
        try {
            //这里注意的是利用ExportWordFileService的类加载器动态获得模板文件的位置
            /*final String templateFolder = ExportWordFileService.class.getClassLoader().getResource("ftl").getPath();
            configuration.setDirectoryForTemplateLoading(new File(templateFolder));*/
            /*打jar包，必须采用这个方式，才能获取到模板文件*/
            configuration.setClassForTemplateLoading(SystemManagementServiceImpl.class, "/");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * 根据条件获取系统日志表
     * @param
     * @param
     * @return
     */
    @Override
    public Map<String, Object> getSystemManagementInfo(String startTime,String endTime,String name,String flag,Integer startPage, Integer pageSize) {
        Map<String, Object> res = new HashMap<>();
        res.put("info", SystemLogDao.getSystemLogInfo(startTime,endTime,name,flag,(startPage-1)*pageSize, pageSize));
        res.put("num",SystemLogDao.getSystemLogInfoNum(startTime,endTime,name,flag));
        return res;
    }

    /**
     * 插入系统日子表
     * 徐佩
     * 20201111
     * @param account
     * @param role
     * @param type
     * @return
     */
    @Override
    public Integer insertSystemLogInfo(String account, String role, String type) {
        return SystemLogDao.insertSystemLogInfo(account,role,type);
    }

    /**
     * 每三个月执行一次同步备份，并删除与当前时间相差3个月的数据库表
     * @param
     * @param
     * @return
     */
    @Scheduled( cron = "0 0 0 1 1/3 ?")
//    @Scheduled( cron = "0/5 * * * * *")
    public void delSystemLogInfo() {
        BufferedInputStream fin = null;
        Writer w =null;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
        String date = simpleDateFormat.format(new Date());
        //服务器绝对路径
        String path = new File("").getAbsolutePath();
        String num = date.replaceAll("-","").replaceAll(":","").replaceAll(" ","");
        try {
            Template freemarkerTemplate = configuration.getTemplate("systemLog.ftl");
            File file = new File(path+"系统日志"+ num +".xls");
            Map<String, Object> dataMap = new HashMap<>();
            String dateTime = this.getMonth();
            List<Map<String, Object>> list = SystemLogDao.getSystemLogByDate(dateTime);
            dataMap.put("list",list);
            dataMap.put("size",list.size());
            w = new OutputStreamWriter(new FileOutputStream(file), "UTF-8");
            freemarkerTemplate.process(dataMap, w);
            fin = new BufferedInputStream(new FileInputStream(file));
            // 删除临时文件
//           file.deleteOnExit();
            logger.info("delSystemLogInfo--------------->" +path);
           //备份成功删除当前日期前三个月信息
            SystemLogDao.delSystemLogInfo(dateTime);
        }catch (Exception e){
            e.printStackTrace();
        }finally {
            if(w != null){
                try {
                    w.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    /**
     * 获取当前日期，并计算小于当前日期三个月的日期
     * xupei
     *
     * 20201111
     * @return
     */
    private String getMonth(){
        String dateTime = "";
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        Calendar calendar = Calendar.getInstance();
        try {
            calendar.setTime(new Date());
            //当前月份减3
            calendar.add(Calendar.MONTH, -3);
            dateTime = simpleDateFormat.format(calendar.getTime());
        }catch (Exception e){
            e.printStackTrace();
        }
        return dateTime;
    }
}
