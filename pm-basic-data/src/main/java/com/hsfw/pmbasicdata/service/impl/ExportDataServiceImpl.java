package com.hsfw.pmbasicdata.service.impl;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.hsfw.dbmodule.dao.base.component.*;
import com.hsfw.dbmodule.dao.base.entity.*;
import com.hsfw.dbmodule.dao.base.linetable.aircraft.*;
import com.hsfw.dbmodule.dao.base.linetable.comm.DatacommcapabilitiesMapper;
import com.hsfw.dbmodule.dao.base.linetable.comm.DatacommdirectorsMapper;
import com.hsfw.dbmodule.dao.base.linetable.comm.DatacommextendattributeMapper;
import com.hsfw.dbmodule.dao.base.linetable.facility.*;
import com.hsfw.dbmodule.dao.base.linetable.loadout.DataloadoutweaponsMapper;
import com.hsfw.dbmodule.dao.base.linetable.magazine.DatamagazineweaponsMapper;
import com.hsfw.dbmodule.dao.base.linetable.mount.*;
import com.hsfw.dbmodule.dao.base.linetable.propulsion.DatapropulsionperformanceMapper;
import com.hsfw.dbmodule.dao.base.linetable.satellite.DatasatellitecodesMapper;
import com.hsfw.dbmodule.dao.base.linetable.satellite.DatasatellitecommsMapper;
import com.hsfw.dbmodule.dao.base.linetable.satellite.DatasatellitesensorsMapper;
import com.hsfw.dbmodule.dao.base.linetable.satellite.DatasatellitesignaturesMapper;
import com.hsfw.dbmodule.dao.base.linetable.sensor.*;
import com.hsfw.dbmodule.dao.base.linetable.ship.*;
import com.hsfw.dbmodule.dao.base.linetable.submarine.*;
import com.hsfw.dbmodule.dao.base.linetable.weapon.*;
import com.hsfw.dbmodule.entity.base.component.Datacomm;
import com.hsfw.dbmodule.entity.base.component.Datasensor;
import com.hsfw.dbmodule.entity.base.component.Datawarhead;
import com.hsfw.dbmodule.entity.base.component.Dataweaponrecord;
import com.hsfw.dbmodule.entity.base.entitymodel.*;
import com.hsfw.dbmodule.entity.base.linetable.aircraft.*;
import com.hsfw.dbmodule.entity.base.linetable.comm.Datacommcapabilities;
import com.hsfw.dbmodule.entity.base.linetable.comm.Datacommdirectors;
import com.hsfw.dbmodule.entity.base.linetable.comm.Datacommradiateopmodefeature;
import com.hsfw.dbmodule.entity.base.linetable.facility.*;
import com.hsfw.dbmodule.entity.base.linetable.loadout.Dataloadoutweapons;
import com.hsfw.dbmodule.entity.base.linetable.magazine.Datamagazineweapons;
import com.hsfw.dbmodule.entity.base.linetable.mount.*;
import com.hsfw.dbmodule.entity.base.linetable.propulsion.Datapropulsionperformance;
import com.hsfw.dbmodule.entity.base.linetable.satellite.Datasatellitecodes;
import com.hsfw.dbmodule.entity.base.linetable.satellite.Datasatellitecomms;
import com.hsfw.dbmodule.entity.base.linetable.satellite.Datasatellitesensors;
import com.hsfw.dbmodule.entity.base.linetable.satellite.Datasatellitesignatures;
import com.hsfw.dbmodule.entity.base.linetable.sensor.*;
import com.hsfw.dbmodule.entity.base.linetable.ship.*;
import com.hsfw.dbmodule.entity.base.linetable.submarine.*;
import com.hsfw.dbmodule.entity.base.linetable.weapon.*;
import com.hsfw.pmbasicdata.service.*;
import com.hsfw.pmbasicdata.utils.SystemUtils;
import org.dom4j.DocumentHelper;
import org.dom4j.Element;
import org.dom4j.io.OutputFormat;
import org.dom4j.io.XMLWriter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;
import org.springframework.util.ResourceUtils;
import org.springframework.util.StringUtils;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.*;

@Service
public class ExportDataServiceImpl implements ExportDataService {
    /*飞机的mapper*/
    @Autowired
    private DataaircraftMapper dataaircraftMapper;
    @Autowired
    private DataaircraftsensorsMapper dataaircraftsensorsMapper;
    @Autowired
    private DataaircraftcodesMapper dataaircraftcodesMapper;
    @Autowired
    private DataaircraftcommsMapper dataaircraftcommsMapper;
    @Autowired
    private DataaircraftfuelMapper dataaircraftfuelMapper;
    @Autowired
    private DataaircraftloadoutsMapper dataaircraftloadoutsMapper;
    @Autowired
    private DataaircraftmountsMapper dataaircraftmountsMapper;
    @Autowired
    private DataaircraftpropulsionMapper dataaircraftpropulsionMapper;
    @Autowired
    private DataaircraftsignaturesMapper dataaircraftsignaturesMapper;
    @Autowired
    private DatahostairaircraftfacilitiesMapper datahostairaircraftfacilitiesMapper;

    /*水面舰艇的mapper*/
    @Autowired
    private DatashipMapper datashipMapper;
    @Autowired
    private DatashipaircraftfacilitiesMapper datashipaircraftfacilitiesMapper;
    @Autowired
    private DatashipcodesMapper datashipcodesMapper;
    @Autowired
    private DatashipcommsMapper datashipcommsMapper;
    @Autowired
    private DatashipdockingfacilitiesMapper datashipdockingfacilitiesMapper;
    @Autowired
    private DatashipfuelMapper datashipfuelMapper;
    @Autowired
    private DatashipmagazinesMapper datashipmagazinesMapper;
    @Autowired
    private DatashipmountsMapper datashipmountsMapper;
    @Autowired
    private DatashippropulsionMapper datashippropulsionMapper;
    @Autowired
    private DatashipsensorsMapper datashipsensorsMapper;
    @Autowired
    private DatashipsignaturesMapper datashipsignaturesMapper;

    /*潜艇的mapper*/
    @Autowired
    private DatasubmarineMapper datasubmarineMapper;
    @Autowired
    private DatasubmarineaircraftfacilitiesMapper datasubmarineaircraftfacilitiesMapper;
    @Autowired
    private DatasubmarinecodesMapper datasubmarinecodesMapper;
    @Autowired
    private DatasubmarinecommsMapper datasubmarinecommsMapper;
    @Autowired
    private DatasubmarinedockingfacilitiesMapper datasubmarinedockingfacilitiesMapper;
    @Autowired
    private DatasubmarinefuelMapper datasubmarinefuelMapper;
    @Autowired
    private DatasubmarinemagazinesMapper datasubmarinemagazinesMapper;
    @Autowired
    private DatasubmarinemountsMapper datasubmarinemountsMapper;
    @Autowired
    private DatasubmarinepropulsionMapper datasubmarinepropulsionMapper;
    @Autowired
    private DatasubmarinesensorsMapper datasubmarinesensorsMapper;
    @Autowired
    private DatasubmarinesignaturesMapper datasubmarinesignaturesMapper;

    /*地面兵力与设施*/
    @Autowired
    private DatafacilityMapper datafacilityMapper;
    @Autowired
    private DatafacilityaircraftfacilitiesMapper datafacilityaircraftfacilitiesMapper;
    @Autowired
    private DatafacilitycommsMapper datafacilitycommsMapper;
    @Autowired
    private DatafacilitydockingfacilitiesMapper datafacilitydockingfacilitiesMapper;
    @Autowired
    private DatafacilityfuelMapper datafacilityfuelMapper;
    @Autowired
    private DatafacilitymagazinesMapper datafacilitymagazinesMapper;
    @Autowired
    private DatafacilitymountsMapper datafacilitymountsMapper;
    @Autowired
    private  DatafacilitysensorsMapper datafacilitysensorsMapper;
    @Autowired
    private DatafacilitysignaturesMapper datafacilitysignaturesMapper;


    /*卫星*/
    @Autowired
    private DatasatelliteMapper datasatelliteMapper;
    @Autowired
    private DatasatellitesensorsMapper datasatellitesensorsMapper;
    @Autowired
    private DatasatellitecommsMapper datasatellitecommsMapper;
    @Autowired
    private DatasatellitesignaturesMapper datasatellitesignaturesMapper;
    @Autowired
    private DatasatellitecodesMapper datasatellitecodesMapper;

    /*武器*/
    @Autowired
    private DataweaponMapper dataweaponMapper;
    @Autowired
    private DataweaponcodesMapper dataweaponcodesMapper;
    @Autowired
    private DataweaponcommsMapper dataweaponcommsMapper;
    @Autowired
    private DataweapondirectorsMapper dataweapondirectorsMapper;
    @Autowired
    private DataweaponfuelMapper dataweaponfuelMapper;
    @Autowired
    private DataweaponpropulsionMapper dataweaponpropulsionMapper;
    @Autowired
    private DataweaponsensorsMapper dataweaponsensorsMapper;
    @Autowired
    private DataweaponsignaturesMapper dataweaponsignaturesMapper;
    @Autowired
    private DataweapontargetsMapper dataweapontargetsMapper;
    @Autowired
    private DataweaponwarheadsMapper dataweaponwarheadsMapper;
    @Autowired
    private DataweaponwraMapper dataweaponwraMapper;
    @Autowired
    private DataweaponrecordMapper dataweaponrecordMapper;

    /*传感器*/
    @Autowired
    private DatasensorcodesMapper datasensorcodesMapper;
    @Autowired
    private DatasensorcapabilitiesMapper datasensorcapabilitiesMapper;
    @Autowired
    private DatasensorfrequencyilluminateMapper datasensorfrequencyilluminateMapper;
    @Autowired
    private DatasensorfrequencysearchandtrackMapper datasensorfrequencysearchandtrackMapper;

    /*挂架、挂载方案*/
    @Autowired
    private DatamountweaponsMapper datamountweaponsMapper;
    @Autowired
    private DataloadoutweaponsMapper dataloadoutweaponsMapper;
    @Autowired
    private DatamagazineweaponsMapper datamagazineweaponsMapper;

    /*组件*/
    @Autowired
    private DatasensorMapper datasensorMapper;
    @Autowired
    private DatamountMapper datamountMapper;
    @Autowired
    private DataloadoutMapper dataloadoutMapper;
    @Autowired
    private DatacommMapper datacommMapper;
    @Autowired
    private DatapropulsionMapper datapropulsionMapper;
    @Autowired
    private DatafuelMapper datafuelMapper;
    @Autowired
    private DataaircraftfacilityMapper dataaircraftfacilityMapper;
    @Autowired
    private DatamagazineMapper datamagazineMapper;
    @Autowired
    private DatadockingfacilityMapper datadockingfacilityMapper;
    @Autowired
    private DatawarheadMapper datawarheadMapper;
    @Autowired
    private DatasensordetectabilityMapper datasensordetectabilityMapper;
    @Autowired
    private DataradarradiateopmodefeatureMapper dataradarradiateopmodefeatureMapper;
    @Autowired
    private DatacommcapabilitiesMapper datacommcapabilitiesMapper;
    @Autowired
    private DatacommdirectorsMapper datacommdirectorsMapper;
    @Autowired
    private DatacommextendattributeMapper datacommextendattributeMapper;
    @Autowired
    private DatapropulsionperformanceMapper datapropulsionperformanceMapper;
    @Autowired
    private DatamountsensorsMapper datamountsensorsMapper;
    @Autowired
    private DatamountcommsMapper datamountcommsMapper;
    @Autowired
    private DatamountdirectorsMapper datamountdirectorsMapper;
    @Autowired
    private DatamountmagazineweaponsMapper datamountmagazineweaponsMapper;
    @Autowired
    private DatasensorelectronicreconnaissancerabilityMapper datasensorelectronicreconnaissancerabilityMapper;

    /*service 的自动注入*/
    @Autowired
    private DataaircraftwarheadsMapper dataaircraftwarheadsMapper;
    @Autowired
    private DataaircrafttargetsMapper dataaircrafttargetsMapper;
    @Autowired
    private DataweapondamageabilityMapper dataweapondamageabilityMapper;
    @Autowired
    private DatasensorgroupMapper datasensorgroupMapper;

    private static ObjectMapper JSONMAPPER = new ObjectMapper();
    @Autowired
    SystemUtils systemUtils;
    /**
     * @author 徐佩
     * @date 20210316
     * @description 生成装备XML文件
     * @param data 前台传递的数据（选中的实体）
     */
    public File generateEquipXmlFile(String data){
        File file = null;
        List<HashMap<String, Object>> mData = new ArrayList<>();
        try {
            mData = JSONMAPPER.readValue(data, ArrayList.class);
        } catch (IOException e) {
            e.printStackTrace();
        }
        try {
            org.dom4j.Document document = createEquipXmlDocument(mData);

            OutputFormat format = OutputFormat.createPrettyPrint();/*设置生成xml格式*/
            format.setEncoding("UTF-8");

            File path = new File(ResourceUtils.getURL("").getPath());
            String pathStr = path.getAbsolutePath();
            boolean isWindows = systemUtils.isWindows();
            boolean isKylin = systemUtils.isKylinOS();
            if(isWindows){
                pathStr = pathStr.replace("\\target\\classes", "");
                file = new File(pathStr+"\\EquipmentData.xml");
            }
            if(isKylin){
                pathStr = pathStr.replace("/target/classes", "");
                file = new File(pathStr+"/EquipmentData.xml");
            }
            XMLWriter writer = new XMLWriter(new FileOutputStream(file), format);
            /*设置是否转义，默认使用转义字符*/
            writer.setEscapeText(false);
            writer.write(document);
            writer.close();
        }catch (Exception e){
            e.printStackTrace();
        }
        return file;
    }
    /**
     * @author 徐佩
     * @date 20210316
     * @description 创建装备XML文件的document对象
     * @param data 选中的实体数据
     * @return XML文件的document对象
     */
    public org.dom4j.Document createEquipXmlDocument(List<HashMap<String, Object>> data) {
        org.dom4j.Document document = DocumentHelper.createDocument();
        org.dom4j.Element root = document.addElement("data");

        Set<String> shipSet = new HashSet<>();
        Set<String> aircraftSet = new HashSet<>();
        Set<String> submarineSet = new HashSet<>();
        Set<String> facilitySet = new HashSet<>();
        Set<String> satelliteSet = new HashSet<>();
        Set<String> weaponSet = new HashSet<>();

        for(HashMap<String, Object> eachData : data){
            String type = eachData.get("group").toString();
            String guid = eachData.get("guid").toString();
            if(type.equals("飞机")){
                aircraftSet.add(guid);
            }else if(type.equals("水面舰艇")){
                shipSet.add(guid);
            }else if(type.equals("潜艇")){
                submarineSet.add(guid);
            }else if(type.equals("地面兵力与设施")){
                facilitySet.add(guid);
            }else if(type.equals("卫星")){
                satelliteSet.add(guid);
            }else if(type.equals("武器")){
                weaponSet.add(guid);
            }
        }

        if(aircraftSet.size() > 0){
            Iterator<String> aircraftIterator = aircraftSet.iterator();
            while(aircraftIterator.hasNext()){
                org.dom4j.Element aircraft = root.addElement("aircraft");
                String eachGuid = aircraftIterator.next();
                /*总体数据 对应到枚举表的列为代号，比如 1001*/
                Dataaircraft d = dataaircraftMapper.selectByPrimaryKey(eachGuid);
                // 总体数据
                HashMap<String, String> overallData = getText(d);
                aircraft.addElement("overallDataColumn").setText(overallData.get("column"));
                aircraft.addElement("overallDataValue").setText(overallData.get("value"));
                /*增加实体属性*/
                aircraft.addAttribute("GUID", eachGuid);
                aircraft.addAttribute("ID", d.getId().toString());

                /*组件的总体数据*/
                org.dom4j.Element component = aircraft.addElement("component");

                List<Dataaircraftsensors> ds = dataaircraftsensorsMapper.selectByPrimaryKey(eachGuid);
                addElement(component, "sensor", ds, datasensorMapper, 0); /*增加传感器的关系表数据*/

                List<Dataaircraftmounts> dm = dataaircraftmountsMapper.selectByPrimaryKey(eachGuid);
                addElement(component, "mount", dm, datamountMapper, 0);

                List<Dataaircraftloadouts> dl = dataaircraftloadoutsMapper.selectByPrimaryKey(eachGuid);
                addElement(component, "loadout", dl, dataloadoutMapper, 0);

                List<Dataaircraftcomms> dc = dataaircraftcommsMapper.selectByPrimaryKey(eachGuid);
                addElement(component, "comm", dc, datacommMapper, 0);

                List<Dataaircraftsignatures> dsig = dataaircraftsignaturesMapper.selectByPrimaryKey(eachGuid);
                addElement(component, "signature", dsig, dataaircraftsignaturesMapper, 0); /*无组件的总体数据*/

                List<Dataaircraftcodes> dcode = dataaircraftcodesMapper.selectByPrimaryKey(eachGuid);
                addElement(component, "code", dcode, dataaircraftcodesMapper, 0);/*无组件的总体数据*/

                List<Dataaircraftpropulsion> dp = dataaircraftpropulsionMapper.selectByPrimaryKey(eachGuid);
                addElement(component, "propulsion", dp, datapropulsionMapper, 0);

                List<Dataaircraftfuel> df = dataaircraftfuelMapper.selectByPrimaryKey(eachGuid);
                addElement(component, "fuel", df, datafuelMapper, 0);

                List<Dataaircrafttargets> wt = dataaircrafttargetsMapper.selectByPrimaryKey(eachGuid);
                addElement(component, "target", wt, dataaircrafttargetsMapper, 0);

                List<Dataaircraftwarheads> ww = dataaircraftwarheadsMapper.selectByPrimaryKey(eachGuid);
                addElement(component, "warhead", ww, datawarheadMapper, 0);

                List<Datahostairaircraftfacilities> dh = datahostairaircraftfacilitiesMapper.selectByPrimaryKey(eachGuid);
                addElement(component, "aircraftfacility", dh, dataaircraftfacilityMapper, 0);
            }
        }

        if(shipSet.size() > 0){
            Iterator<String> shipIterator = shipSet.iterator();
            while (shipIterator.hasNext()){
                org.dom4j.Element ship = root.addElement("ship");
                String eachGuid = shipIterator.next();
                ship.addAttribute("GUID", eachGuid);
                /*总体数据*/
                Dataship d = datashipMapper.selectByPrimaryKey(eachGuid);
                HashMap<String, String> overallData = getText(d);
                ship.addElement("overallDataColumn").setText(overallData.get("column"));
                ship.addElement("overallDataValue").setText(overallData.get("value"));

                ship.addAttribute("ID", d.getId().toString());

                org.dom4j.Element component = ship.addElement("component");

                List<Datashipsensors> ds = datashipsensorsMapper.selectByPrimaryKey(eachGuid);
                addElement(component, "sensor", ds, datasensorMapper, 0);

                List<Datashipaircraftfacilities> dsa = datashipaircraftfacilitiesMapper.selectByPrimaryKey(eachGuid);
                addElement(component, "aircraftfacility", dsa, dataaircraftfacilityMapper, 0);

                List<Datashipmounts> sm = datashipmountsMapper.selectByPrimaryKey(eachGuid);
                addElement(component, "mount", sm, datamountMapper, 0);

                List<Datashipmagazines> sma = datashipmagazinesMapper.selectByPrimaryKey(eachGuid);
                addElement(component, "magazine", sma, datamagazineMapper, 0);

                List<Datashipcomms> sc = datashipcommsMapper.selectByPrimaryKey(eachGuid);
                addElement(component, "comm", sc, datacommMapper, 0);

                List<Datashipsignatures> ss = datashipsignaturesMapper.selectByPrimaryKey(eachGuid);
                addElement(component, "signature", ss, datashipsignaturesMapper, 0);

                List<Datashipcodes> scode = datashipcodesMapper.selectByPrimaryKey(eachGuid);
                addElement(component, "code", scode, datashipcodesMapper, 0);

                List<Datashippropulsion> sp = datashippropulsionMapper.selectByPrimaryKey(eachGuid);
                addElement(component, "propulsion", sp, datapropulsionMapper, 0);

                List<Datashipfuel> df = datashipfuelMapper.selectByPrimaryKey(eachGuid);
                addElement(component, "fuel", df, datafuelMapper, 0);

                List<Datashipdockingfacilities> sd = datashipdockingfacilitiesMapper.selectByPrimaryKey(eachGuid);
                addElement(component, "dockingfacility", sd, datadockingfacilityMapper, 0);

            }
        }

        if(submarineSet.size() > 0){
            Iterator<String> submarineIterator = submarineSet.iterator();
            while (submarineIterator.hasNext()){
                org.dom4j.Element submarine = root.addElement("submarine");
                String eachGuid = submarineIterator.next();
                submarine.addAttribute("GUID", eachGuid);
                /*总体数据*/
                Datasubmarine d = datasubmarineMapper.selectByPrimaryKey(eachGuid);
                HashMap<String, String> overallData = getText(d);
                submarine.addElement("overallDataColumn").setText(overallData.get("column"));
                submarine.addElement("overallDataValue").setText(overallData.get("value"));

                submarine.addAttribute("ID", d.getId().toString());

                org.dom4j.Element component = submarine.addElement("component");

                List<Datasubmarinesensors> ds = datasubmarinesensorsMapper.selectByPrimaryKey(eachGuid);
                addElement(component, "sensor", ds, datasensorMapper, 0);

                List<Datasubmarineaircraftfacilities> dsa = datasubmarineaircraftfacilitiesMapper.selectByPrimaryKey(eachGuid);
                addElement(component, "aircraftfacility", dsa, dataaircraftfacilityMapper, 0);

                List<Datasubmarinemounts> sm = datasubmarinemountsMapper.selectByPrimaryKey(eachGuid);
                addElement(component, "mount", sm, datamountMapper, 0);

                List<Datasubmarinemagazines> sma = datasubmarinemagazinesMapper.selectByPrimaryKey(eachGuid);
                addElement(component, "magazine", sma, datamagazineMapper, 0);

                List<Datasubmarinecomms> sc = datasubmarinecommsMapper.selectByPrimaryKey(eachGuid);
                addElement(component, "comm", sc, datacommMapper, 0);

                List<Datasubmarinesignatures> ss = datasubmarinesignaturesMapper.selectByPrimaryKey(eachGuid);
                addElement(component, "signature", ss, datasubmarinesignaturesMapper, 0);

                List<Datasubmarinecodes> scode = datasubmarinecodesMapper.selectByPrimaryKey(eachGuid);
                addElement(component, "code", scode, datasubmarinecodesMapper, 0);

                List<Datasubmarinepropulsion> sp = datasubmarinepropulsionMapper.selectByPrimaryKey(eachGuid);
                addElement(component, "propulsion", sp, datapropulsionMapper, 0);

                List<Datasubmarinefuel> df = datasubmarinefuelMapper.selectByPrimaryKey(eachGuid);
                addElement(component, "fuel", df, datafuelMapper, 0);

                List<Datasubmarinedockingfacilities> sd = datasubmarinedockingfacilitiesMapper.selectByPrimaryKey(eachGuid);
                addElement(component, "dockingfacility", sd, datadockingfacilityMapper, 0);
            }
        }

        if(facilitySet.size() > 0){
            Iterator<String> facilityIterator = facilitySet.iterator();
            while (facilityIterator.hasNext()){
                org.dom4j.Element facility = root.addElement("facility");
                String eachGuid = facilityIterator.next();

                facility.addAttribute("GUID", eachGuid);
                /*总体数据*/
                Datafacility d = datafacilityMapper.selectByPrimaryKey(eachGuid);
                HashMap<String, String> overallData = getText(d);
                facility.addElement("overallDataColumn").setText(overallData.get("column"));
                facility.addElement("overallDataValue").setText(overallData.get("value"));

                facility.addAttribute("ID", d.getId().toString());

                org.dom4j.Element component = facility.addElement("component");

                List<Datafacilitysensors> ds = datafacilitysensorsMapper.selectByPrimaryKey(eachGuid);
                addElement(component, "sensor", ds, datasensorMapper, 0);

                List<Datafacilityaircraftfacilities> dsa = datafacilityaircraftfacilitiesMapper.selectByPrimaryKey(eachGuid);
                addElement(component, "aircraftfacility", dsa, dataaircraftfacilityMapper, 0);

                List<Datafacilitymounts> sm = datafacilitymountsMapper.selectByPrimaryKey(eachGuid);
                addElement(component, "mount", sm, datamountMapper, 0);

                List<Datafacilitymagazines> sma = datafacilitymagazinesMapper.selectByPrimaryKey(eachGuid);
                addElement(component, "magazine", sma, datamagazineMapper, 0);

                List<Datafacilitycomms> sc = datafacilitycommsMapper.selectByPrimaryKey(eachGuid);
                addElement(component, "comm", sc, datacommMapper, 0);

                List<Datafacilitysignatures> ss = datafacilitysignaturesMapper.selectByPrimaryKey(eachGuid);
                addElement(component, "signature", ss, datafacilitysignaturesMapper, 0);

                List<Datafacilityfuel> df = datafacilityfuelMapper.selectByPrimaryKey(eachGuid);
                addElement(component, "fuel", df, datafuelMapper, 0);

                List<Datafacilitydockingfacilities> sd = datafacilitydockingfacilitiesMapper.selectByPrimaryKey(eachGuid);
                addElement(component, "dockingfacility", sd, datadockingfacilityMapper, 0);
            }
        }

        if(satelliteSet.size() > 0){
            Iterator<String> satelliteIterator = satelliteSet.iterator();
            while (satelliteIterator.hasNext()){
                org.dom4j.Element satellite = root.addElement("satellite");
                String eachGuid = satelliteIterator.next();

                satellite.addAttribute("GUID", eachGuid);
                /*总体数据*/
                Datasatellite d = datasatelliteMapper.selectByPrimaryKey(eachGuid);
                HashMap<String, String> overallData = getText(d);
                satellite.addElement("overallDataColumn").setText(overallData.get("column"));
                satellite.addElement("overallDataValue").setText(overallData.get("value"));

                satellite.addAttribute("ID", d.getId().toString());

                org.dom4j.Element component = satellite.addElement("component");

                List<Datasatellitesensors> ds = datasatellitesensorsMapper.selectByPrimaryKey(eachGuid);
                addElement(component, "sensor", ds, datasensorMapper, 0);

                List<Datasatellitecomms> sc = datasatellitecommsMapper.selectByPrimaryKey(eachGuid);
                addElement(component, "comm", sc, datacommMapper, 0);

                List<Datasatellitesignatures> ss = datasatellitesignaturesMapper.selectByPrimaryKey(eachGuid);
                addElement(component, "signature", ss, datasatellitesignaturesMapper, 0);

                List<Datasatellitecodes> scode = datasatellitecodesMapper.selectByPrimaryKey(eachGuid);
                addElement(component, "code", scode, datasatellitecodesMapper, 0);
            }
        }

        if(weaponSet.size() > 0){
            Iterator<String> weaponIterator = weaponSet.iterator();
            while (weaponIterator.hasNext()){
                org.dom4j.Element weapon = root.addElement("weapon");
                String eachGuid = weaponIterator.next();

                weapon.addAttribute("GUID", eachGuid);
                /*总体数据*/
                Dataweapon d = dataweaponMapper.selectRawByPrimaryKey(eachGuid);
                HashMap<String, String> overallData = getText(d);
                weapon.addElement("overallDataColumn").setText(overallData.get("column"));
                weapon.addElement("overallDataValue").setText(overallData.get("value"));

                weapon.addAttribute("ID", d.getId().toString());

                org.dom4j.Element component = weapon.addElement("component");

                List<Dataweaponsensors> ds = dataweaponsensorsMapper.selectByPrimaryKey(eachGuid);
                addElement(component, "sensor", ds, datasensorMapper, 0);

                List<Dataweaponcomms> sc = dataweaponcommsMapper.selectByPrimaryKey(eachGuid);
                addElement(component, "comm", sc, datacommMapper, 0);

                List<Dataweaponsignatures> ss = dataweaponsignaturesMapper.selectByPrimaryKey(eachGuid);
                addElement(component, "signature", ss, dataweaponsignaturesMapper, 0);

                List<Dataweaponcodes> scode = dataweaponcodesMapper.selectByPrimaryKey(eachGuid);
                addElement(component, "code", scode, dataweaponcodesMapper, 0);

                List<Dataweaponpropulsion> sp = dataweaponpropulsionMapper.selectByPrimaryKey(eachGuid);
                addElement(component, "propulsion", sp, datapropulsionMapper, 0);

                List<Dataweaponfuel> df = dataweaponfuelMapper.selectByPrimaryKey(eachGuid);
                addElement(component, "fuel", df, datafuelMapper, 0);

                List<Dataweapontargets> wt = dataweapontargetsMapper.selectByPrimaryKey(eachGuid);
                addElement(component, "target", wt, dataweapontargetsMapper, 0);

                List<Dataweaponwarheads> ww = dataweaponwarheadsMapper.selectByPrimaryKey(eachGuid);
                addElement(component, "warhead", ww, datawarheadMapper, 0);

                List<Dataweapondirectors> wd = dataweapondirectorsMapper.selectByPrimaryKey(eachGuid);
                addElement(component, "director", wd, datasensorMapper, 0);

                List<Dataweaponwra> wwra = dataweaponwraMapper.selectByPrimaryKey(eachGuid);
                addElement(component, "wra", wwra, dataweaponwraMapper, 0);

                List<Dataweapondamageability> wda = dataweapondamageabilityMapper.selectRawByPrimaryKey(eachGuid);
                addElement(component, "damageability", wda, dataweapondamageabilityMapper, 0);
            }
        }

        return document;
    }

    /**
     * @author 徐佩
     * @date 20210316
     * @description 增加实体和组件关系Element、组件Element、组件的组件Element相关信息
     * @param componentElement 组件Element对象
     * @param componentName 组件名字
     * @param objectList 和实体相关联的组件数据
     * @param mapper 组件mapper对象
     * @param componentService 组件service对象
     */
    private <T, T1, T2> void addElement(org.dom4j.Element componentElement, String componentName, List<T> objectList, T1 mapper, T2 componentService){
        if(objectList.size() > 0){
            // 一种类别组件的总节点，如 sensors
            org.dom4j.Element oneTypeComponent = componentElement.addElement(componentName+"s");
            for(Object obj : objectList){
                // 该类别下的一个组件，如sensor
                org.dom4j.Element eachComponent = oneTypeComponent.addElement(componentName);
                // 实体和组件的关系表数据 或者 组件和组件的关系
                HashMap<String, String> relationshipData = getText(obj);
                eachComponent.addElement("relationshipColumn").setText(relationshipData.get("column"));
                eachComponent.addElement("relationshipValue").setText(relationshipData.get("value"));

                try{
                    if(componentService != null){
                        // 组件的情况, componentService为具体的service对象或者0
                        // 获取mapper接口的名字
                        String mapperClassName = mapper.getClass().getGenericInterfaces()[0].getTypeName();
                        if (mapperClassName.indexOf("code") == -1 &&  mapperClassName.indexOf("target") == -1 &&
                                mapperClassName.indexOf("wra") == -1 && mapperClassName.indexOf("signature") == -1 &&
                                mapperClassName.indexOf("damageability") == -1){
                            // 获得组件的componentId
                            Method getComponentGuid = obj.getClass().getMethod("getComponentguid");
                            String componentGuid = getComponentGuid.invoke(obj).toString();

                            Method method;
                            if("sensor".equals(componentName) || "comm".equals(componentName)
                                    || "loadout".equals(componentName) || "director".equals(componentName)){
                                // 去除1.852，获得原始值
                                method = mapper.getClass().getMethod("selectRawByPrimaryKey", String.class);
                            }else {
                                method = mapper.getClass().getMethod("selectByPrimaryKey",String.class);
                            }
                            // 调用mapper，执行方法,取该组件的总体数据
                            Object result = method.invoke(mapper ,componentGuid);
                            if(null != result){
                                // 增加组件属性，GUID
                                eachComponent.addAttribute("GUID", componentGuid);
                                // 增加组件属性，ID
                                Method getId = result.getClass().getMethod("getId");
                                String id = getId.invoke(result).toString();
                                eachComponent.addAttribute("ID", id);
                                if ("sensor".equals(componentName)) {
                                    // 传感器可能关联“真实”传感器
                                    this.addSesnorRealElement((Datasensor)result, eachComponent);
                                } else if ("warhead".equals(componentName)) {
                                    // 战斗部可能关联武器
                                    this.addWarheadRealElement((Datawarhead) result, eachComponent);
                                }

                                // 组件的总体数据
                                setComponentOverallData(eachComponent, result);
                                // 组件的组件
                                addComponentComponent(eachComponent, componentName, componentGuid);
                            } else {
                                // 冗余数据，数据库中不存在该组件
                                oneTypeComponent.remove(eachComponent);
                            }
                        }
                    } else {
                        // 组件的组件的情况
                        if("weaponrecord".equals(componentName) || "magazineweapon".equals(componentName) ||
                                "director".equals(componentName) || "comm".equals(componentName)
                                || "sensor".equals(componentName) || "sensorgroup".equals(componentName)){
                            // 获得组件的组件的componentId
                            Method getComponentGuid = obj.getClass().getMethod("getComponentguid");
                            String componentGuid = getComponentGuid.invoke(obj).toString();
                            // 该种情况都是链接到武器记录表
                            if("weaponrecord".equals(componentName) || "magazineweapon".equals(componentName)){
                                Dataweaponrecord dw = dataweaponrecordMapper.selectByPrimaryKey(componentGuid);
                                if(null != dw){
                                    // 增加组件属性，GUID、ID
                                    eachComponent.addAttribute("GUID", componentGuid);
                                    eachComponent.addAttribute("ID", dw.getId().toString());
                                    // 组件的总体数据
                                    setComponentOverallData(eachComponent, dw);
                                    // 武器表
                                    Dataweapon d = dataweaponMapper.selectRawByPrimaryKey(dw.getComponentguid());
                                    if(null != d){
                                        eachComponent.addAttribute("weaponGUID", d.getGuid());
                                        eachComponent.addAttribute("weaponID", d.getId().toString());
                                        HashMap<String, String> weaponOverallData = getText(d);
                                        eachComponent.addElement("weaponOverallDataColumn").setText(weaponOverallData.get("column"));
                                        eachComponent.addElement("weaponOverallDataValue").setText(weaponOverallData.get("value"));

                                        // 组件的组件, 这里传的componentGUID应该是武器的GUID
                                        addComponentComponent(eachComponent, "weapon", d.getGuid());
                                    }else {
                                        // 武器都不存在，武器记录这条数据也没存在的必要
                                        oneTypeComponent.remove(eachComponent);
                                    }
                                }else {
                                    // 冗余数据，数据库中不存在该组件
                                    oneTypeComponent.remove(eachComponent);
                                }
                            }else if("director".equals(componentName) || "sensor".equals(componentName)
                                    || "sensorgroup".equals(componentName)){
                                Datasensor ds = datasensorMapper.selectRawByPrimaryKey(componentGuid);
                                if(null != ds){
                                    eachComponent.addAttribute("GUID", componentGuid);
                                    eachComponent.addAttribute("ID", ds.getId().toString());
                                    setComponentOverallData(eachComponent, ds);
                                    addComponentComponent(eachComponent, componentName, componentGuid);
                                    // 传感器可能关联“真实”传感器
                                    this.addSesnorRealElement(ds, eachComponent);
                                }else {
                                    // 冗余数据，数据库中不存在该组件
                                    oneTypeComponent.remove(eachComponent);
                                }
                            }else if("comm".equals(componentName)){
                                Datacomm dc = datacommMapper.selectRawByPrimaryKey(componentGuid);
                                if(null != dc){
                                    eachComponent.addAttribute("GUID", componentGuid);
                                    eachComponent.addAttribute("ID", dc.getId().toString());
                                    setComponentOverallData(eachComponent, dc);
                                    addComponentComponent(eachComponent, "comm", componentGuid);
                                }else {
                                    // 冗余数据，数据库中不存在该组件
                                    oneTypeComponent.remove(eachComponent);
                                }
                            }
                        }
                    }
                }catch (Exception e){
                    e.printStackTrace();
                }
            }
        }
    }
    /**
     * @author 徐佩
     * @date 20210316
     * @description 增加组件的组件信息
     * @param eachComponent 组件Element对象
     * @param componentName 组件名字
     * @param componentGuid 组件GUID
     */
    private void addComponentComponent(org.dom4j.Element eachComponent, String componentName, String componentGuid){
        org.dom4j.Element eachCc = eachComponent.addElement("component");
        if(componentName.equals("sensor") || componentName.equals("director") || componentName.equals("sensorgroup")){
            List<Datasensorcodes> datasensorcodes = datasensorcodesMapper.selectByPrimaryKey(componentGuid);
            addElement(eachCc, "sensorCode", datasensorcodes, datasensorcodesMapper, null);

            List<Datasensorcapabilities> datasensorcapabilities = datasensorcapabilitiesMapper.selectByPrimaryKey(componentGuid);
            addElement(eachCc, "capability", datasensorcapabilities, datasensorcapabilitiesMapper, null);

            List<Datasensorfrequencyilluminate> dsf = datasensorfrequencyilluminateMapper.selectByPrimaryKey(componentGuid);
            addElement(eachCc, "frequencyilluminate", dsf, datasensorfrequencyilluminateMapper, null);

            List<Datasensorfrequencysearchandtrack> dfs = datasensorfrequencysearchandtrackMapper.selectByPrimaryKey(componentGuid);
            addElement(eachCc, "frequencysearchandtrack", dfs , datasensorfrequencysearchandtrackMapper, null);

            List<Datasensordetectability> dsd = datasensordetectabilityMapper.selectRawByPrimaryKey(componentGuid);
            addElement(eachCc, "sensorDetectAbility", dsd, datasensordetectabilityMapper, null);

            List<Dataradarradiateopmodefeature> drom = dataradarradiateopmodefeatureMapper.selectByPrimaryKey(componentGuid);
            addElement(eachCc, "radarRadiateFeature", drom, dataradarradiateopmodefeatureMapper, null);

            List<Datasensorelectronicreconnaissancerability> dse = datasensorelectronicreconnaissancerabilityMapper.selectById(componentGuid);
            addElement(eachCc, "sensorElectronicReconnaissancerAbility", dse, datasensorelectronicreconnaissancerabilityMapper, null);

            List<Datasensorgroup> dsg = datasensorgroupMapper.selectByPrimaryKey(componentGuid);
            addElement(eachCc, "sensorgroup", dsg, null, null);
        }else if(componentName.equals("comm")){
            List<Datacommcapabilities> dc = datacommcapabilitiesMapper.selectByPrimaryKey(componentGuid);
            addElement(eachCc, "capability", dc, datacommcapabilitiesMapper, null);

            List<Datacommdirectors> dcd = datacommdirectorsMapper.selectByPrimaryKey(componentGuid);
            addElement(eachCc, "director", dcd, null, null);

            List<Datacommradiateopmodefeature> dcr = datacommextendattributeMapper.selectByPrimaryKey(componentGuid);
            addElement(eachCc, "commRadiateFeature", dcr, datacommextendattributeMapper, null);
        }else if(componentName.equals("propulsion")){
            List<Datapropulsionperformance> dp = datapropulsionperformanceMapper.selectByPrimaryKey(componentGuid);
            addElement(eachCc, "performance", dp, datapropulsionperformanceMapper, null);
        }else if(componentName.equals("magazine")){
            List<Datamagazineweapons> dm = datamagazineweaponsMapper.selectByPrimaryKey(componentGuid);
            addElement(eachCc, "weaponrecord", dm, null, null);
        }else if(componentName.equals("loadout")){
            List<Dataloadoutweapons> dm = dataloadoutweaponsMapper.selectByPrimaryKey(componentGuid);
            addElement(eachCc, "weaponrecord", dm, null, null);
        }else if(componentName.equals("mount")){
            List<Datamountsensors> ds = datamountsensorsMapper.selectByPrimaryKey(componentGuid);
            addElement(eachCc, "sensor", ds, null, null);

            List<Datamountcomms> dc = datamountcommsMapper.selectByPrimaryKey(componentGuid);
            addElement(eachCc, "comm", dc, null, null);

            List<Datamountdirectors> dd = datamountdirectorsMapper.selectByPrimaryKey(componentGuid);
            addElement(eachCc, "director", dd, null, null);

            List<Datamountweapons> dw = datamountweaponsMapper.selectByPrimaryKey(componentGuid);
            addElement(eachCc, "weaponrecord", dw, null, null);

            List<Datamountmagazineweapons> dm = datamountmagazineweaponsMapper.selectByPrimaryKey(componentGuid);
            addElement(eachCc, "magazineweapon", dm, null, null);
        }else if("weapon".equals(componentName)){
            List<Dataweaponsensors> ds = dataweaponsensorsMapper.selectByPrimaryKey(componentGuid);
            addElement(eachCc, "sensor", ds, datasensorMapper, 0);

            List<Dataweaponcomms> sc = dataweaponcommsMapper.selectByPrimaryKey(componentGuid);
            addElement(eachCc, "comm", sc, datacommMapper, 0);

            List<Dataweaponsignatures> ss = dataweaponsignaturesMapper.selectByPrimaryKey(componentGuid);
            addElement(eachCc, "signature", ss, dataweaponsignaturesMapper, 0);

            List<Dataweaponcodes> scode = dataweaponcodesMapper.selectByPrimaryKey(componentGuid);
            addElement(eachCc, "code", scode, dataweaponcodesMapper, 0);

            List<Dataweaponpropulsion> sp = dataweaponpropulsionMapper.selectByPrimaryKey(componentGuid);
            addElement(eachCc, "propulsion", sp, datapropulsionMapper, 0);

            List<Dataweaponfuel> df = dataweaponfuelMapper.selectByPrimaryKey(componentGuid);
            addElement(eachCc, "fuel", df, datafuelMapper, 0);

            List<Dataweapontargets> wt = dataweapontargetsMapper.selectByPrimaryKey(componentGuid);
            addElement(eachCc, "target", wt, dataweapontargetsMapper, 0);

            List<Dataweaponwarheads> ww = dataweaponwarheadsMapper.selectByPrimaryKey(componentGuid);
            addElement(eachCc, "warhead", ww, datawarheadMapper, 0);

            List<Dataweapondirectors> wd = dataweapondirectorsMapper.selectByPrimaryKey(componentGuid);
            addElement(eachCc, "director", wd, datasensorMapper, 0);

            List<Dataweaponwra> wwra = dataweaponwraMapper.selectByPrimaryKey(componentGuid);
            addElement(eachCc, "wra", wwra, dataweaponwraMapper, 0);

            List<Dataweapondamageability> wda = dataweapondamageabilityMapper.selectRawByPrimaryKey(componentGuid);
            addElement(eachCc, "damageability", wda, dataweapondamageabilityMapper, 0);
        }

    }

    /**
     * @author 徐佩
     * @date 20210316
     * @description 对于部分组件有单独总体数据情况，利用反射机制，增加组件的总体数据
     * @param component 组件的Element
     * @param result selectByPrimaryKey的组件对象javaBean
     */
    private void setComponentOverallData(org.dom4j.Element component, Object result){
        try{
            // 增加总体数据
            HashMap<String, String> overallData = getText(result);
            component.addElement("overallDataColumn").setText(overallData.get("column"));
            component.addElement("overallDataValue").setText(overallData.get("value"));
        }catch (Exception e){
            e.printStackTrace();
        }
    }
    /**
     * @author 徐佩
     * @date 20210316
     * @description 利用反射机制，把JavaBean中的成员变量组装成以逗号分割的字符串
     * @param obj 实体对象
     * @return 类型为HashMap<String, String>的数据
     */
    private <T> HashMap<String, String> getText(T obj){
        String valueText = "", columnText = "";
        HashMap<String, String> dataMap = new HashMap<>();
        try{
            Field[] f = obj.getClass().getDeclaredFields();
            for(int i=1; i<f.length; i++){
                Field field = f[i];
                field.setAccessible(true);
                // 增加转义符，避免列名和mysql关键字冲突
                columnText += "`"+field.getName() + "`,";
                if(null != field.get(obj)){
                    if(field.getType() == String.class){
                        valueText += "\'" + field.get(obj).toString().replaceAll("\'", "\"") +"\',";
                    }else {
                        valueText += field.get(obj).toString() + ",";
                    }
                }else {
                    // 对于为null直接赋null
                    valueText += "null,";
                }
            }
            // 去除多余的逗号， 替换特殊字符
            valueText = valueText.substring(0, valueText.lastIndexOf(","));
            valueText = replaceSpecialCharacterForXml(valueText);
            columnText = columnText.substring(0, columnText.lastIndexOf(","));
            columnText = replaceSpecialCharacterForXml(columnText);

            dataMap.put("column", columnText);
            dataMap.put("value", valueText);
        }catch(Exception e){
            e.printStackTrace();
        }
        return dataMap;
    }

    /**
     * @author 徐佩
     * @date 20210316
     * @description 去除字符串中的特殊字符，避免导出xml文件后解析出错
     * @param text 字符串
     * @return 去除特殊字符的字符串
     */
    private String replaceSpecialCharacterForXml(String text){
        return text.replaceAll("<", "&lt;")
                .replaceAll(">", "&gt;")
                .replaceAll("&", "&amp;")
                .replaceAll("false", "否")
                .replaceAll("true", "是");
    }
    /**
     * @author 徐佩
     * @date 20210316
     * @description 增加伪装类型传感器数据，递归调用
     * @param sensor 传感器对象，伪装的
     * @param element 父element
     */
    private void addSesnorRealElement(Datasensor sensor, Element element) {
        String realGUID = sensor.getMasqueradeasguid();
        if (!StringUtils.isEmpty(realGUID)) {
            Datasensor realSensor = datasensorMapper.selectRawByPrimaryKey(realGUID);
            if (!ObjectUtils.isEmpty(realSensor)) {
                // 存在“真实”传感器
                Element realSensorElement = element.addElement("realSensor");
                realSensorElement.addAttribute("GUID", realGUID);
                realSensorElement.addAttribute("ID", String.valueOf(sensor.getMasqueradeas()));
                // 总体数据
                setComponentOverallData(realSensorElement, realSensor);
                // 组件的组件
                addComponentComponent(realSensorElement, "sensor", realGUID);

                // 判断这个真实传感器是否为伪装传感器
                this.addSesnorRealElement(realSensor, realSensorElement);
            } else {
                // 关联的真实传感器是不存在的，即错误数据,更改伪装相关属性
                sensor.setMasqueradeas(1001);
                sensor.setMasqueradeasguid(null);
            }
        }
    }
    /**
     * @author 徐佩
     * @date 20210316
     * @description 增加武器类型战斗部数据，递归调用
     * @param warhead 战斗部对象，伪装的
     * @param element 父element
     */
    private void addWarheadRealElement(Datawarhead warhead, Element element) {
        String realWeaponGUID = warhead.getDamagepointsguid();
        if (!StringUtils.isEmpty(realWeaponGUID)) {
            Dataweapon realWeapon = dataweaponMapper.selectRawByPrimaryKey(realWeaponGUID);
            if (!ObjectUtils.isEmpty(realWeapon)) {
                // 存在“真实”武器
                Element realWeaponElement = element.addElement("realWeapon");
                realWeaponElement.addAttribute("GUID", realWeaponGUID);
                realWeaponElement.addAttribute("ID", String.valueOf(warhead.getDamagepoints().intValue()));
                // 总体数据
                setComponentOverallData(realWeaponElement, realWeapon);
                // 组件的组件
                addComponentComponent(realWeaponElement, "weapon", realWeaponGUID);
            } else {
                // 关联的真实武器是不存在的，即错误数据,更改毁伤点相关属性
                warhead.setType(1001);
                warhead.setDamagepoints(0.0);
                warhead.setDamagepointsguid(null);
            }
        }
    }

    public void setDatasensorgroupMapper(DatasensorgroupMapper datasensorgroupMapper) {
        this.datasensorgroupMapper = datasensorgroupMapper;
    }

    public void setDataweapondamageabilityMapper(DataweapondamageabilityMapper dataweapondamageabilityMapper) {
        this.dataweapondamageabilityMapper = dataweapondamageabilityMapper;
    }

    public void setDataaircrafttargetsMapper(DataaircrafttargetsMapper dataaircrafttargetsMapper) {
        this.dataaircrafttargetsMapper = dataaircrafttargetsMapper;
    }

    public void setDataaircraftwarheadsMapper(DataaircraftwarheadsMapper dataaircraftwarheadsMapper) {
        this.dataaircraftwarheadsMapper = dataaircraftwarheadsMapper;
    }

    public void setDatasensorelectronicreconnaissancerabilityMapper(DatasensorelectronicreconnaissancerabilityMapper datasensorelectronicreconnaissancerabilityMapper) {
        this.datasensorelectronicreconnaissancerabilityMapper = datasensorelectronicreconnaissancerabilityMapper;
    }

    public void setDatamountmagazineweaponsMapper(DatamountmagazineweaponsMapper datamountmagazineweaponsMapper) {
        this.datamountmagazineweaponsMapper = datamountmagazineweaponsMapper;
    }

    public void setDatamountdirectorsMapper(DatamountdirectorsMapper datamountdirectorsMapper) {
        this.datamountdirectorsMapper = datamountdirectorsMapper;
    }

    public void setDatamountcommsMapper(DatamountcommsMapper datamountcommsMapper) {
        this.datamountcommsMapper = datamountcommsMapper;
    }

    public void setDatamountsensorsMapper(DatamountsensorsMapper datamountsensorsMapper) {
        this.datamountsensorsMapper = datamountsensorsMapper;
    }

    public void setDatapropulsionperformanceMapper(DatapropulsionperformanceMapper datapropulsionperformanceMapper) {
        this.datapropulsionperformanceMapper = datapropulsionperformanceMapper;
    }

    public void setDatacommextendattributeMapper(DatacommextendattributeMapper datacommextendattributeMapper) {
        this.datacommextendattributeMapper = datacommextendattributeMapper;
    }

    public void setDatacommdirectorsMapper(DatacommdirectorsMapper datacommdirectorsMapper) {
        this.datacommdirectorsMapper = datacommdirectorsMapper;
    }

    public void setDatacommcapabilitiesMapper(DatacommcapabilitiesMapper datacommcapabilitiesMapper) {
        this.datacommcapabilitiesMapper = datacommcapabilitiesMapper;
    }

    public void setDataradarradiateopmodefeatureMapper(DataradarradiateopmodefeatureMapper dataradarradiateopmodefeatureMapper) {
        this.dataradarradiateopmodefeatureMapper = dataradarradiateopmodefeatureMapper;
    }

    public void setDatasensordetectabilityMapper(DatasensordetectabilityMapper datasensordetectabilityMapper) {
        this.datasensordetectabilityMapper = datasensordetectabilityMapper;
    }

    public void setDatawarheadMapper(DatawarheadMapper datawarheadMapper) {
        this.datawarheadMapper = datawarheadMapper;
    }

    public void setDatadockingfacilityMapper(DatadockingfacilityMapper datadockingfacilityMapper) {
        this.datadockingfacilityMapper = datadockingfacilityMapper;
    }

    public void setDatamagazineMapper(DatamagazineMapper datamagazineMapper) {
        this.datamagazineMapper = datamagazineMapper;
    }

    public void setDataaircraftfacilityMapper(DataaircraftfacilityMapper dataaircraftfacilityMapper) {
        this.dataaircraftfacilityMapper = dataaircraftfacilityMapper;
    }

    public void setDatafuelMapper(DatafuelMapper datafuelMapper) {
        this.datafuelMapper = datafuelMapper;
    }

    public void setDatapropulsionMapper(DatapropulsionMapper datapropulsionMapper) {
        this.datapropulsionMapper = datapropulsionMapper;
    }

    public void setDatacommMapper(DatacommMapper datacommMapper) {
        this.datacommMapper = datacommMapper;
    }

    public void setDataloadoutMapper(DataloadoutMapper dataloadoutMapper) {
        this.dataloadoutMapper = dataloadoutMapper;
    }

    public void setDatamountMapper(DatamountMapper datamountMapper) {
        this.datamountMapper = datamountMapper;
    }

    public void setDatasensorMapper(DatasensorMapper datasensorMapper) {
        this.datasensorMapper = datasensorMapper;
    }

    public void setDatamagazineweaponsMapper(DatamagazineweaponsMapper datamagazineweaponsMapper) {
        this.datamagazineweaponsMapper = datamagazineweaponsMapper;
    }

    public void setDataloadoutweaponsMapper(DataloadoutweaponsMapper dataloadoutweaponsMapper) {
        this.dataloadoutweaponsMapper = dataloadoutweaponsMapper;
    }

    public void setDatamountweaponsMapper(DatamountweaponsMapper datamountweaponsMapper) {
        this.datamountweaponsMapper = datamountweaponsMapper;
    }

    public void setDatasensorfrequencysearchandtrackMapper(DatasensorfrequencysearchandtrackMapper datasensorfrequencysearchandtrackMapper) {
        this.datasensorfrequencysearchandtrackMapper = datasensorfrequencysearchandtrackMapper;
    }

    public void setDatasensorfrequencyilluminateMapper(DatasensorfrequencyilluminateMapper datasensorfrequencyilluminateMapper) {
        this.datasensorfrequencyilluminateMapper = datasensorfrequencyilluminateMapper;
    }

    public void setDatasensorcapabilitiesMapper(DatasensorcapabilitiesMapper datasensorcapabilitiesMapper) {
        this.datasensorcapabilitiesMapper = datasensorcapabilitiesMapper;
    }

    public void setDatasensorcodesMapper(DatasensorcodesMapper datasensorcodesMapper) {
        this.datasensorcodesMapper = datasensorcodesMapper;
    }

    public void setDataweaponrecordMapper(DataweaponrecordMapper dataweaponrecordMapper) {
        this.dataweaponrecordMapper = dataweaponrecordMapper;
    }

    public void setDataweaponwraMapper(DataweaponwraMapper dataweaponwraMapper) {
        this.dataweaponwraMapper = dataweaponwraMapper;
    }

    public void setDataweaponwarheadsMapper(DataweaponwarheadsMapper dataweaponwarheadsMapper) {
        this.dataweaponwarheadsMapper = dataweaponwarheadsMapper;
    }

    public void setDataweapontargetsMapper(DataweapontargetsMapper dataweapontargetsMapper) {
        this.dataweapontargetsMapper = dataweapontargetsMapper;
    }

    public void setDataweaponsignaturesMapper(DataweaponsignaturesMapper dataweaponsignaturesMapper) {
        this.dataweaponsignaturesMapper = dataweaponsignaturesMapper;
    }

    public void setDataweaponsensorsMapper(DataweaponsensorsMapper dataweaponsensorsMapper) {
        this.dataweaponsensorsMapper = dataweaponsensorsMapper;
    }

    public void setDataweaponpropulsionMapper(DataweaponpropulsionMapper dataweaponpropulsionMapper) {
        this.dataweaponpropulsionMapper = dataweaponpropulsionMapper;
    }

    public void setDataweaponfuelMapper(DataweaponfuelMapper dataweaponfuelMapper) {
        this.dataweaponfuelMapper = dataweaponfuelMapper;
    }

    public void setDataweapondirectorsMapper(DataweapondirectorsMapper dataweapondirectorsMapper) {
        this.dataweapondirectorsMapper = dataweapondirectorsMapper;
    }

    public void setDataweaponcommsMapper(DataweaponcommsMapper dataweaponcommsMapper) {
        this.dataweaponcommsMapper = dataweaponcommsMapper;
    }

    public void setDataweaponcodesMapper(DataweaponcodesMapper dataweaponcodesMapper) {
        this.dataweaponcodesMapper = dataweaponcodesMapper;
    }

    public void setDataweaponMapper(DataweaponMapper dataweaponMapper) {
        this.dataweaponMapper = dataweaponMapper;
    }

    public void setDatasatellitecodesMapper(DatasatellitecodesMapper datasatellitecodesMapper) {
        this.datasatellitecodesMapper = datasatellitecodesMapper;
    }

    public void setDatasatellitesignaturesMapper(DatasatellitesignaturesMapper datasatellitesignaturesMapper) {
        this.datasatellitesignaturesMapper = datasatellitesignaturesMapper;
    }

    public void setDatasatellitecommsMapper(DatasatellitecommsMapper datasatellitecommsMapper) {
        this.datasatellitecommsMapper = datasatellitecommsMapper;
    }

    public void setDatasatellitesensorsMapper(DatasatellitesensorsMapper datasatellitesensorsMapper) {
        this.datasatellitesensorsMapper = datasatellitesensorsMapper;
    }

    public void setDatasatelliteMapper(DatasatelliteMapper datasatelliteMapper) {
        this.datasatelliteMapper = datasatelliteMapper;
    }

    public void setDatafacilitysignaturesMapper(DatafacilitysignaturesMapper datafacilitysignaturesMapper) {
        this.datafacilitysignaturesMapper = datafacilitysignaturesMapper;
    }

    public void setDatafacilitysensorsMapper(DatafacilitysensorsMapper datafacilitysensorsMapper) {
        this.datafacilitysensorsMapper = datafacilitysensorsMapper;
    }

    public void setDatafacilitymountsMapper(DatafacilitymountsMapper datafacilitymountsMapper) {
        this.datafacilitymountsMapper = datafacilitymountsMapper;
    }

    public void setDatafacilitymagazinesMapper(DatafacilitymagazinesMapper datafacilitymagazinesMapper) {
        this.datafacilitymagazinesMapper = datafacilitymagazinesMapper;
    }

    public void setDatafacilityfuelMapper(DatafacilityfuelMapper datafacilityfuelMapper) {
        this.datafacilityfuelMapper = datafacilityfuelMapper;
    }

    public void setDatafacilitydockingfacilitiesMapper(DatafacilitydockingfacilitiesMapper datafacilitydockingfacilitiesMapper) {
        this.datafacilitydockingfacilitiesMapper = datafacilitydockingfacilitiesMapper;
    }

    public void setDatafacilitycommsMapper(DatafacilitycommsMapper datafacilitycommsMapper) {
        this.datafacilitycommsMapper = datafacilitycommsMapper;
    }

    public void setDatafacilityaircraftfacilitiesMapper(DatafacilityaircraftfacilitiesMapper datafacilityaircraftfacilitiesMapper) {
        this.datafacilityaircraftfacilitiesMapper = datafacilityaircraftfacilitiesMapper;
    }

    public void setDatafacilityMapper(DatafacilityMapper datafacilityMapper) {
        this.datafacilityMapper = datafacilityMapper;
    }

    public void setDatasubmarinesignaturesMapper(DatasubmarinesignaturesMapper datasubmarinesignaturesMapper) {
        this.datasubmarinesignaturesMapper = datasubmarinesignaturesMapper;
    }

    public void setDatasubmarinesensorsMapper(DatasubmarinesensorsMapper datasubmarinesensorsMapper) {
        this.datasubmarinesensorsMapper = datasubmarinesensorsMapper;
    }

    public void setDatasubmarinepropulsionMapper(DatasubmarinepropulsionMapper datasubmarinepropulsionMapper) {
        this.datasubmarinepropulsionMapper = datasubmarinepropulsionMapper;
    }

    public void setDatasubmarinemountsMapper(DatasubmarinemountsMapper datasubmarinemountsMapper) {
        this.datasubmarinemountsMapper = datasubmarinemountsMapper;
    }

    public void setDatasubmarinemagazinesMapper(DatasubmarinemagazinesMapper datasubmarinemagazinesMapper) {
        this.datasubmarinemagazinesMapper = datasubmarinemagazinesMapper;
    }

    public void setDatasubmarinefuelMapper(DatasubmarinefuelMapper datasubmarinefuelMapper) {
        this.datasubmarinefuelMapper = datasubmarinefuelMapper;
    }

    public void setDatasubmarinedockingfacilitiesMapper(DatasubmarinedockingfacilitiesMapper datasubmarinedockingfacilitiesMapper) {
        this.datasubmarinedockingfacilitiesMapper = datasubmarinedockingfacilitiesMapper;
    }

    public void setDatasubmarinecommsMapper(DatasubmarinecommsMapper datasubmarinecommsMapper) {
        this.datasubmarinecommsMapper = datasubmarinecommsMapper;
    }

    public void setDatasubmarinecodesMapper(DatasubmarinecodesMapper datasubmarinecodesMapper) {
        this.datasubmarinecodesMapper = datasubmarinecodesMapper;
    }

    public void setDatasubmarineaircraftfacilitiesMapper(DatasubmarineaircraftfacilitiesMapper datasubmarineaircraftfacilitiesMapper) {
        this.datasubmarineaircraftfacilitiesMapper = datasubmarineaircraftfacilitiesMapper;
    }

    public void setDatasubmarineMapper(DatasubmarineMapper datasubmarineMapper) {
        this.datasubmarineMapper = datasubmarineMapper;
    }

    public void setDatashipsignaturesMapper(DatashipsignaturesMapper datashipsignaturesMapper) {
        this.datashipsignaturesMapper = datashipsignaturesMapper;
    }

    public void setDatashipsensorsMapper(DatashipsensorsMapper datashipsensorsMapper) {
        this.datashipsensorsMapper = datashipsensorsMapper;
    }

    public void setDatashippropulsionMapper(DatashippropulsionMapper datashippropulsionMapper) {
        this.datashippropulsionMapper = datashippropulsionMapper;
    }

    public void setDatashipmountsMapper(DatashipmountsMapper datashipmountsMapper) {
        this.datashipmountsMapper = datashipmountsMapper;
    }

    public void setDatashipmagazinesMapper(DatashipmagazinesMapper datashipmagazinesMapper) {
        this.datashipmagazinesMapper = datashipmagazinesMapper;
    }

    public void setDatashipfuelMapper(DatashipfuelMapper datashipfuelMapper) {
        this.datashipfuelMapper = datashipfuelMapper;
    }

    public void setDatashipdockingfacilitiesMapper(DatashipdockingfacilitiesMapper datashipdockingfacilitiesMapper) {
        this.datashipdockingfacilitiesMapper = datashipdockingfacilitiesMapper;
    }

    public void setDatashipcommsMapper(DatashipcommsMapper datashipcommsMapper) {
        this.datashipcommsMapper = datashipcommsMapper;
    }

    public void setDatashipcodesMapper(DatashipcodesMapper datashipcodesMapper) {
        this.datashipcodesMapper = datashipcodesMapper;
    }

    public void setDatashipaircraftfacilitiesMapper(DatashipaircraftfacilitiesMapper datashipaircraftfacilitiesMapper) {
        this.datashipaircraftfacilitiesMapper = datashipaircraftfacilitiesMapper;
    }

    public void setDatashipMapper(DatashipMapper datashipMapper) {
        this.datashipMapper = datashipMapper;
    }

    public void setDatahostairaircraftfacilitiesMapper(DatahostairaircraftfacilitiesMapper datahostairaircraftfacilitiesMapper) {
        this.datahostairaircraftfacilitiesMapper = datahostairaircraftfacilitiesMapper;
    }

    public void setDataaircraftsignaturesMapper(DataaircraftsignaturesMapper dataaircraftsignaturesMapper) {
        this.dataaircraftsignaturesMapper = dataaircraftsignaturesMapper;
    }

    public void setDataaircraftpropulsionMapper(DataaircraftpropulsionMapper dataaircraftpropulsionMapper) {
        this.dataaircraftpropulsionMapper = dataaircraftpropulsionMapper;
    }

    public void setDataaircraftmountsMapper(DataaircraftmountsMapper dataaircraftmountsMapper) {
        this.dataaircraftmountsMapper = dataaircraftmountsMapper;
    }

    public void setDataaircraftloadoutsMapper(DataaircraftloadoutsMapper dataaircraftloadoutsMapper) {
        this.dataaircraftloadoutsMapper = dataaircraftloadoutsMapper;
    }

    public void setDataaircraftfuelMapper(DataaircraftfuelMapper dataaircraftfuelMapper) {
        this.dataaircraftfuelMapper = dataaircraftfuelMapper;
    }

    public void setDataaircraftcommsMapper(DataaircraftcommsMapper dataaircraftcommsMapper) {
        this.dataaircraftcommsMapper = dataaircraftcommsMapper;
    }

    public void setDataaircraftcodesMapper(DataaircraftcodesMapper dataaircraftcodesMapper) {
        this.dataaircraftcodesMapper = dataaircraftcodesMapper;
    }

    public void setDataaircraftsensorsMapper(DataaircraftsensorsMapper dataaircraftsensorsMapper) {
        this.dataaircraftsensorsMapper = dataaircraftsensorsMapper;
    }

    public void setDataaircraftMapper(DataaircraftMapper dataaircraftMapper) {
        this.dataaircraftMapper = dataaircraftMapper;
    }

    public DatasensorgroupMapper getDatasensorgroupMapper() {
        return datasensorgroupMapper;
    }

    public DataweapondamageabilityMapper getDataweapondamageabilityMapper() {
        return dataweapondamageabilityMapper;
    }

    public DataaircrafttargetsMapper getDataaircrafttargetsMapper() {
        return dataaircrafttargetsMapper;
    }

    public DataaircraftwarheadsMapper getDataaircraftwarheadsMapper() {
        return dataaircraftwarheadsMapper;
    }

    public DatasensorelectronicreconnaissancerabilityMapper getDatasensorelectronicreconnaissancerabilityMapper() {
        return datasensorelectronicreconnaissancerabilityMapper;
    }

    public DatamountmagazineweaponsMapper getDatamountmagazineweaponsMapper() {
        return datamountmagazineweaponsMapper;
    }

    public DatamountdirectorsMapper getDatamountdirectorsMapper() {
        return datamountdirectorsMapper;
    }

    public DatamountcommsMapper getDatamountcommsMapper() {
        return datamountcommsMapper;
    }

    public DatamountsensorsMapper getDatamountsensorsMapper() {
        return datamountsensorsMapper;
    }

    public DatapropulsionperformanceMapper getDatapropulsionperformanceMapper() {
        return datapropulsionperformanceMapper;
    }

    public DatacommextendattributeMapper getDatacommextendattributeMapper() {
        return datacommextendattributeMapper;
    }

    public DatacommdirectorsMapper getDatacommdirectorsMapper() {
        return datacommdirectorsMapper;
    }

    public DatacommcapabilitiesMapper getDatacommcapabilitiesMapper() {
        return datacommcapabilitiesMapper;
    }

    public DataradarradiateopmodefeatureMapper getDataradarradiateopmodefeatureMapper() {
        return dataradarradiateopmodefeatureMapper;
    }

    public DatasensordetectabilityMapper getDatasensordetectabilityMapper() {
        return datasensordetectabilityMapper;
    }

    public DatawarheadMapper getDatawarheadMapper() {
        return datawarheadMapper;
    }

    public DatadockingfacilityMapper getDatadockingfacilityMapper() {
        return datadockingfacilityMapper;
    }

    public DatamagazineMapper getDatamagazineMapper() {
        return datamagazineMapper;
    }

    public DataaircraftfacilityMapper getDataaircraftfacilityMapper() {
        return dataaircraftfacilityMapper;
    }

    public DatafuelMapper getDatafuelMapper() {
        return datafuelMapper;
    }

    public DatapropulsionMapper getDatapropulsionMapper() {
        return datapropulsionMapper;
    }

    public DatacommMapper getDatacommMapper() {
        return datacommMapper;
    }

    public DataloadoutMapper getDataloadoutMapper() {
        return dataloadoutMapper;
    }

    public DatamountMapper getDatamountMapper() {
        return datamountMapper;
    }

    public DatasensorMapper getDatasensorMapper() {
        return datasensorMapper;
    }

    public DatamagazineweaponsMapper getDatamagazineweaponsMapper() {
        return datamagazineweaponsMapper;
    }

    public DataloadoutweaponsMapper getDataloadoutweaponsMapper() {
        return dataloadoutweaponsMapper;
    }

    public DatamountweaponsMapper getDatamountweaponsMapper() {
        return datamountweaponsMapper;
    }

    public DatasensorfrequencysearchandtrackMapper getDatasensorfrequencysearchandtrackMapper() {
        return datasensorfrequencysearchandtrackMapper;
    }

    public DatasensorfrequencyilluminateMapper getDatasensorfrequencyilluminateMapper() {
        return datasensorfrequencyilluminateMapper;
    }

    public DatasensorcapabilitiesMapper getDatasensorcapabilitiesMapper() {
        return datasensorcapabilitiesMapper;
    }

    public DatasensorcodesMapper getDatasensorcodesMapper() {
        return datasensorcodesMapper;
    }

    public DataweaponrecordMapper getDataweaponrecordMapper() {
        return dataweaponrecordMapper;
    }

    public DataweaponwraMapper getDataweaponwraMapper() {
        return dataweaponwraMapper;
    }

    public DataweaponwarheadsMapper getDataweaponwarheadsMapper() {
        return dataweaponwarheadsMapper;
    }

    public DataweapontargetsMapper getDataweapontargetsMapper() {
        return dataweapontargetsMapper;
    }

    public DataweaponsignaturesMapper getDataweaponsignaturesMapper() {
        return dataweaponsignaturesMapper;
    }

    public DataweaponsensorsMapper getDataweaponsensorsMapper() {
        return dataweaponsensorsMapper;
    }

    public DataweaponpropulsionMapper getDataweaponpropulsionMapper() {
        return dataweaponpropulsionMapper;
    }

    public DataweaponfuelMapper getDataweaponfuelMapper() {
        return dataweaponfuelMapper;
    }

    public DataweapondirectorsMapper getDataweapondirectorsMapper() {
        return dataweapondirectorsMapper;
    }

    public DataweaponcommsMapper getDataweaponcommsMapper() {
        return dataweaponcommsMapper;
    }

    public DataweaponcodesMapper getDataweaponcodesMapper() {
        return dataweaponcodesMapper;
    }

    public DataweaponMapper getDataweaponMapper() {
        return dataweaponMapper;
    }

    public DatasatellitecodesMapper getDatasatellitecodesMapper() {
        return datasatellitecodesMapper;
    }

    public DatasatellitesignaturesMapper getDatasatellitesignaturesMapper() {
        return datasatellitesignaturesMapper;
    }

    public DatasatellitecommsMapper getDatasatellitecommsMapper() {
        return datasatellitecommsMapper;
    }

    public DatasatellitesensorsMapper getDatasatellitesensorsMapper() {
        return datasatellitesensorsMapper;
    }

    public DatasatelliteMapper getDatasatelliteMapper() {
        return datasatelliteMapper;
    }

    public DatafacilitysignaturesMapper getDatafacilitysignaturesMapper() {
        return datafacilitysignaturesMapper;
    }

    public DatafacilitysensorsMapper getDatafacilitysensorsMapper() {
        return datafacilitysensorsMapper;
    }

    public DatafacilitymountsMapper getDatafacilitymountsMapper() {
        return datafacilitymountsMapper;
    }

    public DatafacilitymagazinesMapper getDatafacilitymagazinesMapper() {
        return datafacilitymagazinesMapper;
    }

    public DatafacilityfuelMapper getDatafacilityfuelMapper() {
        return datafacilityfuelMapper;
    }

    public DatafacilitydockingfacilitiesMapper getDatafacilitydockingfacilitiesMapper() {
        return datafacilitydockingfacilitiesMapper;
    }

    public DatafacilitycommsMapper getDatafacilitycommsMapper() {
        return datafacilitycommsMapper;
    }

    public DatafacilityaircraftfacilitiesMapper getDatafacilityaircraftfacilitiesMapper() {
        return datafacilityaircraftfacilitiesMapper;
    }

    public DatafacilityMapper getDatafacilityMapper() {
        return datafacilityMapper;
    }

    public DatasubmarinesignaturesMapper getDatasubmarinesignaturesMapper() {
        return datasubmarinesignaturesMapper;
    }

    public DatasubmarinesensorsMapper getDatasubmarinesensorsMapper() {
        return datasubmarinesensorsMapper;
    }

    public DatasubmarinepropulsionMapper getDatasubmarinepropulsionMapper() {
        return datasubmarinepropulsionMapper;
    }

    public DatasubmarinemountsMapper getDatasubmarinemountsMapper() {
        return datasubmarinemountsMapper;
    }

    public DatasubmarinemagazinesMapper getDatasubmarinemagazinesMapper() {
        return datasubmarinemagazinesMapper;
    }

    public DatasubmarinefuelMapper getDatasubmarinefuelMapper() {
        return datasubmarinefuelMapper;
    }

    public DatasubmarinedockingfacilitiesMapper getDatasubmarinedockingfacilitiesMapper() {
        return datasubmarinedockingfacilitiesMapper;
    }

    public DatasubmarinecommsMapper getDatasubmarinecommsMapper() {
        return datasubmarinecommsMapper;
    }

    public DatasubmarinecodesMapper getDatasubmarinecodesMapper() {
        return datasubmarinecodesMapper;
    }

    public DatasubmarineaircraftfacilitiesMapper getDatasubmarineaircraftfacilitiesMapper() {
        return datasubmarineaircraftfacilitiesMapper;
    }

    public DatasubmarineMapper getDatasubmarineMapper() {
        return datasubmarineMapper;
    }

    public DatashipsignaturesMapper getDatashipsignaturesMapper() {
        return datashipsignaturesMapper;
    }

    public DatashipsensorsMapper getDatashipsensorsMapper() {
        return datashipsensorsMapper;
    }

    public DatashippropulsionMapper getDatashippropulsionMapper() {
        return datashippropulsionMapper;
    }

    public DatashipmountsMapper getDatashipmountsMapper() {
        return datashipmountsMapper;
    }

    public DatashipmagazinesMapper getDatashipmagazinesMapper() {
        return datashipmagazinesMapper;
    }

    public DatashipfuelMapper getDatashipfuelMapper() {
        return datashipfuelMapper;
    }

    public DatashipdockingfacilitiesMapper getDatashipdockingfacilitiesMapper() {
        return datashipdockingfacilitiesMapper;
    }

    public DatashipcommsMapper getDatashipcommsMapper() {
        return datashipcommsMapper;
    }

    public DatashipcodesMapper getDatashipcodesMapper() {
        return datashipcodesMapper;
    }

    public DatashipaircraftfacilitiesMapper getDatashipaircraftfacilitiesMapper() {
        return datashipaircraftfacilitiesMapper;
    }

    public DatashipMapper getDatashipMapper() {
        return datashipMapper;
    }

    public DatahostairaircraftfacilitiesMapper getDatahostairaircraftfacilitiesMapper() {
        return datahostairaircraftfacilitiesMapper;
    }

    public DataaircraftsignaturesMapper getDataaircraftsignaturesMapper() {
        return dataaircraftsignaturesMapper;
    }

    public DataaircraftpropulsionMapper getDataaircraftpropulsionMapper() {
        return dataaircraftpropulsionMapper;
    }

    public DataaircraftmountsMapper getDataaircraftmountsMapper() {
        return dataaircraftmountsMapper;
    }

    public DataaircraftloadoutsMapper getDataaircraftloadoutsMapper() {
        return dataaircraftloadoutsMapper;
    }

    public DataaircraftfuelMapper getDataaircraftfuelMapper() {
        return dataaircraftfuelMapper;
    }

    public DataaircraftcommsMapper getDataaircraftcommsMapper() {
        return dataaircraftcommsMapper;
    }

    public DataaircraftcodesMapper getDataaircraftcodesMapper() {
        return dataaircraftcodesMapper;
    }

    public DataaircraftsensorsMapper getDataaircraftsensorsMapper() {
        return dataaircraftsensorsMapper;
    }

    public DataaircraftMapper getDataaircraftMapper() {
        return dataaircraftMapper;
    }
}