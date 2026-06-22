package com.hsfw.dbmodule.dao.sys;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

@Mapper
@Repository
public interface SystemLogDao {
    /**
     * @description 获取系统日志数据
     * @date 20201111
     * @author 徐佩
     * @return List<Map<String, Object>> 获取系统日志数据
     * */
    List<Map<String, Object>> getSystemLogInfo(@Param("startTime") String startTime, @Param("endTime")String endTime, @Param("name")String name,
                                               @Param("flag")String flag, @Param("startPage") int startPage, @Param("pageNum") int pageNum);
    /**
     * @description 删除系统日志距离当前日期三个月数据
     * @date 20201111
     * @author 徐佩
     * @return List<Map<String, Object>> 获取系统日志数据
     * */
    Integer delSystemLogInfo(@Param("dateTime")String dateTime);

    /**
     * @description 根据日期获取系统日志数据
     * @date 20201111
     * @author 徐佩
     * @return List<Map<String, Object>> 获取系统日志数据
     * */
    List<Map<String, Object>> getSystemLogByDate(@Param("dateTime")String dateTime);

    /**
     * @description 获取系统日志总数
     * @date 20201111
     * @author 徐佩
     * @return
     * */
    Integer getSystemLogInfoNum(@Param("startTime")String startTime, @Param("endTime")String endTime, @Param("name")String name, @Param("flag")String flag);
    /**
     * @description 插入系统日志数据
     * @date 20201111
     * @author 徐佩
     * @return
     * */
    Integer insertSystemLogInfo(@Param("account")String account, @Param("role")String role, @Param("type")String type);

    /**
     * 查询角色
     * @param account
     * @return
     */
    Map<String,Object> getRoleInfoByAccount(@Param("account")String account);

}
