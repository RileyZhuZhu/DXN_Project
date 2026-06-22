package com.hsfw.dbmodule.dao;

import com.hsfw.dbmodule.entity.UserDetail;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

/**
 * Created by RAZR on 18:55 2018/11/29.
 */
@Mapper
@Repository
public interface LoginDao {

    //通过用户账户获取用户信息(查询冻结与删除状态的信息)
    public List<UserDetail> findUserByAccountAllStatus(@Param("userAccount") String userAccount);
    //新增用户信息
    public int saveUserInfo(UserDetail userDetail);
    //更新用户信息
    public int updateUserInfo(UserDetail userDetail);
    /**
     * @author 邓康欣
     * @date 20200902
     * @description 获取数据库中的版本号 
     * */
    Integer getDbVersion();
    /**
      * 查询mysql安装路径
      *@author xupei
      *@date 2024/8/26 17:47
      *@param
      *@return java.util.Map<java.lang.String,java.lang.Object>
    */
    Map<String,Object> getdatadir();
}
