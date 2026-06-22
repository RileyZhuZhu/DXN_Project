package com.hsfw.pmauthzuul.util;

import cn.hutool.json.JSONUtil;
import org.springframework.stereotype.Component;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

@Component
public class WindowNumber {

    /**
      * 生成机器码
      *@author xupei
      *@date 2023/6/6 17:03
      *@param
      *@return java.lang.String
    */
    public String getWindowNumber(String type){
        String result = "";
        Map<String,Object> codeMap = new HashMap<>();
        if("linux".equals(type)){
            String boisVersion = getBoisVersion();
            codeMap.put("boisVersion",boisVersion);
            String uuid = getUUID();
            codeMap.put("uuid",uuid);
            String codeMapStr = JSONUtil.toJsonStr(codeMap);
            String serials = MD5Util.string2MD5(codeMapStr);
            result = getSplitString(serials,"-",4);
        }else if("window".equals(type)){
            String processorId = getCPUSerialNumber();
            codeMap.put("ProcessorId",processorId);
            String serialNumber = getHardDiskSerialNumber();
            codeMap.put("SerialNumber",serialNumber);
            String codeMapStr = JSONUtil.toJsonStr(codeMap);
            String serials = MD5Util.string2MD5(codeMapStr);
            result = getSplitString(serials,"",4);
        }
        return result.toUpperCase();
    }

    /**
      * 获取cpu序列号
      *@author xupei
      *@date 2023/6/6 16:36
      *@param
      *@return java.lang.String
    */
    public String getCPUSerialNumber(){
        String next = "";
        try {
            Process process = Runtime.getRuntime().exec(new String[]{"wmic","cpu","get","ProcessorId"});
            process.getOutputStream().close();
            Scanner sc = new Scanner(process.getInputStream());
            String serial = sc.next();
            next = sc.next();
        } catch (IOException e) {
            throw new RuntimeException("获取CPU序列号失败");
        }
        return next;
    }

    /**
      * 获取硬盘序列号（windows）
      *@author xupei
      *@date 2023/6/6 16:42
      *@param
      *@return java.lang.String
    */
    public String getHardDiskSerialNumber(){
        try {
            Process process = Runtime.getRuntime().exec(new String[]{"wmic","path","win32_pyhsicalmedia","get","serialnumber"});
            process.getOutputStream().close();
            Scanner sc = new Scanner(process.getErrorStream());
            String serial = sc.next();
            return sc.next();
        } catch (IOException e) {
            throw new RuntimeException("获取硬盘序列号失败");
        }

    }
    /**
      *bois版本号（linux）
      *@author xupei
      *@date 2023/6/6 16:47
      *@param
      *@return java.lang.String
    */
    public String getBoisVersion(){
        String result = "";
        Process process;
        try {
             process = Runtime.getRuntime().exec("sudo dmidecode -s bios-version");
            BufferedReader br = new BufferedReader(new InputStreamReader(process.getInputStream()));
            String line;
            while ((line = br.readLine()) != null){
                result += line;
                break;
            }
            br.close();
        } catch (IOException e) {
            System.out.println("获取主板信息错误");
        }
        return result;
    }
    /**
     *获取系统序列号（linux）
     *@author xupei
     *@date 2023/6/6 16:47
     *@param
     *@return java.lang.String
     */
    public String getUUID(){
        String result = "";
        Process process;
        try {
            process = Runtime.getRuntime().exec("sudo dmidecode -s system-uuid");
            InputStream in;
            BufferedReader br;
            in = process.getInputStream();
            br = new BufferedReader(new InputStreamReader(in));
            while (in.read() != -1){
                result = br.readLine();
            }
            br.close();
            in.close();
            process.destroy();
            System.out.println("获取序列号："+ result);
        } catch (Throwable e) {
           e.printStackTrace();
        }
        return result;
    }
    /**
      * 字符串分割
      *@author xupei
      *@date 2023/6/6 16:53
      *@param
      *@return java.lang.String
    */
    public String getSplitString(String str,String split,int length){
        int len = str.length();
        StringBuilder temp = new StringBuilder();
        for (int i = 0; i < len ; i++) {
            if(i % length == 0 && i > 0){
                temp.append(split);
            }
            temp.append(str.charAt(i));
        }
        return temp.toString();
    }

    // public static void main(String[] args) {
    //     WindowNumber wm = new WindowNumber();
    //     String win = wm.getWindowNumber("window");
    //     System.out.println("机器码：" + win);

    // }
}