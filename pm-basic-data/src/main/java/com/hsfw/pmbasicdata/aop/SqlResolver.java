package com.hsfw.pmbasicdata.aop;

import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.mapping.BoundSql;
import org.apache.ibatis.mapping.MappedStatement;
import org.apache.ibatis.mapping.ParameterMapping;
import org.apache.ibatis.reflection.MetaObject;
import org.apache.ibatis.session.Configuration;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.type.TypeHandlerRegistry;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.reflect.MethodSignature;

import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.text.DateFormat;
import java.util.*;

/**
 * @date 20200828
 * @author 邓康欣
 * @description sql解析器
 * */
public class SqlResolver {

    /**
     * @date 20200828
     * @author 邓康欣
     * @description 解析BoundSql，生成不含占位符的SQL语句
     * @param pjp aop传过来的执行对象
     * @param sqlSessionFactory sql大管家
     * @return 参数值
     * @throws IllegalAccessException
     */
    public static String getMybatisSql(ProceedingJoinPoint pjp, SqlSessionFactory sqlSessionFactory) throws IllegalAccessException {
        Map<String, Object> map = new HashMap<>();
        //1.获取namespace+methdoName
        MethodSignature signature = (MethodSignature) pjp.getSignature();
        Method method = signature.getMethod();
        String namespace = method.getDeclaringClass().getName();
        String methodName = method.getName();
        //2.根据namespace+methdoName获取相对应的MappedStatement
        Configuration configuration = sqlSessionFactory.getConfiguration();
        MappedStatement mappedStatement = configuration.getMappedStatement(namespace + "." + methodName);
        //3.形参和实参的映射
        //获取实参
        Object[] objects = pjp.getArgs();
        Annotation[][] parameterAnnotations = method.getParameterAnnotations();
        for (int i = 0; i < parameterAnnotations.length; i++) {
            Object object = objects[i];
            if (parameterAnnotations[i].length == 0) {
                //说明该参数没有注解，此时该参数可能是实体类，也可能是Map，也可能只是单参数
                if (object.getClass().getClassLoader() == null && object instanceof Map) {
                    // 该对象为Map
                    map.putAll((Map<? extends String, ?>) object);
                } else {
                    // 该对象为用户自定义的对象
                    map.putAll(objectToMap(object));
                }
            } else {
                //说明该参数有注解，且必须为@Param
                for (Annotation annotation : parameterAnnotations[i]) {
                    if (annotation instanceof Param) {
                        map.put(((Param) annotation).value(), object);
                    }
                }
            }
        }
        //4.获取boundSql
        BoundSql boundSql = mappedStatement.getBoundSql(map);

        String realSql = showSql(configuration, boundSql);
        // 只拦截针对200万内数据的操作， 否则返回null;任务剖面特殊处理，因为他200万内的guid生成规则和其他人不同
        String lowSql = realSql.toLowerCase();
//        if (canInsert(configuration, boundSql) || lowSql.matches("[\\s\\S]*guid\\s*=[\\s\\S]*hsfw[\\s\\S]*")
//                || lowSql.matches("[\\s\\S]*?guid\\s*in\\s*\\([\\s\\S]*hsfw[\\s\\S]*")
//                || (lowSql.indexOf("enumloadoutmissionprofile") != -1 && lowSql.matches("[\\s\\S]*?guid\\s*in\\s*\\([\\s\\S]*604caf51-f60d-4e52-9b81-00000[01]\\d{6}[\\s\\S]*"))) {
//            if (lowSql.indexOf("image") == -1 && lowSql.indexOf("iconimage") == -1 ) {
//                // 暂时无法获取图片byte[]，先剔除掉
//                if (realSql.lastIndexOf(";") != realSql.length() - 1) {
//                    // 当sql语句不以分号结尾时,加上英文的分号
//                    realSql += ";";
//                }
//                return realSql;
//            }
//        }

        if (lowSql.indexOf("image") == -1 && lowSql.indexOf("iconimage") == -1 ) {
            // 暂时无法获取图片byte[]，先剔除掉
            if (realSql.lastIndexOf(";") != realSql.length() - 1) {
                // 当sql语句不以分号结尾时,加上英文的分号
                realSql += ";";
            }
            return realSql;
        }
        return null;
    }

    /**
     * @date 20200828
     * @author 邓康欣
     * @description 解析BoundSql，生成不含占位符的SQL语句
     * @param configuration 配置对象
     * @param boundSql 原始sql对象,含占位符
     * @return 参数值
     */
    private static String showSql(Configuration configuration, BoundSql boundSql) {
        Object parameterObject = boundSql.getParameterObject();
        List<ParameterMapping> parameterMappings = boundSql.getParameterMappings();
        String sql = boundSql.getSql().replaceAll("[\\s]+", " ");
        if (parameterMappings.size() > 0 && parameterObject != null) {
            TypeHandlerRegistry typeHandlerRegistry = configuration.getTypeHandlerRegistry();
            if (typeHandlerRegistry.hasTypeHandler(parameterObject.getClass())) {
                sql = sql.replaceFirst("\\?", getParameterValue(parameterObject));
            } else {
                MetaObject metaObject = configuration.newMetaObject(parameterObject);
                for (ParameterMapping parameterMapping : parameterMappings) {
                    String propertyName = parameterMapping.getProperty();
                    String[] s = metaObject.getObjectWrapper().getGetterNames();
                    s.toString();
                    if (metaObject.hasGetter(propertyName)) {
                        Object obj = metaObject.getValue(propertyName);
                        sql = sql.replaceFirst("\\?", getParameterValue(obj));
                    } else if (boundSql.hasAdditionalParameter(propertyName)) {
                        Object obj = boundSql.getAdditionalParameter(propertyName);
                        sql = sql.replaceFirst("\\?", getParameterValue(obj));
                    }
                }
            }
        }
        return sql;
    }

    /**
     * @date 20200828
     * @author 邓康欣
     * @description 获取参数值。若为字符串或者日期类型，则在参数两边添加''
     * @param obj 参数对象
     * @return 参数值
     */
    private static String getParameterValue(Object obj) {
        String value = null;
        if (obj instanceof String) {
            value = "'" + obj.toString() + "'";
        } else if (obj instanceof Date) {
            DateFormat formatter = DateFormat.getDateTimeInstance(DateFormat.DEFAULT, DateFormat.DEFAULT, Locale.CHINA);
            value = "'" + formatter.format(new Date()) + "'";
        } else {
            if (obj != null) {
                value = obj.toString();
            } else {
                value = "";
            }
        }
        return value;
    }


    /**
     * @date 20200828
     * @author 邓康欣
     * @description 获取利用反射获取类里面的值和名称
     * @param obj 参数对象
     * @return 参数值
     * @throws IllegalAccessException
     */
    private static Map<String, Object> objectToMap(Object obj) throws IllegalAccessException {
        Map<String, Object> map = new HashMap<>();
        Class<?> clazz = obj.getClass();
        //System.out.println(clazz);
        for (Field field : clazz.getDeclaredFields()) {
            field.setAccessible(true);
            String fieldName = field.getName();
            Object value = field.get(obj);
            map.put(fieldName, value);
        }
        return map;
    }

    /**
     * @date 20200828
     * @author 邓康欣
     * @description 获取执行sql的类型
     * @param pjp aop传过来的执行对象
     * @param sqlSessionFactory sql大管家
     * @return sql类型
     */
    public static String getSqlType(ProceedingJoinPoint pjp, SqlSessionFactory sqlSessionFactory) {
        MethodSignature signature = (MethodSignature) pjp.getSignature();
        Method method = signature.getMethod();
        String namespace = method.getDeclaringClass().getName();
        String methodName = method.getName();
        //根据namespace+methdoName获取相对应的MappedStatement
        Configuration configuration = sqlSessionFactory.getConfiguration();
        MappedStatement mappedStatement = configuration.getMappedStatement(namespace + "." + methodName);
        // 给执行sql类型进行赋值
        return String.valueOf(mappedStatement.getSqlCommandType());
    }

    /**
     * @author 邓康欣
     * @date 20201015
     * @description 判断是否是对200万内的数据做的操作
     * @param configuration 配置对象
     * @param boundSql 原始sql对象,含占位符
     * @return 是否200万内数据的操作
     */
    public static Boolean canInsert(Configuration configuration, BoundSql boundSql) {
        Object parameterObject = boundSql.getParameterObject();
        List<ParameterMapping> parameterMappings = boundSql.getParameterMappings();
        if (parameterMappings.size() > 0 && parameterObject != null) {
            MetaObject metaObject = configuration.newMetaObject(parameterObject);
            for (ParameterMapping parameterMapping : parameterMappings) {
                String propertyName = parameterMapping.getProperty();
                if ("guid".equalsIgnoreCase(propertyName) || "record.guid".equalsIgnoreCase(propertyName)) {
                    Object obj = null;
                    if (metaObject.hasGetter(propertyName)) {
                        obj = metaObject.getValue(propertyName);
                    } else if (boundSql.hasAdditionalParameter(propertyName)) {
                        obj = boundSql.getAdditionalParameter(propertyName);
                    }
                    // 转小写，并且去除掉添加的英文单引号
                    String value = getParameterValue(obj).toLowerCase().replace("'", "");
                    String splitValue = value.substring(value.lastIndexOf("-")+1);
                    if (value.matches("hsfw-.+")) {
                        return true;
                    } else if (splitValue.matches("\\d+")) {
                        Integer intValue = Integer.valueOf(splitValue);
                        if (intValue < 2000000) {
                            return true;
                        }
                    }
                    break;
                }
            }
        }
        return false;
    }

}
