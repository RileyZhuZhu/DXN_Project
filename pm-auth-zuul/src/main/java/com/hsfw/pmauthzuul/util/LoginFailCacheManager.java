package com.hsfw.pmauthzuul.util;

import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * 登录失败缓存管理类
 * @author hyy
 * @date 2026-04-11
 * @description 管理用户登录失败次数和锁定状态,基于内存缓存实现
 */
@Component
public class LoginFailCacheManager {
    
    /**
     * 登录失败信息缓存,key为用户账号,value为失败信息
     */
    private static final Map<String, LoginFailInfo> loginFailCache = new ConcurrentHashMap<>();
    
    /**
     * 最大失败次数
     */
    private static final int MAX_FAIL_COUNT = 5;
    
    /**
     * 锁定时长(毫秒):24小时
     */
    private static final long LOCK_DURATION = 24 * 60 * 60 * 1000L;
    
    /**
     * 记录登录失败
     * @param account 用户账号
     * @return 当前失败次数
     */
    public int recordLoginFail(String account) {
        LoginFailInfo failInfo = loginFailCache.get(account);
        
        if (failInfo == null) {
            failInfo = new LoginFailInfo();
            failInfo.setFailCount(1);
            failInfo.setLastFailTime(System.currentTimeMillis());
            loginFailCache.put(account, failInfo);
            return 1;
        }
        
        failInfo.setFailCount(failInfo.getFailCount() + 1);
        failInfo.setLastFailTime(System.currentTimeMillis());
        
        if (failInfo.getFailCount() >= MAX_FAIL_COUNT) {
            failInfo.setLockTime(System.currentTimeMillis());
        }
        
        return failInfo.getFailCount();
    }
    
    /**
     * 检查账号是否被锁定
     * @param account 用户账号
     * @return true-已锁定,false-未锁定
     */
    public boolean isAccountLocked(String account) {
        LoginFailInfo failInfo = loginFailCache.get(account);
        
        if (failInfo == null) {
            return false;
        }
        
        if (failInfo.getLockTime() == null) {
            return false;
        }
        
        long currentTime = System.currentTimeMillis();
        if (currentTime - failInfo.getLockTime() >= LOCK_DURATION) {
            loginFailCache.remove(account);
            return false;
        }
        
        return true;
    }
    
    /**
     * 获取账号剩余锁定时间(小时)
     * @param account 用户账号
     * @return 剩余锁定时间(小时),如果未锁定返回0
     */
    public long getRemainingLockTime(String account) {
        LoginFailInfo failInfo = loginFailCache.get(account);
        
        if (failInfo == null || failInfo.getLockTime() == null) {
            return 0;
        }
        
        long currentTime = System.currentTimeMillis();
        long remainingTime = LOCK_DURATION - (currentTime - failInfo.getLockTime());
        
        if (remainingTime <= 0) {
            loginFailCache.remove(account);
            return 0;
        }
        
        return remainingTime / (60 * 60 * 1000);
    }
    
    /**
     * 清除登录失败记录(登录成功时调用)
     * @param account 用户账号
     */
    public void clearLoginFail(String account) {
        loginFailCache.remove(account);
    }
    
    /**
     * 获取当前失败次数
     * @param account 用户账号
     * @return 当前失败次数,如果不存在返回0
     */
    public int getFailCount(String account) {
        LoginFailInfo failInfo = loginFailCache.get(account);
        return failInfo == null ? 0 : failInfo.getFailCount();
    }
}
