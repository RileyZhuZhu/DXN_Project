package com.hsfw.pmbasicdata.aop;

import com.hsfw.dbmodule.dao.SqlLogDao;
import com.hsfw.dbmodule.utils.JWTUtil;
import org.apache.commons.lang.StringUtils;
import org.apache.ibatis.session.SqlSessionFactory;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import javax.servlet.http.HttpServletRequest;
import java.util.Date;


/**
 * @date 20200828
 * @author 邓康欣
 * @description 切面拦截类，拦截sql
 * */
@Component
@Aspect
public class SqlAspect {
    @Autowired
    private SqlSessionFactory sqlSessionFactory;

    @Autowired
    JWTUtil jwtUtil;

    @Autowired
    SqlLogDao sqlLogDao;

    /**
     * @date 20200828
     * @author 邓康欣
     * @description aop拦截到的目标方法
     */
    @Pointcut("@annotation(com.hsfw.dbmodule.aop.SqlAnnotation)")
    public void cutMethod() {

    }

    /**
     * @date 20200828
     * @author 邓康欣
     * @description 自由切入，并把sql日志记录到数据库
     * @param pjp aop传过来的执行对象
     */
    @Around("cutMethod()")
    public Object insertLog(ProceedingJoinPoint pjp) {
        Object obj = null;
        try {
            // 让原方法执行,并且记录下原方法的返回值
            obj = pjp.proceed();
            // 获取当前登陆的用户名
            HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
            String userName = jwtUtil.getUserFromToken(request).getUserName();
            // 获取sql语句
            String sql = SqlResolver.getMybatisSql(pjp, sqlSessionFactory);
            // 如果不是针对200万内数据的操作， 会返回null
            if (StringUtils.isNotEmpty(sql)) {
                // 执行sql的类型，该值在方法SqlResolver.getMybatisSql中赋值,所以顺序必须在
                String sqlType = SqlResolver.getSqlType(pjp, sqlSessionFactory);
                // 当前时间
                Date currentTime = new Date();
                // 把sql记录插入数据库
                sqlLogDao.insertSqlLog(userName, currentTime, sqlType, sql);
            }
        } catch (Throwable throwable) {
            throwable.printStackTrace();
        }
        return obj;
    }



    public void setSqlSessionFactory(SqlSessionFactory sqlSessionFactory) {
        this.sqlSessionFactory = sqlSessionFactory;
    }

    public SqlSessionFactory getSqlSessionFactory() {
        return sqlSessionFactory;
    }
}
