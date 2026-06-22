package com.hsfw.pmbasicdata.utils;

import org.springframework.util.CollectionUtils;

import java.util.List;

public class BaseUtil {
    /**
     * @author 邓康欣
     * @date 20200903
     * @description 根据下面几个参数生成特定规则的guid
     * @param prefix 前缀
     * @param DBID 编号
     * @param num 位数
     * @return guid
     */
    public static String LPADForJava(String prefix, Integer DBID, int num){
        String dbidStr = DBID.toString();
        int dbidLength = dbidStr.length();
        if(dbidLength >= num){
            return prefix+dbidStr.substring(0, num);
        }else {
            String returnStr = "";
            int gapLength = num - dbidLength;
            for(int i=0; i<gapLength; i++){
                returnStr += "0";
            }
            return prefix+returnStr+dbidStr;
        }
    }

    /**
     * @date 20200426
     * @author 邓康欣
     * 将List<String>集合 转化为'1','2','3','4','5'
     */
    public static String convertListToString(List<String> strlist){
        StringBuilder sb = new StringBuilder();
        if(!CollectionUtils.isEmpty(strlist)){
            for (int i=0;i<strlist.size();i++) {
                if(i==0){
                    sb.append("'").append(strlist.get(i)).append("'");
                }else{
                    sb.append(",").append("'").append(strlist.get(i)).append("'");
                }
            }
        }
        return sb.toString();
    }
}
