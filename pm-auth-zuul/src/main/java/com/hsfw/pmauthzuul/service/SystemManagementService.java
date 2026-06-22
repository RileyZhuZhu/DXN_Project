package com.hsfw.pmauthzuul.service;


import java.text.ParseException;
import java.util.Date;
import java.util.Map;

public interface SystemManagementService {

    /**
     * @description 查询系统日志信息
     * @date 20201111
     * @author 徐佩
     * @return 格式为List<HashMap<String, String>>的系统日志数据
     * */
    Map<String,Object> getSystemManagementInfo(String startTime, String endTime, String name, String flag, Integer startPage, Integer pageSize);

    /**
     * @description 插入系统日志数据
     * @date 20201111
     * @author 徐佩
     * @return
     * */
    Integer insertSystemLogInfo(String account, String role, String type);
}
