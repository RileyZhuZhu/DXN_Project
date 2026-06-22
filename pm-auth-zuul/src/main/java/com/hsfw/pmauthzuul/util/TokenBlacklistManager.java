package com.hsfw.pmauthzuul.util;

import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Token黑名单管理器
 * @author hyy
 * @date 2026-04-11
 * @description 管理已注销的Token,实现退出登录后Token立即失效
 */
@Component
public class TokenBlacklistManager {
    
    /**
     * Token黑名单缓存,key为token,value为加入黑名单的时间戳
     */
    private static final Map<String, Long> blacklist = new ConcurrentHashMap<>();
    
    /**
     * 黑名单清理间隔(毫秒):24小时
     */
    private static final long CLEANUP_INTERVAL = 24 * 60 * 60 * 1000L;
    
    /**
     * 将Token加入黑名单
     * @param token JWT Token
     */
    public void addToBlacklist(String token) {
        if (token != null && !token.isEmpty()) {
            blacklist.put(token, System.currentTimeMillis());
            cleanupExpiredTokens();
        }
    }
    
    /**
     * 检查Token是否在黑名单中
     * @param token JWT Token
     * @return true-在黑名单中,false-不在黑名单中
     */
    public boolean isBlacklisted(String token) {
        if (token == null || token.isEmpty()) {
            return false;
        }
        return blacklist.containsKey(token);
    }
    
    /**
     * 从黑名单中移除Token
     * @param token JWT Token
     */
    public void removeFromBlacklist(String token) {
        if (token != null) {
            blacklist.remove(token);
        }
    }
    
    /**
     * 清理过期的Token(超过24小时的)
     */
    private void cleanupExpiredTokens() {
        long currentTime = System.currentTimeMillis();
        blacklist.entrySet().removeIf(entry -> 
            (currentTime - entry.getValue()) > CLEANUP_INTERVAL
        );
    }
    
    /**
     * 获取黑名单大小
     * @return 黑名单中的Token数量
     */
    public int getBlacklistSize() {
        return blacklist.size();
    }
}
