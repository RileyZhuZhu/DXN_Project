package com.hsfw.pmbasicdata;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.hsfw.dbmodule.dao.base.GetBasicDataDao;
import com.hsfw.pmbasicdata.service.TreeDataService;
import org.apache.commons.lang3.ObjectUtils;
import org.dom4j.Document;
import org.dom4j.DocumentHelper;
import org.dom4j.Element;
import org.dom4j.io.OutputFormat;
import org.dom4j.io.XMLWriter;
import org.jasypt.encryption.StringEncryptor;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.io.File;
import java.io.FileOutputStream;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

@SpringBootTest
class PmBasicDataApplicationTests {
    @Autowired
    TreeDataService treeDataService;
    @Autowired
    GetBasicDataDao getBasicDataDao;
    @Autowired
    StringEncryptor encryptor;

    private static ObjectMapper JSONMAPPER = new ObjectMapper();

    @Test
    void contextLoads() {
        treeDataService.getTreeMenuByNodeID("-1","YES","baseTreeMenuList");
    }

/*
    @Test
    void testComponentData() {
        String[] tablenames = {"dataaircraftsignatures", "datashipsignatures", "datafacilitysignatures", "datasubmarinesignatures", "dataweaponsignatures", "datasatellitesignatures",
                "dataweaponwra", "dataweapondamageability", "datasensordetectability", "dataradarradiateopmodefeature", "datacommradiateopmodefeature", "datasensorelectronicreconnaissancerability",
                "datapropulsionperformance", "dataaircraftcodes", "datashipcodes", "datasubmarinecodes", "dataweaponcodes", "datasensorcodes", "datasatellitecodes",
                "datacommcapabilities", "datasensorcapabilities", "datasensorfrequencyilluminate", "datasensorfrequencysearchandtrack", "dataweapontargets", "dataaircrafttargets"};

         String[] tablenames = {"dataaircraft", "dataship", "datasubmarine", "datafacility", "datasatellite", "dataweapon",
        "datasensor", "datacomm", "datapropulsion", "datawarhead", "datamagazine", "dataloadout", "datamount", "enumloadoutmissionprofile",
        "datasatelliteorbits"};

        try {

            Document document = DocumentHelper.createDocument();
            Element rootElement = document.addElement("内容");

            Element eachElement = rootElement.addElement("property");
            eachElement.addAttribute("name", "tableData");
            Element typeElement = eachElement.addElement("map");
            for (int i=0; i<tablenames.length; i++) {
                Element entryElement = typeElement.addElement("entry")
                        .addAttribute("key", tablenames[i]);

                List<HashMap<String, Object>> configData = getBasicDataDao.getOverallField(tablenames[i]);
                Element listElement = entryElement.addElement("list");
                configData.forEach(eachConfig -> {
                    Element mapElement = listElement.addElement("map");
                    for (Map.Entry<String, Object> entry : eachConfig.entrySet()) {
                        if (ObjectUtils.isNotEmpty(entry.getValue())) {
                            mapElement.addElement("entry")
                                    .addAttribute("key", entry.getKey())
                                    .addAttribute("value", String.valueOf(entry.getValue()));
                        }
                    }

                });
            }

            OutputFormat format = OutputFormat.createPrettyPrint();设置生成xml格式
            format.setEncoding("UTF-8");
            File file = new File("D://generate.xml");
            XMLWriter writer = new XMLWriter(new FileOutputStream(file), format);
            设置是否转义，默认使用转义字符
            writer.setEscapeText(false);
            writer.write(document);
            writer.close();
        }catch (Exception e){
            e.printStackTrace();
        }
    }
        */

    /*@Test
    void testComponentData() {

        try {

            Document document = DocumentHelper.createDocument();
            Element rootElement = document.addElement("内容");

            Element eachElement = rootElement.addElement("property");
            eachElement.addAttribute("name", "tableNameData");
            Element typeElement = eachElement.addElement("map");
            List<Map<String, String>> configData = getBasicDataDao.getTableTranslate();
            for (int i=0; i<configData.size(); i++) {
                Map<String, String> eachMap = configData.get(i);
                Element entryElement = typeElement.addElement("entry")
                        .addAttribute("key", eachMap.get("tablename"));

                Element listElement = entryElement.addElement("map");
                Element entry1Element = listElement.addElement("entry")
                        .addAttribute("key", "typecode")
                        .addAttribute("value", eachMap.get("typecode"));
                Element entry2Element = listElement.addElement("entry")
                        .addAttribute("key", "translate")
                        .addAttribute("value", eachMap.get("translate"));
            }

            // 设置生成xml格式
            OutputFormat format = OutputFormat.createPrettyPrint();
            format.setEncoding("UTF-8");
            File file = new File("D://generate.xml");
            XMLWriter writer = new XMLWriter(new FileOutputStream(file), format);
            //设置是否转义，默认使用转义字符
            writer.setEscapeText(false);
            writer.write(document);
            writer.close();
        }catch (Exception e){
            e.printStackTrace();
        }
    }*/
    @Test
    public void testProtected() {
        System.out.println(System.currentTimeMillis());

        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        try {
            Date date = simpleDateFormat.parse("2023-06-07 14:04:00");
            long ts = date.getTime();
            System.out.println(ts);
            String s = encryptor.encrypt(String.valueOf(ts));
            String s2 = encryptor.encrypt(String.valueOf(System.currentTimeMillis()));
            System.out.println("failure>>>>>>"+ s);
            System.out.println("effective>>>>>>"+ s2);
//            String dm = encryptor.decrypt("Jakbw397uVsNDq2wg/wioqfffG9jvDuY");
//            System.out.println(dm);
        } catch (ParseException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        System.out.println(System.currentTimeMillis());

        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        try {
            Date date = simpleDateFormat.parse("2023-06-07 14:04:00");
            long ts = date.getTime();
            System.out.println(ts);
            String fromat = simpleDateFormat.format(date);
            System.out.println(fromat);

        } catch (ParseException e) {
            e.printStackTrace();
        }
    }

    public static void read() {
        final List list = new ArrayList();

    }
}
