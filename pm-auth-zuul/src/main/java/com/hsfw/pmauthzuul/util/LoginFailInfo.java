package com.hsfw.pmauthzuul.util;

import java.io.Serializable;

/**
 * 登录失败信息实体类
 * @author hyy
 * @date 2026-04-11
 * @description 用于记录用户登录失败的次数和锁定时间
 */
public class LoginFailInfo implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    /**
     * 登录失败次数
     */
    private int failCount;
    
    /**
     * 账号锁定时间(毫秒时间戳)
     */
    private Long lockTime;
    
    /**
     * 最后一次失败时间(毫秒时间戳)
     */
    private Long lastFailTime;

    /**
     * 无参构造函数
     */

    public void setLastFailTime(Long lastFailTime) {
        this.lastFailTime = lastFailTime;
    }

    public void setLockTime(Long lockTime) {
        this.lockTime = lockTime;
    }

    public void setFailCount(int failCount) {
        this.failCount = failCount;
    }

    public Long getLastFailTime() {
        return lastFailTime;
    }

    public Long getLockTime() {
        return lockTime;
    }

    public int getFailCount() {
        return failCount;
    }
}
