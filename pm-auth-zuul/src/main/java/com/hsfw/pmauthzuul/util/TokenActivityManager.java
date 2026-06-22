package com.hsfw.pmauthzuul.util;

import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Token活动时间管理器
 * @author hyy
 * @date 2026-04-11
 * @description 跟踪用户最后活动时间,实现30分钟未操作自动退出
 */
@Component
public class TokenActivityManager {
    
    /**
     * Token最后活动时间缓存,key为用户账号,value为最后活动时间戳
     */
    private static final Map<String, Long> activityCache = new ConcurrentHashMap<>();
    
    /**
     * 会话超时时间(毫秒):30分钟
     */
    private static final long SESSION_TIMEOUT = 30 * 60 * 1000L;
    
    /**
     * 更新用户最后活动时间
     * @param account 用户账号
     */
    public void updateLastActivity(String account) {
        if (account != null && !account.isEmpty()) {
            activityCache.put(account, System.currentTimeMillis());
        }
    }
    
    /**
     * 检查会话是否过期
     * @param account 用户账号
     * @return true-已过期,false-未过期
     */
    public boolean isSessionExpired(String account) {
        if (account == null || account.isEmpty()) {
            return true;
        }
        
        Long lastActivity = activityCache.get(account);
        if (lastActivity == null) {
            return true;
        }
        
        long currentTime = System.currentTimeMillis();
        return (currentTime - lastActivity) > SESSION_TIMEOUT;
    }
    
    /**
     * 获取会话剩余时间(分钟)
     * @param account 用户账号
     * @return 剩余时间(分钟),如果已过期返回0
     */
    public long getRemainingTime(String account) {
        if (account == null || account.isEmpty()) {
            return 0;
        }
        
        Long lastActivity = activityCache.get(account);
        if (lastActivity == null) {
            return 0;
        }
        
        long currentTime = System.currentTimeMillis();
        long remainingTime = SESSION_TIMEOUT - (currentTime - lastActivity);
        
        return remainingTime > 0 ? remainingTime / (60 * 1000) : 0;
    }
    
    /**
     * 清除用户活动记录(退出登录时调用)
     * @param account 用户账号
     */
    public void clearActivity(String account) {
        if (account != null) {
            activityCache.remove(account);
        }
    }
    
    /**
     * 清理所有过期的会话
     */
    public void cleanupExpiredSessions() {
        long currentTime = System.currentTimeMillis();
        activityCache.entrySet().removeIf(entry -> 
            (currentTime - entry.getValue()) > SESSION_TIMEOUT
        );
    }
}
