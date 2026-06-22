package com.hsfw.pmbasicdata;

import com.hsfw.dbmodule.dao.base.UpdateBasicDataDao;
import com.hsfw.dbmodule.dao.efficiencyAnaly.ExperResultAnalyDao;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

@SpringBootTest
public class imageTests {
    @Autowired
    UpdateBasicDataDao updateBasicDataDao;
    @Autowired
    ExperResultAnalyDao experResultAnalyDao;

    private int rows = 2000;

    @Test
    void test1() {
        File file = new File("C:\\Users\\QW\\Desktop\\DB300");
        String[] fileList = file.list();
        for (int i = 0; i < fileList.length; i++) {
            File files = new File(fileList[i]);
            String id = files.getName().substring(files.getName().indexOf("_")+1,files.getName().indexOf("."));
            String type = files.getName().substring(0,files.getName().indexOf("_")).toLowerCase();
            byte[] image = getImgStr(file.getAbsolutePath() +"\\" + files.getName());

            if("aircraft".equals(type)){
                updateBasicDataDao.updateImageById("aircraftimage", id, image,"admin");
            }
            if("facility".equals(type)){
                updateBasicDataDao.updateImageById("facilityimage", id, image,"admin");
            }
            if("satellite".equals(type)){
                updateBasicDataDao.updateImageById("satelliteimage", id, image,"admin");
            }
            if("ship".equals(type)){
                updateBasicDataDao.updateImageById("shipimage", id, image,"admin");
            }
            if("submarine".equals(type)){
                updateBasicDataDao.updateImageById("submarineimage", id, image,"admin");
            }
            if("weapon".equals(type)){
                updateBasicDataDao.updateImageById("weaponimage", id, image,"admin");
            }
        }

    }
    @Test
    void test2(){
        List<String> list = new ArrayList<>();
//        list.add("commdeviceradiateoptypefeature");
//        list.add("contactdetectionrecordsandsensereport");
//        list.add("contactpositions");
//        list.add("decoytowed");
//        list.add("detectingstatus");
//        list.add("engagementcycle");
//        list.add("finishorderbattle");
//        list.add("fuelconsumed");
//        list.add("fueltransfer");
//        list.add("infoearea");
//        list.add("initorderbattle");
//        list.add("initrangeanalysis");
//        list.add("playtime");
//        list.add("sensordetectionattempt");
//        list.add("sidespoints");
//        list.add("unitloadoutweapons");
//        list.add("unitmission");
//        list.add("unitmountweapons");
//        list.add("unitpositions");
//        list.add("unitsensors");
//        list.add("weaponendgame");
//        list.add("weaponfired");
//        for (int i = 0; i < list.size(); i++) {
//            int a = experResultAnalyDao.existTable(list.get(i)+"_1");
//            if(a > 0){
//                experResultAnalyDao.dropTable(list.get(i)+"_1");
//                experResultAnalyDao.createTable(list.get(i)+"_1");
//            }else{
//                experResultAnalyDao.createTable(list.get(i)+"_1");
//            }
//        }
    }

    public static byte[] getImgStr(String imgFile){
        InputStream in = null;
        byte[] data = null;
        try {
            in = new FileInputStream(imgFile);
            data = new byte[in.available()];
            in.read(data);
            in.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
       return data;
    }

    public void setRows(int rows) {
        this.rows = rows;
    }

    public int getRows() {
        return rows;
    }
}
