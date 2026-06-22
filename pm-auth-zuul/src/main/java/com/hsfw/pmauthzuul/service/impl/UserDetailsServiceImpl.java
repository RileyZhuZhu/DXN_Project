package com.hsfw.pmauthzuul.service.impl;

import com.hsfw.dbmodule.customer.CustomerDao;
import com.hsfw.dbmodule.dao.LoginDao;
import com.hsfw.dbmodule.dao.base.RoleDao;
import com.hsfw.dbmodule.entity.Role;
import com.hsfw.dbmodule.entity.UserDetail;
import com.hsfw.dbmodule.entityext.base.RoleExt;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;
import java.util.logging.Handler;

/**
 * Created by RAZR on 16:18 2019/3/22.
 */
@Component(value = "UserDetailsServicelmpl")
public class UserDetailsServiceImpl implements UserDetailsService {
    @Autowired
    LoginDao loginDao;
    @Autowired
    CustomerDao coustomerDao;
    @Autowired
    RoleDao roleDao;


    @Override
    public UserDetails loadUserByUsername(String username) {

        List<UserDetail> userDetail = loginDao.findUserByAccountAllStatus(username);
        List<UserDetail> userDetails = null;
        try {
            userDetails = coustomerDao.customerFindUserByAccountAllStatus(username);
        }catch (Exception e){
            e.printStackTrace();
        }
        UserDetail userInfo = null;

        if (userDetail.size() == 0 && userDetails.size() == 0) {
            throw new UsernameNotFoundException(String.format("%s账户不存在", username));
        }
        //资源管理平台，如果2个库都有以资源管理平台为准
        if(userDetail.size() !=0){
            userInfo = userDetail.get(0);
            Role role=new Role(String.valueOf(userDetail.get(0).getType()));
            RoleExt roleMap = roleDao.selectRoleByUserId(username);
            role.setId(roleMap.getId());
            role.setRoleName(roleMap.getRoleName());
            userInfo.setRole(role);
            userInfo.setAccountType("0");
            return userInfo;
        }

        //未来指挥官
        if(userDetails.size() !=0 && userDetails !=null){
            userInfo =userDetails.get(0);
            //未来指挥官默认权限都是普通用户
            Role role=new Role(String.valueOf(4));
            userInfo.setRole(role);
            userInfo.setAccountType("1");
            return userInfo;
        }
        return null;
    }
}