package com.hsfw.pmbasicdata.service.impl;

import com.hsfw.dbmodule.dao.LoginDao;
import com.hsfw.pmbasicdata.service.DataManagementService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.ResourceUtils;

import java.io.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;

@Service
public class DataManagementServiceImpl implements DataManagementService {
    @Autowired
    LoginDao loginDao;
    /**
     * 获取数据库连接状态
     *@author 徐佩
     *@date 2022/6/9 16:38
     *@param
     *@return java.util.Map<java.lang.String,java.lang.Object>
    */
    @Override
    public Map<String, Object> getDataManagementInfo() {
        Map<String,Object> map = new HashMap<>();
        String url = "jdbc:mysql://127.0.0.1:3333/main?serverTimezone=GMT%2B8&useUnicode=true&characterEncoding=UTF-8&autoReconnect=true&useSSL=false&allowMultiQueries=true";
        String username="admin";
        String password="HsfwAdmin@0415";
        Connection conn = null;
        try {
            conn = DriverManager.getConnection(url,username,password);
            if(conn != null){
                map.put("data","已连接");
            }
        } catch (SQLException throwables) {
            throwables.printStackTrace();
            map.put("data","连接失败");
        }
        return map;
    }
    /**
     * 查询数据库版本
     *@author 徐佩
     *@date 2022/6/9 16:45
     *@param
     *@return java.util.Map<java.lang.String,java.lang.Object>
    */
    @Override
    public Map<String, Object> getDbVersion() {
        Map<String,Object> map = new HashMap<>();
        Integer version =  loginDao.getDbVersion();

        map.put("DbVersion",version);
        return map;
    }
    /**
     * 数据库备份
     *@author 徐佩
     *@date 2022/6/10 11:11
     *@param
     *@return java.util.Map<java.lang.String,java.lang.Object>
    */
    @Override
    public Map<String, Object> dbBackUp() throws Exception {
        Map<String,Object> map = new HashMap<>();
        long beginTime = System.currentTimeMillis();
        //查询mysql安装路径
        Map<String,Object> sqlMap = loginDao.getdatadir();

        File filepath = new File(ResourceUtils.getURL("").getPath());
        String pathStr = filepath.getAbsolutePath();
        String backPath = pathStr.substring(0,2)+"/back/";
        String backName = "backups.sql";
        String root = "admin";
        String pwd = "HsfwAdmin@0415";
        String dbName = "main";
        String pathSql = backPath+backName;
        File fileSql = new File(pathSql);
        File back = new File(backPath);

        if (!back.exists()){
            back.mkdir();
        }
        //创建备份sql文件
        if (!fileSql.exists()){
            fileSql.createNewFile();
        }

        //拼装数据库备份sql
        StringBuffer sb = new StringBuffer();
        String mysqlPath = sqlMap.get("Value").toString().replace("data","bin");
        sb.append("mysqldump");
        sb.append(" -h127.0.0.1");
        sb.append(" -u"+root);
        sb.append(" -p"+pwd);
        sb.append(" -P3333");
        sb.append(" "+dbName+" >");
        sb.append(pathSql);
        String dbPath = mysqlPath + sb.toString();
        System.out.println("cmd命令为："+ dbPath);
        Runtime runtime = Runtime.getRuntime();
        System.out.println("开始备份："+dbName);

        Process process = runtime.exec("cmd /c"+dbPath);
        int processComplete = process.waitFor();
        if (processComplete == 0) {
            map.put("data","备份成功");
        } else {
            throw new RuntimeException("备份失败");
        }
        long endTime = System.currentTimeMillis();
        System.out.println("==消耗时间=="+(endTime-beginTime)+"ms");
        return map;
    }

    /**
     * 数据库恢复数据
     *@author 徐佩
     *@date 2022/6/10 11:10
     *@param
     */
    @Override
    public Map<String, Object> dbRestore() throws Exception {
        Map<String,Object> map = new HashMap<>();
        //查询mysql安装路径
        Map<String,Object> sqlMap = loginDao.getdatadir();

        File filepath = new File(ResourceUtils.getURL("").getPath());
        String pathStr = filepath.getAbsolutePath();
        String backPath = pathStr.substring(0,2)+"/back/";
        String backName = "backups.sql";
        String root = "admin";
        String pwd = "HsfwAdmin@0415";
        String dbName = "main";
        String filePath = backPath+backName;
        StringBuilder sb = new StringBuilder();
        sb.append("mysql");
        sb.append(" -h127.0.0.1");
        sb.append(" -P3333");
        sb.append(" -u"+root);
        sb.append(" -p"+pwd);
        sb.append(" "+dbName+" <");
        sb.append(filePath);
        sb.append(" --default-character-set=utf8");
        String mysqlPath = sqlMap.get("Value").toString().replace("data","bin");
        String dbPath = mysqlPath + sb.toString();

        System.out.println("cmd命令为："+dbPath);
        Runtime runtime = Runtime.getRuntime();
        System.out.println("开始还原数据");
        try {
            Process process = runtime.exec("cmd /c"+dbPath);
			//等待操作
            int processComplete = process.waitFor();
            if (processComplete == 0) {
                map.put("data","恢复成功");
            } else {
                throw new RuntimeException("还原数据库失败.");
            }
            InputStream is = process.getInputStream();
            BufferedReader bf = new BufferedReader(new InputStreamReader(is,"utf8"));
            String line = null;
            while ((line=bf.readLine())!=null){
                System.out.println(line);
            }
            is.close();
            bf.close();
        } catch (IOException e) {
            e.printStackTrace();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("还原成功！");
        return map;
    }
}