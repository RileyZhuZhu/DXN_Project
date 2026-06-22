package com.hsfw.pmauthzuul.service.impl;

import com.hsfw.dbmodule.dao.sys.UserDao;
import com.hsfw.dbmodule.utils.JWTUtil;
import com.hsfw.pmauthzuul.service.UserService;
import com.hsfw.pmauthzuul.util.MD5Util;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import javax.servlet.http.HttpServletRequest;
import java.util.HashMap;
import java.util.Map;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    UserDao UserDao;
    @Autowired
    JWTUtil jwtUtil;

    /**
     * 分页查询所有信息
     * 徐佩
     * 20201113
     * 
     * @param startPage
     * @param pagesize
     * @return
     */
    @Override
    public Map<String, Object> selectUserDaoInfo(int startPage, int pagesize) {
        Map<String, Object> res = new HashMap<>();
        res.put("info", UserDao.selectUserDaoInfo((startPage - 1) * pagesize, pagesize));
        res.put("num", UserDao.selectUserDaoCount());
        res.put("type", UserDao.selectUserTypeInfo());
        return res;
    }

    /**
     * 根据主键删除账号表
     * 徐佩
     * 20201113
     * 
     * @param id
     * @return
     */
    @Override
    public Integer delUserDaoInfo(String id) {
        int num = UserDao.delUserDaoInfo(id);
        return num;
    }

    /**
     * 新增账户表
     * 徐佩
     * 20201113
     * 
     * @param userName
     * @param account
     * @param type
     * @param pwd
     * @param createUser
     * @param remark
     * @param flag
     * @return
     */
    @Override
    public Integer insertUserDaoInfo(String userName, String account, String pwd, String remark, String flag,
            String roleId, String sign, String domainProficiency) {
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes())
                .getRequest();
        // Integer createUser = jwtUtil.getUserFromToken(request).getId();
        Integer createUser = 1;
        // modify By Ly
        // 2020-12-02 新增账户时对密码加密
        pwd = MD5Util.string2MD5(pwd);
        String type = "5".equals(roleId) ? "5" : null;
        int num = UserDao.insertUserDaoInfo(userName, account, pwd, String.valueOf(createUser), remark, flag, roleId,
                sign, domainProficiency, type);
        return num;
    }

    /**
     * 修改
     * 徐佩
     * 20201113
     * 
     * @param userName
     * @param account
     * @param type
     * @param remark
     * @param flag
     * @param id
     * @return
     */
    @Override
    public Integer updateUserDaoInfo(String userName, String account, String type, String remark, String flag,
            String id, String roleId, String sign, String domainProficiency) {
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes())
                .getRequest();
        Integer updateUser = jwtUtil.getUserFromToken(request).getId();
        int num = UserDao.updateUserDaoInfo(userName, account, type, String.valueOf(updateUser), remark, flag, id,
                roleId, sign, domainProficiency);
        return num;
    }

    @Override
    public Integer selectUserByAccount(String account) {
        return UserDao.selectUserByAccount(account);
    }

    /**
     * 修改密码
     * 
     * @author Ly
     * @DATE 2020-12-02
     * @param id
     * @param pwd
     * @return
     */
    @Override
    public Integer updateUserPassWord(String id, String pwd) {
        pwd = MD5Util.string2MD5(pwd);
        int num = UserDao.updateUserPassWord(id, pwd);
        return num;
    }

    /**
     * 验证密码
     * 
     * @author Ly
     * @DATE 2020-12-02
     * @param id
     * @param origPwd
     * @return
     */
    @Override
    public Boolean verifyOrigPwd(String id, String origPwd) {
        origPwd = MD5Util.string2MD5(origPwd);
        HashMap<String, Object> map = UserDao.selectPassWordById(id);
        Boolean result = false;
        if (map != null) {
            if (map.get("pwd") != null && origPwd.equals(map.get("pwd"))) {
                result = true;
            }
        }
        return result;
    }

}
