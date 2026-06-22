package com.hsfw.pmefficencyanaly;

import com.aspose.words.Document;
import com.aspose.words.License;
import com.aspose.words.SaveFormat;
import org.apache.commons.io.FileUtils;
import org.springframework.util.ResourceUtils;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * @description: TODO
 * @author: xupei
 * @date: 2021/9/3 3:29 下午
 */
public class pdf {
    /**
     * 获取配置文件信息
     *
     * @return boolean
     */
    public static boolean getLicense() {
        try {
            InputStream is = FileUtils.class.getClassLoader().getResourceAsStream("wordTopdf/License.xml"); //  license.xml应放在..\WebRoot\WEB-INF\classes路径下
            License license = new License();
            license.setLicense(is);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    /**
     * 转换文件流
     *
     * @param Address 本地文件地址
     */
    public static void doc2pdf(String Address) {

//        if (getLicense()) {
//            try {
//                long old = System.currentTimeMillis();
//                File folder = new File("/FTPServerPath/pdf");
//                if(!folder.exists() && !folder.isDirectory()){
//                    folder.mkdirs();
//                }
//                File file = new File("D:\\FTPServerPath\\pdf\\徐佩-执行力培训感想.pdf");
//                if (!file.exists()) {
//                    file.createNewFile();
//                }
//
//                FileOutputStream os = new FileOutputStream(file);
//                Document doc = new Document(Address);                    //Address是将要被转化的word文档
//                doc.save(os, SaveFormat.PDF);//支持DOC, DOCX, OOXML, RTF HTML, OpenDocument, PDF, EPUB, XPS, SWF 相互转换
//                System.out.println(file.getCanonicalPath());
//                long now = System.currentTimeMillis();
//            } catch (Exception e) {
//                e.printStackTrace();
//            }
//        } else {
//            System.out.println("转化失败");
//        }

    }

    public static void main(String[] args) {
//        doc2pdf("C:\\Users\\QW\\Desktop\\评估分析报告.docx");
//        System.out.println(System.getProperty("user.dir"));
//        InputStream stream1 = pdf.class.getClassLoader().getResourceAsStream("license.xml");
//        System.out.println("stream1：" + stream1);
//        String path = "performance-9.0.0-1009\\backend\\bin\\wordTopdf";
//        if(path.contains("bin")){
//            System.out.println(1111);
//        }else{
//            System.out.println(222);
//        }
//        File filepath = null;
//        try {
//            filepath = new File(ResourceUtils.getURL("").getPath());
//        } catch (FileNotFoundException e) {
//            e.printStackTrace();
//        }
//        String pathStr = filepath.getAbsolutePath();
//        String newPath = pathStr.substring(0, 2);
//        System.out.println("newPath>>>>>>>" + newPath);

        SimpleDateFormat sp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        // 2020-11-10 邓康欣 想定开始时间解析,以下都为C#解析逻辑
        Long startTime = 1683167752000L;
//        if (startTime > 4611686018427400000L) {
//            startTime -= 4611686018427400000L;
//        }
//        // 去除后四位的“0”，变成毫秒
//        startTime /= 10000;
//        // java中用的是unix时间戳，是从1970年开始计算毫秒数，因此减去公元元年到1970年之间的微秒数
//        startTime -= 62135596800000L;
//        System.out.println(startTime);
        Date date = new Date(startTime);

        System.out.println(sp.format(date));
    }
}
