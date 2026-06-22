package com.hsfw.dbmodule.dao.sys;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Mapper
public interface UserDao {

    /**
     * 查询账户表
     * 20201112
     * 徐佩
     * @param startPage
     * @param pageNum
     * @return
     */
    List<Map<String,Object>> selectUserDaoInfo(@Param("startPage") int startPage, @Param("pageNum") int pageNum);
    /**
     * 查询账户角色
     * 20201112
     * 徐佩
     * @return
     */
    List<Map<String,Object>> selectUserTypeInfo();

    /**
     * 查询账户表count
     * 20201112
     * 徐佩
     * @return
     */
    Integer selectUserDaoCount();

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
     * @param createUser
     * @param remark
     * @param flag
     * @return
     */
    Integer insertUserDaoInfo(@Param("userName") String userName,@Param("account") String account,
                              @Param("pwd") String pwd, @Param("createUser") String createUser,
                              @Param("remark") String remark, @Param("flag") String flag,
                              @Param("roleId") String roleId, @Param("sign") String sign,@Param("domainProficiency") String domainProficiency,@Param("type") String type);

    /**
     * 更新账户
     * 20201112
     * 徐佩
     * @param userName
     * @param account
     * @param type
     * @param updateUser
     * @param remark
     * @param flag
     * @param id
     * @return
     */
    Integer updateUserDaoInfo (@Param("userName") String userName,@Param("account") String account,
                               @Param("type") String type,@Param("updateUser") String updateUser,
                               @Param("remark") String remark, @Param("flag") String flag,
                               @Param("id") String id,@Param("roleId") String roleId, @Param("sign") String sign,@Param("domainProficiency") String domainProficiency);

    /**
     * 查询账号是否存在
     * @param account
     * @return
     */
    Integer selectUserByAccount(@Param("account") String account);


    /**
     * 修改密码
     * @param id
     * @param pwd
     * @return
     */
    Integer updateUserPassWord(@Param("id")String id,@Param("pwd")String pwd);

    /**
     * 查询用户密码
     * @param id
     * @return
     */
    HashMap<String,Object> selectPassWordById(@Param("id")String id);

    /**
     * 根据id查询用户信息
     * @param id
     * @return
     */
    HashMap<String,Object> selectUserDaoInfoById(@Param("id")Integer id);
}
