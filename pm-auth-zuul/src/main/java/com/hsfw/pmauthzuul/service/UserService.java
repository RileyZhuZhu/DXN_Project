package com.hsfw.pmauthzuul.service;

import org.apache.ibatis.annotations.Param;
import java.util.Map;

public interface UserService {
    /**
     * 查询账户表
     * 20201112
     * 徐佩
     * @param startPage
     * @param pagesize
     * @return
     */
    Map<String,Object> selectUserDaoInfo(@Param("startPage") int startPage, @Param("pagesize") int pagesize);


    /**
     * 根据id删除账户信息
     * 20201112
     * 徐佩
     * @param id
     * @return
     */
    Integer delUserDaoInfo(@Param("id") String id);

    /**
     * 新增账户信息
     * 20201112
     *  徐佩
     * @param userName
     * @param account
     * @param pwd
     * @param remark
     * @param flag
     * @return
     */
    Integer insertUserDaoInfo(@Param("userName") String userName,@Param("account") String account,
                              @Param("pwd") String pwd,@Param("remark") String remark, @Param("flag") String flag,
                              @Param("roleId") String roleId,@Param("sign") String sign,@Param("domainProficiency") String domainProficiency);

    /**
     * 更新账户
     * 20201112
     * 徐佩
     * @param userName
     * @param account
     * @param type
     * @param pwd
     * @param remark
     * @param flag
     * @param id
     * @return
     */
    Integer updateUserDaoInfo (@Param("userName") String userName,@Param("account") String account,
                               @Param("type") String type, @Param("remark") String remark, @Param("flag") String flag,
                               @Param("id") String id,@Param("roleId") String roleId,@Param("sign") String sign,@Param("domainProficiency") String domainProficiency);

    Integer selectUserByAccount(@Param("account") String account);

    Integer updateUserPassWord(String id,String pwd);

    Boolean verifyOrigPwd(String id,String origPwd);
}
