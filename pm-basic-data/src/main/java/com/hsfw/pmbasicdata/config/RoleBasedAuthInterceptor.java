//package com.hsfw.pmbasicdata.config;
//
//import com.hsfw.pmbasicdata.aop.RolePermitted;
//import io.jsonwebtoken.Claims;
//import io.jsonwebtoken.Jwts;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.web.context.request.RequestAttributes;
//import org.springframework.web.context.request.RequestContextHolder;
//import org.springframework.web.method.HandlerMethod;
//import org.springframework.web.servlet.HandlerInterceptor;
//import javax.servlet.http.HttpServletRequest;
//import javax.servlet.http.HttpServletResponse;
//import java.lang.reflect.Method;
//
//
//@Slf4j
//public class RoleBasedAuthInterceptor implements HandlerInterceptor {
//    private static final String CLAIM_KEY_ROLE_DESC = "roleDesc";
//
//    @Override
//    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
//        HandlerMethod handlerMethod = (HandlerMethod)handler;
//        Method method = handlerMethod.getMethod();
//        // 对标注了RolePermitted注解的方法访问进行权限校验
//        if(method.isAnnotationPresent(RolePermitted.class)){
//            checkRolePermission(method,request);
//        }
//
//        // 只有当权限校验通过，不抛出异常的时候才能通过
//        return true;
//    }
//
//    private void checkRolePermission(Method method,HttpServletRequest request) throws Exception {
//        // 获取当前方法允许访问的角色列表
//        String[] roleList = method.getAnnotation(RolePermitted.class).roleList();
//        RequestAttributes requestAttributes = RequestContextHolder.getRequestAttributes();
//        RequestContextHolder.setRequestAttributes(requestAttributes,true);
//        String token = request.getHeader("Authorization");
//        final Claims claims = getClaimsFromToken(token);
//        String roleDesc = claims.get(CLAIM_KEY_ROLE_DESC).toString();
//        String currentUserRole = "employee";
//        if(roleDesc.equals("1")){
//            currentUserRole = "admin";
//        }else if(roleDesc.equals("14811a93be8346aa80dc29d5cabbea71")){
//            currentUserRole = "leader";
//        }
//        for (String role : roleList) {
//            if(role.equals(currentUserRole)){
//                log.info("{}权限校验通过, 允许访问的角色列表是{},当前用户角色是{}", method.getName(), roleList ,currentUserRole);
//                return;
//            }
//        }
//
//        log.warn("{}权限校验不通过, 允许访问的角色列表是{},当前用户角色是{}", method.getName(), roleList ,currentUserRole);
//        throw new Exception("权限校验不通过");
//    }
//
//    private Claims getClaimsFromToken(String token) {
//        Claims claims;
//        try {
//            claims = Jwts.parser()
//                    .setSigningKey("glodonSoftware")
//                    .parseClaimsJws(token)
//                    .getBody();
//        } catch (Exception e) {
//            claims = null;
//        }
//        return claims;
//    }
//}
