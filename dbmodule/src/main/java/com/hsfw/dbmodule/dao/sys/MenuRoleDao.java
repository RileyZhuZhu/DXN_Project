package com.hsfw.dbmodule.dao.sys;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;
import java.util.Map;

@Mapper
public interface MenuRoleDao {
    /**
     * 查询角色信息
     * 徐佩
     * 20201114
     * @param startPage
     * @param pagesize
     * @return
     */
    List<Map<String,Object>> selectRoleInfo(@Param("startPage") int startPage, @Param("pagesize") int pagesize);

    /**
     * 查询角色总数
     * 徐佩
     * 20201114
     * @return
     */
    Integer selectRoleCount();

    /**
     * 新增角色表
     * 徐佩
     * 20201114
     * @param meunId
     * @param flag
     * @param childrenId
     * @param createUser
     * @return
     */
    Integer insertRoleInfo(@Param("meunId") String meunId, @Param("flag") String flag, @Param("childrenId") String childrenId,
                           @Param("createUser") String createUser);

    /**
     * 获取新增角色id
     * @param meunId
     * @param flag
     * @param childrenId
     * @param createUser
     * @return
     */
    Map<String,Object> selectRoleId(@Param("meunId") String meunId, @Param("flag") String flag, @Param("childrenId") String childrenId,
                        @Param("createUser") String createUser);

    /**
     * 更新角色表
     * @param meunId
     * @param flag
     * @param childrenId
     * @param updateUser
     * @param id
     * @return
     */
    Integer updateRoleInfo(@Param("meunId") String meunId, @Param("flag") String flag, @Param("childrenId") String childrenId,
                           @Param("updateUser") String updateUser, @Param("id") String id);

    /**
     * 新增角色类型
     * 徐佩
     * 20201114
     * @param name
     * @param createUser
     * @return
     */
    Integer insertUserTypeInfo(@Param("name") String name,  @Param("createUser") String createUser);

    /**
     * 新增菜单权限表
     * 徐佩
     * 20201114
     * @param authId
     * @param childrenId
     * @param compileOp
     * @param deleteOp
     * @param addOp
     * @param exportOp
     * @param controlOp
     * @param nodeOp
     * @param importOp
     * @param createUser
     * @return
     */
    Integer insertMenuInfo(@Param("authId") String authId, @Param("childrenId") String childrenId, @Param("compileOp") String compileOp,
                           @Param("deleteOp") String deleteOp, @Param("addOp") String addOp, @Param("exportOp") String exportOp,
                           @Param("controlOp") String controlOp,  @Param("nodeOp") String nodeOp,  @Param("importOp") String importOp,
                           @Param("createUser") String createUser, @Param("copyOp") String copyOp);

    /**
     * 修改菜单权限表
     * 徐佩
     * 2021114
     * @param authId
     * @param childrenId
     * @param compileOp
     * @param deleteOp
     * @param addOp
     * @param exportOp
     * @param controlOp
     * @param nodeOp
     * @param importOp
     * @param updateUser
     * @param meunId
     * @return
     */
    Integer updateMenuInfo(@Param("authId") String authId, @Param("childrenId") String childrenId, @Param("compileOp") String compileOp,
                           @Param("deleteOp") String deleteOp, @Param("addOp") String addOp, @Param("exportOp") String exportOp,
                           @Param("controlOp") String controlOp,  @Param("nodeOp") String nodeOp,  @Param("importOp") String importOp,
                           @Param("updateUser") String updateUser, @Param("meunId") String meunId, @Param("copyOp") String copyOp);

    /**
     * 根据id删除菜单权限表
     * 徐佩
     * 20201114
     * @param id
     * @return
     */
    Integer delMenuInfo(@Param("id") String id);

    /**
     * 根据id删除角色表
     * 徐佩
     * 20201114
     * @param id
     * @return
     */
    Integer delAuthorityInfo(@Param("id") String id);

    /**
     * 修改类型
     * @param id
     * @return
     */
    Integer updateUserTypeInfo(@Param("name") String name,  @Param("updateUser") String updateUser, @Param("id") String id);

    /**
     * 是否已存在角色
     * @param name
     * @return
     */
    Integer selectUserTypeInfo(@Param("name") String name);

    /**
     * 删除角色信息
     * @param typeId
     * @return
     */
    Integer deleteUserTypeInfo(@Param("typeId") String typeId);
}
