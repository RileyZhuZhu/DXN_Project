 package com.hsfw.pmbasicdata.service;

import java.util.Map;

public interface ApplyPrivateDateService {
    /**
     *申请私有转公有
     *@author 徐佩
     *@date 2022/3/24 9:40
     *@param
     *@return java.lang.Boolean
    */
    Boolean insertApplyData(String requset);
    /**
     * 更新私有转公有
     *@author 徐佩
     *@date 2022/3/24 9:41
     *@param
     *@return java.lang.Boolean
    */
    Boolean updateApplyData(String requset);
    /**
     * 撤销申请
     *@author 徐佩
     *@date 2022/3/24 9:41
     *@param
     *@return java.lang.Boolean
    */
    Boolean cancelApplyData(String requset);
    /**
     * 同意申请
     *@author 徐佩
     *@date 2022/3/24 9:42
     *@param
     *@return java.lang.String
    */
    Boolean acceptApplyData(String requset);
    /**
     * 拒绝申请
     *@author 徐佩
     *@date 2022/3/24 9:42
     *@param
     *@return java.lang.String
    */
    Boolean refuseApplyData(String requset);

    /**
     * 查询公有数据申请
     *@author 徐佩
     *@date 2022/3/24 9:42
     *@param
     *@return java.lang.String
     */
    Map<String,Object> getApplyDataInfo(String requset);
}
