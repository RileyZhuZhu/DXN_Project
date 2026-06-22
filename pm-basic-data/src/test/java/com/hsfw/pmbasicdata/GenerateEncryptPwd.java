package com.hsfw.pmbasicdata;

import com.fasterxml.jackson.core.ObjectCodec;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.jasypt.encryption.StringEncryptor;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.util.ResourceUtils;

import java.io.File;
import java.io.FileNotFoundException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@SpringBootTest
public class GenerateEncryptPwd {
    @Autowired
    StringEncryptor encryptor;

    @Test
    public void getPass() {
        // HsfwAdmin@0415  ysk/EskjsxLbd8zThg0DeK3afhNNbu7N
        //Hs0516_+fw  TzNlhDj4EZIx9wvw/nwQmacpBNM5jYeZ
//        String password = encryptor.encrypt("hsfw123456");
        String password = encryptor.encrypt("admin620");
        System.out.println(password);
        String dm = encryptor.decrypt("+M2S60HsZ1tVBtJ9p3CegkhO4z6L0eUK");
        System.out.println(dm);

        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        try {
            Date date = simpleDateFormat.parse("2024-12-24 11:00:00");
            long ts = date.getTime();
            System.out.println(ts);
            String failure = encryptor.encrypt(String.valueOf(ts));
            String effective = encryptor.encrypt(String.valueOf(System.currentTimeMillis()));
            System.out.println("failure>>>>>>"+ failure);
            System.out.println("effective>>>>>>"+ effective);
//            String dm = encryptor.decrypt("Jakbw397uVsNDq2wg/wioqfffG9jvDuY");
//            System.out.println(dm);
            String machineCode = "2104B1EEDF652A4037CD22D6680ECC69";
            String code = encryptor.encrypt(machineCode);
            System.out.println("code>>>>>>"+ code);
        } catch (ParseException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
//       int[] arrays = {1,1,2,3,5,8,13,21};
//       int fibonacci = fibonacci(3);
//        System.out.println(fibonacci);

        try {
            File path = new File(ResourceUtils.getURL("").getPath());
            String pathStr = path.getAbsolutePath();
            System.out.println(">>>>>>>>>>>" + pathStr);
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }

    }

    public static int fibonacci(int n){
//        if(n == 1){
//            return 1;
//        }else if(n == 2) {
//            return  1;
//        }else{
//            return (fibonacci(n - 1) + fibonacci(n - 2));
//        }
        int sum = 0;
        if(0 == n){
            return 1;
        }else{
            sum = n*fibonacci(n-1);
            return  sum;
        }
    }
}