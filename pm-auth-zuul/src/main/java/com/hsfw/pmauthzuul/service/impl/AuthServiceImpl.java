package com.hsfw.pmauthzuul.service.impl;

import com.hsfw.dbmodule.customer.CustomerDao;
import com.hsfw.dbmodule.dao.LoginDao;
import com.hsfw.dbmodule.dao.base.RoleDao;
import com.hsfw.dbmodule.dao.sys.SystemLogDao;
import com.hsfw.dbmodule.dao.sys.SystemPrivateConfigureDao;
import com.hsfw.dbmodule.entity.Role;
import com.hsfw.dbmodule.entity.UserDetail;
import com.hsfw.dbmodule.entity.UserToken;
import com.hsfw.dbmodule.entity.sys.SystemPrivateConfigure;
import com.hsfw.dbmodule.entityext.base.RoleExt;
import com.hsfw.dbmodule.utils.BaseResponse;
import com.hsfw.dbmodule.utils.JWTUtil;
import com.hsfw.dbmodule.utils.ResponseCode;
import com.hsfw.pmauthzuul.exception.CustomException;
import com.hsfw.pmauthzuul.service.AuthService;
import com.hsfw.pmauthzuul.util.LoginFailCacheManager;
import com.hsfw.pmauthzuul.util.TokenActivityManager;
import com.hsfw.pmauthzuul.util.TokenBlacklistManager;
import com.hsfw.pmauthzuul.util.WindowNumber;
import org.jasypt.encryption.StringEncryptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import javax.servlet.http.HttpServletRequest;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/**
 * Created by RAZR on 16:26 2019/3/22.
 */
@Service
public class AuthServiceImpl implements AuthService {
    private final AuthenticationManager authenticationManager;
    private final UserDetailsService userDetailsService;
    private final JWTUtil jwtUtil;
    private final LoginDao loginDao;
    private final RoleDao roleDao;
    private final SystemLogDao systemLogDao;
    private final CustomerDao customerDao;
    private final SystemPrivateConfigureDao systemPrivateConfigureDao;

    @Autowired
    StringEncryptor encryptor;
    @Autowired
    WindowNumber windowNumber;
    @Autowired
    LoginFailCacheManager loginFailCacheManager;
    @Autowired
    TokenBlacklistManager tokenBlacklistManager;
    @Autowired
    TokenActivityManager tokenActivityManager;

    private String tokenHead;

    private String dbVersionOfYml;
    private String startDate;
    private String endDate;
    private String mCode;

    @Autowired
    public AuthServiceImpl(AuthenticationManager authenticationManager,
                           @Qualifier("UserDetailsServicelmpl") UserDetailsServiceImpl userDetailsService,
                           JWTUtil jwtUtil, LoginDao loginDao, RoleDao roleDao, SystemLogDao systemLogDao,
                           CustomerDao customerDao,SystemPrivateConfigureDao systemPrivateConfigureDao) {
        this.authenticationManager = authenticationManager;
        this.userDetailsService = userDetailsService;
        this.jwtUtil = jwtUtil;
        this.loginDao = loginDao;
        this.roleDao = roleDao;
        this.systemLogDao = systemLogDao;
        this.customerDao = customerDao;
        this.systemPrivateConfigureDao = systemPrivateConfigureDao;
    }

    @Override
    public UserToken login(String account, String password) {
        if (loginFailCacheManager.isAccountLocked(account)) {
            long remainingHours = loginFailCacheManager.getRemainingLockTime(account);
            throw new CustomException(BaseResponse.buildResponse()
                    .setCode(ResponseCode.LOGIN_ERROR)
                    .setMessage("该登录用户已被禁用,请" + remainingHours + "小时后再试").build());
        }
        
        UserDetail userInfo;
        Role role;
        try {
            //用户验证
            final Authentication authentication = authenticate(account, password);
             //存储认证信息
            SecurityContextHolder.getContext().setAuthentication(authentication);
            //生成token
            final UserDetail ud = (UserDetail) authentication.getPrincipal();
                    //查询是否开启私有化 0-不开启，1-开启
//        SystemPrivateConfigure systemPrivateConfigure = systemPrivateConfigureDao.selectSystemPrivateConfigure();
            ud.setIsOpen(0);

            final String token = jwtUtil.generateAccessToken(ud);
             //存储token
            jwtUtil.putToken(account, token);
             //需要查询角色
            RoleExt roleExt= roleDao.selectRoleByUserId(account);
            if(roleExt !=null){
                systemLogDao.insertSystemLogInfo(account,roleExt.getRoleName(),"登录");
            }
            
            loginFailCacheManager.clearLoginFail(account);
            tokenActivityManager.updateLastActivity(account);
            
            return new UserToken(token, ud);
        } catch (CustomException e) {
            loginFailCacheManager.recordLoginFail(account);
            int failCount = loginFailCacheManager.getFailCount(account);
            if (failCount >= 5) {
                throw new CustomException(BaseResponse.buildResponse()
                        .setCode(ResponseCode.LOGIN_ERROR)
                        .setMessage("登录失败次数过多,该账号已被禁用24小时").build());
            }
            throw e;
        }
    }

    @Override
    public UserDetail register(UserDetail userDetail) {
        final String account = userDetail.getAccount();
        UserDetail userInfo;
        if (loginDao.findUserByAccountAllStatus(account).size() != 0) {
            throw new CustomException(BaseResponse.buildResponse().setCode(ResponseCode.BAD_REQUEST, "用户账户已存在").build());
        }
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        final String rawPassword = userDetail.getPassword();
        userDetail.setPwd(encoder.encode(rawPassword));
        loginDao.saveUserInfo(userDetail);
        userInfo = loginDao.findUserByAccountAllStatus(userDetail.getAccount()).get(0);
        String roleId = String.valueOf(userDetail.getRole().getRoleCode());
        //权限信息表暂未补充
//        Role role = loginDao.findRoleByRoleId(roleId);
//        userInfo.setRole(role);
//        loginDao.saveUserRoleLink(String.valueOf(userInfo.getId()), roleId, userInfo.getRole().getRoleCode());

        return userDetail;
    }

    @Override
    public UserDetail updateUserInfo(UserDetail userDetail) {
        final String account = userDetail.getAccount();
        if (loginDao.findUserByAccountAllStatus(account).size() == 0) {
            throw new CustomException(BaseResponse.buildResponse().setCode(ResponseCode.BAD_REQUEST, "用户不存在").build());
        }
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        final String rawPassword = userDetail.getPassword();
        userDetail.setPwd(encoder.encode(rawPassword));
        loginDao.updateUserInfo(userDetail);
        //权限信息未创建
//        if (userDetail.getRole() != null) {
//            String roleId = String.valueOf(userDetail.getRole().getId());
//            Role role = loginDao.findRoleByRoleId(roleId);
//            userDetail.setRole(role);
//            loginDao.saveUserRoleLink(String.valueOf(userDetail.getId()), roleId, userDetail.getRole().getRoleCode());
//        }
        return userDetail;
    }

    @Override
    public void logout(HttpServletRequest request) {
        String account=jwtUtil.getUserFromToken(request).getAccount();
        String token = jwtUtil.getTokenFromRequest(request);
        
        if (token != null && !token.isEmpty()) {
            tokenBlacklistManager.addToBlacklist(token);
        }
        
        tokenActivityManager.clearActivity(account);
        
        RoleExt roleExt= roleDao.selectRoleByUserId(account);
        if(roleExt !=null){
            systemLogDao.insertSystemLogInfo(account,roleExt.getRoleName(),"注销");
        }
        jwtUtil.deleteToken(account);
    }

    @Override
    public UserToken refresh(String oldToken) {
        String token = oldToken.substring(tokenHead.length());
        String username = jwtUtil.getUsernameFromToken(token);
        UserDetail userDetail = (UserDetail) userDetailsService.loadUserByUsername(username);
//        if (jwtUtil.canTokenBeRefreshed(token, userDetail.getLastPasswordResetDate())) {
//            token = jwtUtil.refreshToken(token);
//            return new UserToken(token, userDetail);
//        }
        return null;
    }

    @Override
    public UserDetail getUserByToken(String token) {
        token = token.substring(tokenHead.length());
        return jwtUtil.getUserFromToken(token);
    }

    private Authentication authenticate(String username, String password) {
        try {
            //该方法会去调用userDetailsService.loadUserByUsername()去验证用户名和密码，如果正确，则存储该用户名密码到“security 的 context中”
            return authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(username, password));
        } catch (DisabledException | BadCredentialsException e) {
            throw new CustomException(BaseResponse.buildResponse().setCode(ResponseCode.LOGIN_ERROR, e.getMessage()).build());
        }
    }

    @Override
    public ResponseCode checkVersion() {
        // 验证数据库版本是否一致
        Integer dbVersionOfDb = loginDao.getDbVersion();
        Integer dbVersion = Integer.valueOf(dbVersionOfYml);
        if (dbVersionOfDb / 100 != dbVersion / 100) {
            return ResponseCode.VERSION_ERROR;
        } else {
            return ResponseCode.SUCCESS;
        }
    }

    /**
      *校验授权
      *@author xupei
      *@date 2023/6/6 12:22
      *@param
      *@return com.hsfw.dbmodule.utils.ResponseCode
    */
    @Override
    public Map<String,Object> verificationAuth() {
        Map<String,Object> map = new HashMap<>();

        String failure = encryptor.decrypt(endDate);
        String effective = encryptor.decrypt(startDate);
        if(Long.valueOf(String.valueOf(System.currentTimeMillis())) <= Long.valueOf(failure)){
            map.put("code",200);
            map.put("message","成功");
        }else{
            map.put("code",700);
            map.put("message","授权已过期");
        }
        //校验机器码
//        String code = windowNumber.getWindowNumber("window");
//        if("".equals(mCode)){
//            map.put("machineCode",code);
//            map.put("code",701);
//            map.put("message","请申请授权! "+ " 申请码："+code);
//        }else{
//            String wStr = encryptor.decrypt(mCode);
//            if(wStr.equals(code)){
//                if(Long.valueOf(failure) > Long.valueOf(effective)){
//                    map.put("code",200);
//                    map.put("message","成功");
//                }else{
//                    map.put("code",700);
//                    map.put("message","授权已过期");
//                }
//            }else{
//                map.put("machineCode",code);
//                map.put("code",701);
//                map.put("message","请申请授权! "+ " 申请码："+code);
//            }
//        }
        return map;
    }
















    public String getMCode() {
        return mCode;
    }

    public String getEndDate() {
        return endDate;
    }

    public String getStartDate() {
        return startDate;
    }

    public String getDbVersionOfYml() {
        return dbVersionOfYml;
    }

    public String getTokenHead() {
        return tokenHead;
    }

    public SystemPrivateConfigureDao getSystemPrivateConfigureDao() {
        return systemPrivateConfigureDao;
    }

    public CustomerDao getCustomerDao() {
        return customerDao;
    }

    public SystemLogDao getSystemLogDao() {
        return systemLogDao;
    }

    public RoleDao getRoleDao() {
        return roleDao;
    }

    public LoginDao getLoginDao() {
        return loginDao;
    }

    public JWTUtil getJwtUtil() {
        return jwtUtil;
    }

    public UserDetailsService getUserDetailsService() {
        return userDetailsService;
    }

    public AuthenticationManager getAuthenticationManager() {
        return authenticationManager;
    }
}