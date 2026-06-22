package com.hsfw.wqzf.service;

import java.util.List;
import java.util.Map;
import javax.servlet.http.HttpServletResponse;
import com.hsfw.dbmodule.vo.wqzf.ConditionVo;

/**
 * @title 数据库服务接口
 * @description 提供数据库查询和导出相关的业务逻辑操作
 * @author huangyy
 * @date 2026年1月23日
 * @version 1.0
 */
public interface DbService {
    /**
     * 搜索数据库
     * 
     * @param vo 搜索条件对象，包含查询参数和分页信息
     * @return 包含搜索结果数据和总数的Map
     */
    Map<String, Object> searchDb(ConditionVo vo);

    /**
     * 导出数据到Word文档
     * 
     * @param vo 搜索条件对象，包含查询参数
     * @param response HTTP响应对象，用于输出Word文件流
     * @throws Exception 处理异常
     */
    void exportToWord(ConditionVo vo, HttpServletResponse response) throws Exception;

    /**
     * 导出数据到数据库备份
     * 
     * @param vo 搜索条件对象，包含查询参数
     * @param response HTTP响应对象，用于输出备份文件流
     * @throws Exception 处理异常
     */
    void exportToDb(ConditionVo vo, HttpServletResponse response) throws Exception;

    List<Object> serchDbAll(ConditionVo vo);

    /**
     * 删除数据库数据
     * 
     * @param vo 搜索条件对象，包含查询参数
     * @return 删除的记录数
     */
    void delDb(ConditionVo vo);
}
