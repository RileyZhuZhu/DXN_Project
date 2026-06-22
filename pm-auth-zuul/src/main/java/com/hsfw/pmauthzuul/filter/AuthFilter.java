package com.hsfw.pmauthzuul.filter;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.hsfw.dbmodule.entity.UserDetail;
import com.hsfw.dbmodule.utils.BaseResponse;
import com.hsfw.dbmodule.utils.JWTUtil;
import com.hsfw.dbmodule.utils.ResponseCode;
import com.hsfw.pmauthzuul.util.TokenActivityManager;
import com.hsfw.pmauthzuul.util.TokenBlacklistManager;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * Created by RAZR on 15:43 2019/3/22.
 */
@Component
public class AuthFilter  extends OncePerRequestFilter {
    private String authHeader;
    private String tokenHead;

    @Autowired
    private JWTUtil jwtUtil;
    @Autowired
    private TokenBlacklistManager tokenBlacklistManager;
    @Autowired
    private TokenActivityManager tokenActivityManager;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain chain) throws ServletException, IOException {
        String authToken = request.getHeader(authHeader);
        if (StringUtils.isNotEmpty(authToken) && authToken.startsWith(tokenHead)) {
            authToken = authToken.substring(tokenHead.length());
        }
        
        if (authToken != null && tokenBlacklistManager.isBlacklisted(authToken)) {
            writeErrorResponse(response, "Token已失效,请重新登录");
            return;
        }
        
        String account = jwtUtil.getUserAccountFromToken(authToken);
        if (jwtUtil.containToken(account, authToken) && account != null &&
                SecurityContextHolder.getContext().getAuthentication() == null) {
            
            if (tokenActivityManager.isSessionExpired(account)) {
                tokenBlacklistManager.addToBlacklist(authToken);
                jwtUtil.deleteToken(account);
                tokenActivityManager.clearActivity(account);
                writeErrorResponse(response, "会话已过期,请重新登录");
                return;
            }
            
            UserDetail userDetail = jwtUtil.getUserFromToken(authToken);
            if (jwtUtil.validateToken(authToken, userDetail)) {
                tokenActivityManager.updateLastActivity(account);
                
                UsernamePasswordAuthenticationToken authentication =
                        new UsernamePasswordAuthenticationToken(userDetail, null, userDetail.getAuthorities());
                authentication.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                SecurityContextHolder.getContext().setAuthentication(authentication);
            }
        }
        chain.doFilter(request, response);
    }
    
    /**
     * 写入错误响应
     * @param response HttpServletResponse
     * @param message 错误消息
     * @throws IOException IO异常
     */
    private void writeErrorResponse(HttpServletResponse response, String message) throws IOException {
        response.setContentType("application/json;charset=UTF-8");
        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        
        BaseResponse baseResponse = BaseResponse.buildResponse()
                .setCode(ResponseCode.UNAUTHORIZED)
                .setMessage(message)
                .build();
        
        ObjectMapper objectMapper = new ObjectMapper();
        response.getWriter().write(objectMapper.writeValueAsString(baseResponse));
    }




    public void setTokenActivityManager(TokenActivityManager tokenActivityManager) {
        this.tokenActivityManager = tokenActivityManager;
    }

    public void setTokenBlacklistManager(TokenBlacklistManager tokenBlacklistManager) {
        this.tokenBlacklistManager = tokenBlacklistManager;
    }

    public void setJwtUtil(JWTUtil jwtUtil) {
        this.jwtUtil = jwtUtil;
    }

    public void setTokenHead(String tokenHead) {
        this.tokenHead = tokenHead;
    }

    public void setAuthHeader(String authHeader) {
        this.authHeader = authHeader;
    }

    public TokenActivityManager getTokenActivityManager() {
        return tokenActivityManager;
    }

    public TokenBlacklistManager getTokenBlacklistManager() {
        return tokenBlacklistManager;
    }

    public JWTUtil getJwtUtil() {
        return jwtUtil;
    }

    public String getTokenHead() {
        return tokenHead;
    }

    public String getAuthHeader() {
        return authHeader;
    }
}
