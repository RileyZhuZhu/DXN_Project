package com.hsfw.pmauthzuul.service.impl;

import com.hsfw.dbmodule.dao.sys.MenuRoleDao;
import com.hsfw.pmauthzuul.service.MenuRoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.interceptor.TransactionAspectSupport;

import java.util.HashMap;
import java.util.Map;

@Service
public class MenuRoleServiceImpl implements MenuRoleService {

    @Autowired
    MenuRoleDao menuRoleDao;

    /**
     * 查询角色信息
     * @param startPage
     * @param pageSize
     * @return
     */
    @Override
    public Map<String, Object> selectRoleInfo(int startPage, int pageSize) {
        Map<String, Object> res = new HashMap<>();
        res.put("info", menuRoleDao.selectRoleInfo((startPage-1)*pageSize, pageSize));
        res.put("num",menuRoleDao.selectRoleCount());
        return res;
    }

    /**
     * 新增角色
     * @param meunId
     * @param flag
     * @param childredId
     * @param createUser
     * @return
     */
    @Override
    @Transactional
    public Integer insertMenuRoleInfo( String meunId,String flag,String childrenId,String createUser,
                                      String name,String compileOp, String copyOp,
                                      String deleteOp,String addOp,String exportOp,String controlOp,String nodeOp,
                                     String importOp) {
        int resultCount = 0;
        try{
            int num = menuRoleDao.insertRoleInfo(meunId, flag, childrenId, createUser);
            int typeCount = menuRoleDao.insertUserTypeInfo(name,createUser);
            int menuCount = 0;
            if (num > 0) {
                Map<String,Object> map = menuRoleDao.selectRoleId(meunId, flag, childrenId, createUser);
                menuCount = menuRoleDao.insertMenuInfo(map.get("id").toString(),childrenId,compileOp,deleteOp,addOp,exportOp,controlOp,nodeOp,importOp,copyOp,createUser);
            }
            if(num > 0 && typeCount > 0 && menuCount > 0){
                resultCount = 1;
            }
        }catch (Exception e){
            TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
            e.printStackTrace();
        }
        return resultCount;
    }

    /**
     * 修改角色
     * @param meunId
     * @param flag
     * @param childredId
     * @param updateUser
     * @param id
     * @return
     */
    @Override
    @Transactional
    public Integer updateMenuRoleInfo(String meunId,String flag,String childrenId,String updateUser,String id,
                                  String typeId,String name,String compileOp,String deleteOp,String copyOp,
                                  String addOp,String exportOp,String controlOp,String nodeOp,String importOp) {
        int resultCount = 0;
        try {
            int num = menuRoleDao.updateRoleInfo(meunId, flag, childrenId, updateUser, id);
            int typeCount = menuRoleDao.updateUserTypeInfo(name, updateUser, typeId);
            int munuCount = menuRoleDao.updateMenuInfo(id, childrenId, compileOp, deleteOp, addOp, exportOp, controlOp, nodeOp, importOp, updateUser,copyOp, meunId);

            if (num > 0 && typeCount > 0 && munuCount > 0) {
                resultCount = 1;
            }
        }catch (Exception e){
            TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
            e.printStackTrace();
        }
        return resultCount;
    }

    /**
     * 删除菜单
     * @param menuId
     * @param atuId
     * @return
     */
    @Override
    @Transactional
    public Integer delMenuRoleInfo(String menuId,String atuId,String typeId) {
        int resultCount = 0;
        try{
            int num = menuRoleDao.delAuthorityInfo(atuId);
            int count = menuRoleDao.delMenuInfo(menuId);
            int typeCount = menuRoleDao.deleteUserTypeInfo(typeId);
            if(num > 0 && count > 0 && typeCount >0){
                resultCount = 1;
            }
        }catch (Exception e){
            TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
            e.printStackTrace();
        }
        return resultCount;
    }

    /**
     * 查询是否已存在角色
     * @param name
     * @return
     */
    @Override
    public Integer selectUserTypeInfo(String name) {
        return menuRoleDao.selectUserTypeInfo(name);
    }
}
