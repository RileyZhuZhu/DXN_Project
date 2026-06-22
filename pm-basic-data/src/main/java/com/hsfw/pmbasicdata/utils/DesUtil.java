package com.hsfw.pmbasicdata.utils;

import org.apache.commons.io.input.BOMInputStream;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.util.ResourceUtils;

import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import java.io.*;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidKeySpecException;
import java.util.Base64;

@Component
public class DesUtil {
    private String charaSet;
    private String ivCode;
    private String keyCode;
    @Autowired
    SystemUtils systemUtils;

    private String desTypeString = "DES/CBC/PKCS5Padding";

    private final static String HEX = "0123456789ABCDEF";

    /**
     * 加密
     *
     * @param data 待加密的数据
     * @return 加密后的数据
     * @throws Exception
     */
    public String encode(String data) throws Exception {
        Cipher enCipher = getCipher("encode");
        byte[] pasByte = enCipher.doFinal(data.getBytes(charaSet));
        return encryPlus(Base64.getEncoder().encodeToString(pasByte));
    }

    /**
     * 解密
     *
     * @param data 解密前的数据
     * @return 解密后的数据
     * @throws Exception
     */
    public String decode(String data) {
        StringBuilder sb = new StringBuilder();;
        try {
            // 获取绝对路径
            File middleFile = new File(ResourceUtils.getURL("").getPath());
            String pathStr = middleFile.getAbsolutePath();
            String scenarioPath = "";
            boolean isWindows = systemUtils.isWindows();
            boolean isKylin = systemUtils.isKylinOS();
            if(isWindows){
                pathStr = pathStr.replace("\\target\\classes", "");
                scenarioPath = pathStr +"\\decode\\scenario.txt";
            }
            if(isKylin){
                pathStr = pathStr.replace("/target/classes", "");
                scenarioPath = pathStr +"/decode/scenario.txt";
            }



            // 把待解密的想定信息写入文件，用于exe程序读取
            BufferedWriter fileWriter =new BufferedWriter(new OutputStreamWriter(  new FileOutputStream(scenarioPath,false) ,"UTF-8"));
            //FileWriter fileWriter = new FileWriter(new File(scenarioPath));
            fileWriter.write(data);
            fileWriter.close();

            // 执行C#封装的解密程序，传文件地址
            String exePath = "";
            String[] cmdStr = null ;
            File decodeFile = null;
            InputStreamReader reader = null;
            if(isWindows){
                exePath = pathStr + "\\decode\\Decoder.exe";
                cmdStr = new String[]{exePath, scenarioPath};
                Runtime run = Runtime.getRuntime();
                Process process = run.exec(cmdStr);
                process.waitFor();
                // 读取解密后的文件内，去除bom表头
                decodeFile = new File(scenarioPath.replace("scenario.txt", "scenario-copy.txt"));
                BOMInputStream bomInputStream = new BOMInputStream(new FileInputStream(decodeFile));
                reader = new InputStreamReader(bomInputStream, "UTF-8");
            }
            if(isKylin){
                exePath = pathStr + "/decode/ScenToXML";
                String exePath1 = pathStr + "/decode";
                cmdStr = new String[]{exePath, scenarioPath, exePath1};
                Runtime run = Runtime.getRuntime();
                Process process = new ProcessBuilder(cmdStr).start();
                // 读取解密后的文件内，去除bom表头
                 decodeFile = new File(exePath1+"/"+ "scenario.xml");
                 BOMInputStream bomInputStream = new BOMInputStream(new FileInputStream(decodeFile));
                 reader = new InputStreamReader(bomInputStream, "UTF-8");
            }

            BufferedReader bufferedReader = new BufferedReader(reader);

            String line;
            try {
                while ((line = bufferedReader.readLine()) != null) {
                    sb.append(line);
                }
            } catch (IOException e) {
                e.printStackTrace();
            } finally {
                try {
                    // 关闭文件流，删除解密后的文件
                    bufferedReader.close();
                    reader.close();
                    decodeFile.delete();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return sb.toString();
    }


    private Cipher getCipher(String mode) throws InvalidKeyException, NoSuchAlgorithmException, InvalidKeySpecException, NoSuchPaddingException, InvalidAlgorithmParameterException {
        AlgorithmParameterSpec iv = null;
        SecretKey key = null;
        byte[] DESkey = keyCode.getBytes();
        byte[] DESIV = ivCode.getBytes();
        DESKeySpec keySpec = new DESKeySpec(DESkey);// 设置密钥参数
        iv = new IvParameterSpec(DESIV);// 设置向量
        SecretKeyFactory keyFactory = SecretKeyFactory.getInstance("DES");// 获得密钥工厂
        key = keyFactory.generateSecret(keySpec);// 得到密钥对象
        Cipher enCipher = Cipher.getInstance(desTypeString);// 得到加密对象Cipher
        if ("encode".equals(mode)) {
            enCipher.init(Cipher.ENCRYPT_MODE, key, iv);// 设置工作模式为加密模式，给出密钥和向量
        } else {
            enCipher.init(Cipher.DECRYPT_MODE, key, iv);// 设置工作模式为加密模式，给出密钥和向量
        }
        return enCipher;
    }

    /**
     * 将加密后的密文或者需要解密的密文前1-10位与11-20位字符串互换，增加加密强度
     *
     * @return
     */
    private String encryPlus(String data) {
        if (data.length() > 20) {
            return data.substring(10, 20) + data.substring(0, 10) + data.substring(20);
        } else {
            return data;
        }
    }






    public void setDesTypeString(String desTypeString) {
        this.desTypeString = desTypeString;
    }

    public void setKeyCode(String keyCode) {
        this.keyCode = keyCode;
    }

    public void setIvCode(String ivCode) {
        this.ivCode = ivCode;
    }

    public void setCharaSet(String charaSet) {
        this.charaSet = charaSet;
    }

    public static String getHEX() {
        return HEX;
    }

    public String getDesTypeString() {
        return desTypeString;
    }

    public String getKeyCode() {
        return keyCode;
    }

    public String getIvCode() {
        return ivCode;
    }

    public String getCharaSet() {
        return charaSet;
    }

}
