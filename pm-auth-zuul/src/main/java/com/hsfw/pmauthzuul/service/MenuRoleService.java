package com.hsfw.pmauthzuul.service;

import org.apache.ibatis.annotations.Param;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Map;

public interface MenuRoleService {
    /**
     * 查询角色信息
     * 徐佩
     * 20201114
     * @param startPage
     * @param pageSize
     * @return
     */
    Map<String,Object> selectRoleInfo(@Param("startPage") int startPage, @Param("pageSize") int pageSize);

    /**
     * 新增角色、类型、权限表
     * @param flag
     * @param childrenId
     * @param name
     * @param compileOp
     * @param deleteOp
     * @param addOp
     * @param exportOp
     * @param controlOp
     * @param nodeOp
     * @param importOp
     * @return
     */
    Integer insertMenuRoleInfo(@RequestParam(value = "meunId") String meunId, @RequestParam(value = "flag") String flag, @RequestParam(value = "childrenId") String childrenId, @RequestParam(value = "createUser") String createUser,
                                @RequestParam(value = "name") String name,@Param("compileOp") String compileOp,
                                @Param("deleteOp") String deleteOp, @Param("addOp") String addOp, @Param("exportOp") String exportOp, @Param("controlOp") String controlOp, @Param("nodeOp") String nodeOp,
                                @Param("importOp") String importOp, @Param("copyOp") String copyOp);

    /**
     * 更新角色、类型、权限表
     * @param meunId
     * @param flag
     * @param childrenId
     * @param updateUser
     * @param id
     * @return
     */
    Integer updateMenuRoleInfo(@RequestParam(value = "meunId") String meunId, @RequestParam(value = "flag") String flag,
                           @RequestParam(value = "childrenId") String childrenId, @RequestParam(value = "updateUser") String updateUser,
                           @RequestParam(value = "id") String id, @RequestParam(value = "typeId") String typeId, @RequestParam(value = "name") String name,
                            @Param("compileOp") String compileOp, @Param("deleteOp") String deleteOp, @Param("addOp") String addOp,@Param("copyOp") String copyOp,
                           @Param("exportOp") String exportOp, @Param("controlOp") String controlOp, @Param("nodeOp") String nodeOp, @Param("importOp") String importOp);

    /**
     * 根据id删除菜单权限表
     * 徐佩
     * 20201114
     * @param menuId
     * @param atuId
     * @return
     */
    Integer delMenuRoleInfo(@Param("menuId") String menuId,@Param("atuId") String atuId,@Param("typeId") String typeId);

    /**
     * 验证角色已存在
     * @param name
     * @return
     */
    Integer selectUserTypeInfo(@Param("name") String name);

}
