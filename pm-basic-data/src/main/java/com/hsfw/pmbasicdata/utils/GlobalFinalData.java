package com.hsfw.pmbasicdata.utils;

import com.google.common.collect.ImmutableMap;

import java.util.*;

public class GlobalFinalData {
    /**
     * 组件的表头缓存
     * */
    public static final HashMap<String, ArrayList> componentTableHead = new HashMap<>();
    /**
     * 增加组件页的表头缓存
     * */
    public static final HashMap<String, ArrayList> addComponentHead = new HashMap<>();
    /**
     * 地面兵力与设施的子分类，中英文对应的map
     * */
    public static final HashMap<String, String> mobileCategoryMap = new HashMap<>();
    /**
     * 前端需要的子分类枚举表数据，因为数据库中没有对应的枚举表，这里特殊处理
      */
    public static final List<Map<String, String>> mobileCategoryList = new ArrayList<>();
    /**
     * 燃油的容量下拉框数据
     * */
    public static final List<Map<String, String>> fuelCapacity = new ArrayList<>();
    /**
     * 基础数据左侧树节点详情信息前台展示列
     * */
    public static final List<Map<String, String>> treeDetailColumnList = new ArrayList<>();
    /**
     * 部队编制左侧树节点详情信息前台展示列
     * */
    public static final List<Map<String, String>> armyTreeDetailColumnList = new ArrayList<>();
    /**
     * 通用油门的下拉框数据
     * */
    public static final List<Map<String, Object>> commonThrottleSelectData = new ArrayList<>();
    /**
     * 出航巡航、返航巡航油门的下拉框数据
     * */
    public static final List<Map<String, Object>> sailThrottleSelectData = new ArrayList<>();
    /**
     * 通用油门的map数据
     * */
    public static final Map<Integer, String> commonThrottleMapData;

    /**
     * type和表名的对应关系map
     * */
    public static HashMap<String, String> tableMap;

    /**
     * 总体数据的表头map
     * */
    public static List<HashMap<String, Object>> overallTableHeadData;
    /**
     * 实体表名和图片表的对应关系map
     * */
    public static HashMap<String, String> imageTableMap;
    /**
     * 属性组件中间表和属性枚举表之间对应关系的map
     * */
    public static Map<String, String> enumCodeTableMap;
    /**
     * 武器中的波束类型下拉框数据
     * */
    public static final List<Map<String, String>> beamtypeList = new ArrayList<>();
    /**
     * 武器中的波束类型下拉框对应关系的map
     * */
    public static final HashMap<String, String> beamtypeMap = new HashMap<>();

    static {
        imageTableMap = new HashMap<>();
        imageTableMap.put("dataaircraft", "aircraftimage");
        imageTableMap.put("dataship", "shipimage");
        imageTableMap.put("datasubmarine", "submarineimage");
        imageTableMap.put("datafacility", "facilityimage");
        imageTableMap.put("datasatellite", "satelliteimage");
        imageTableMap.put("dataweapon", "weaponimage");

        overallTableHeadData = new ArrayList<>();
        HashMap<String, Object> middleMap1 = new HashMap<>();
        middleMap1.put("type", "index");
        middleMap1.put("label", "序号");
        overallTableHeadData.add(middleMap1);
        HashMap<String, Object> middleMap2 = new HashMap<>();
        middleMap2.put("prop", "fieldname");
        middleMap2.put("label", "属性");
        overallTableHeadData.add(middleMap2);
        HashMap<String, Object> middleMap3 = new HashMap<>();
        middleMap3.put("prop", "value");
        middleMap3.put("label", "值");
        overallTableHeadData.add(middleMap3);

        tableMap = new HashMap();
        tableMap.put("aircraft", "dataaircraft");
        tableMap.put("ship", "dataship");
        tableMap.put("submarine", "datasubmarine");
        tableMap.put("facility", "datafacility");
        tableMap.put("satellite", "datasatellite");
        tableMap.put("weapon", "dataweapon");
        tableMap.put("sensor", "datasensor");
        tableMap.put("comm", "datacomm");
        tableMap.put("propulsion", "datapropulsion");
        tableMap.put("warhead", "datawarhead");
        tableMap.put("magazine", "datamagazine");
        tableMap.put("loadout", "dataloadout");
        tableMap.put("mount", "datamount");

        // iskey 代表判断该条数据唯一的项
        componentTableHead.put("sensors", new ArrayList<>(Arrays.asList(
                ImmutableMap.of("type", "index", "label", "序号"),
                ImmutableMap.of("prop", "componentid", "label", "#DBID"),
                ImmutableMap.of("prop", "name", "label", "名称"),
                ImmutableMap.of("prop", "type", "label", "类型"),
                ImmutableMap.of("prop", "rangemax", "label", "最大作用距离(千米)")
                        )));
        componentTableHead.put("comms", new ArrayList<>(Arrays.asList(
                ImmutableMap.of("type", "index", "label", "序号"),
                ImmutableMap.of("prop", "componentid", "label", "#DBID"),
                ImmutableMap.of("prop", "name", "label", "名称"),
                ImmutableMap.of("prop", "type", "label", "类型"),
                ImmutableMap.of("prop", "comments", "label", "注释"),
                ImmutableMap.of("prop", "range", "label", "范围(千米)"),
                ImmutableMap.of("prop", "channels", "label", "频道(个)"),
                ImmutableMap.of("prop", "parentspecific", "label", "通信支持协同作战")
        )));
        componentTableHead.put("mounts", new ArrayList<>(Arrays.asList(
                ImmutableMap.of("type", "index", "label", "序号"),
                ImmutableMap.of("prop", "componentid", "label", "#DBID"),
                ImmutableMap.of("prop", "name", "label", "名称"),
                ImmutableMap.of("prop", "comments", "label", "注释")
        )));
        componentTableHead.put("loadouts", new ArrayList<>(Arrays.asList(
                ImmutableMap.of("type", "index", "label", "序号"),
                ImmutableMap.of("prop", "componentid", "label", "#DBID", "iskey", true),
                ImmutableMap.of("prop", "name", "label", "名称"),
                ImmutableMap.of("prop", "comments", "label", "注释"),
                ImmutableMap.of("prop", "loadoutrole", "label", "挂载方案的作用"),
                ImmutableMap.of("prop", "defaultmissionprofile", "label", "默认任务剖面")
        )));
        componentTableHead.put("signatures", new ArrayList<>(Arrays.asList(
                ImmutableMap.of("type", "index", "label", "序号"),
                ImmutableMap.of("prop", "type", "label", "类型", "iskey", true),
                ImmutableMap.of("prop", "front", "label", "正面"),
                ImmutableMap.of("prop", "side", "label", "侧面"),
                ImmutableMap.of("prop", "rear", "label", "后面"),
                ImmutableMap.of("prop", "top", "label", "上面")
        )));
        componentTableHead.put("weaponsignatures", new ArrayList<>(Arrays.asList(
                ImmutableMap.of("type", "index", "label", "序号"),
                ImmutableMap.of("prop", "type", "label", "类型", "iskey", true),
                ImmutableMap.of("prop", "front", "label", "正面"),
                ImmutableMap.of("prop", "side", "label", "侧面"),
                ImmutableMap.of("prop", "rear", "label", "后面")
        )));
        componentTableHead.put("codes", new ArrayList<>(Arrays.asList(
                ImmutableMap.of("type", "index", "label", "序号"),
                ImmutableMap.of("prop", "codeid", "label", "属性", "iskey", true)
        )));
        componentTableHead.put("propulsion", new ArrayList<>(Arrays.asList(
                ImmutableMap.of("type", "index", "label", "序号"),
                ImmutableMap.of("prop", "componentid", "label", "#DBID"),
                ImmutableMap.of("prop", "name", "label", "名称"),
                ImmutableMap.of("prop", "type", "label", "类型"),
                ImmutableMap.of("prop", "numberofengines", "label", "发动机数量(台)")
        )));
        componentTableHead.put("fuel", new ArrayList<>(Arrays.asList(
                ImmutableMap.of("type", "index", "label", "序号"),
                ImmutableMap.of("prop", "componentid", "label", "#DBID"),
                ImmutableMap.of("prop", "type", "label", "燃油类型"),
                ImmutableMap.of("prop", "capacity", "label", "燃料容量(飞机-公斤，武器-秒，其它(电池-分钟，其它-公斤))")
        )));
        componentTableHead.put("aircraftfacilities", new ArrayList<>(Arrays.asList(
                ImmutableMap.of("type", "index", "label", "序号"),
                ImmutableMap.of("prop", "componentid", "label", "#DBID"),
                ImmutableMap.of("prop", "type", "label", "类型"),
                ImmutableMap.of("prop", "physicalsize", "label", "物理尺寸级别"),
                ImmutableMap.of("prop", "capacity", "label", "容量"),
                ImmutableMap.of("prop", "runwaylength", "label", "跑道长度(米)")
        )));
        componentTableHead.put("magazines", new ArrayList<>(Arrays.asList(
                ImmutableMap.of("type", "index", "label", "序号"),
                ImmutableMap.of("prop", "componentid", "label", "#DBID"),
                ImmutableMap.of("prop", "name", "label", "名称"),
                ImmutableMap.of("prop", "comments", "label", "注释"),
                ImmutableMap.of("prop", "capacity", "label", "容量")
        )));
        componentTableHead.put("warheads", new ArrayList<>(Arrays.asList(
                ImmutableMap.of("type", "index", "label", "序号"),
                ImmutableMap.of("prop", "componentid", "label", "#DBID"),
                ImmutableMap.of("prop", "name", "label", "名称"),
                ImmutableMap.of("prop", "type", "label", "类型")
        )));
        componentTableHead.put("targets", new ArrayList<>(Arrays.asList(
                ImmutableMap.of("type", "index", "label", "序号"),
                ImmutableMap.of("prop", "codeid", "label", "目标类型", "iskey", true)
        )));
        componentTableHead.put("dockingfacilities", new ArrayList<>(Arrays.asList(
                ImmutableMap.of("type", "index", "label", "序号"),
                ImmutableMap.of("prop", "componentid", "label", "#DBID"),
                ImmutableMap.of("prop", "type", "label", "类型"),
                ImmutableMap.of("prop", "physicalsize", "label", "物理尺寸级别"),
                ImmutableMap.of("prop", "capacity", "label", "容量")
        )));
        componentTableHead.put("wra", new ArrayList<>(Arrays.asList(
                ImmutableMap.of("type", "index", "label", "序号"),
                ImmutableMap.of("prop", "codeid", "label", "目标类型", "iskey", true),
                ImmutableMap.of("prop", "weaponqty", "label", "武器齐射数"),
                ImmutableMap.of("prop", "shooterqty", "label", "齐射最大发射单元数"),
                ImmutableMap.of("prop", "selfdefencerange", "label", "自防御距离")
        )));
        componentTableHead.put("weapondamageability", new ArrayList<>(Arrays.asList(
                ImmutableMap.of("type", "index", "label", "序号"),
                ImmutableMap.of("prop", "rcs", "label", "典型RCS(m2)", "iskey", true),
                ImmutableMap.of("prop", "speed", "label", "典型速度(m/s)", "iskey", true),
                ImmutableMap.of("prop", "height", "label", "典型高度(m)", "iskey", true),
                ImmutableMap.of("prop", "maxrange", "label", "远界(千米)"),
                ImmutableMap.of("prop", "minrange", "label", "近界(千米)"),
                ImmutableMap.of("prop", "maxheight", "label", "高界(米)"),
                ImmutableMap.of("prop", "minheight", "label", "低界(米)"),
                ImmutableMap.of("prop", "maxapproachpoint", "label", "最大航捷(千米)"),
                ImmutableMap.of("prop", "maxfilghtpathangle", "label", "最大航路角(度)"),
                ImmutableMap.of("prop", "maxhighlowangle", "label", "最大高低角(度)"),
                ImmutableMap.of("prop", "averagespeed", "label", "弹药平均速度(m/s)"),
                ImmutableMap.of("prop", "ammunitionnum", "label", "弹药数量(枚)")
        )));
        componentTableHead.put("capabilities", new ArrayList<>(Arrays.asList(
                ImmutableMap.of("type", "index", "label", "序号"),
                ImmutableMap.of("prop", "codeid", "label", "属性", "iskey", true)
        )));
        componentTableHead.put("frequencyilluminate", new ArrayList<>(Arrays.asList(
                ImmutableMap.of("type", "index", "label", "序号"),
                ImmutableMap.of("prop", "frequency", "label", "属性", "iskey", true)
        )));
        componentTableHead.put("sensorgroups", new ArrayList<>(Arrays.asList(
                ImmutableMap.of("type", "index", "label", "序号"),
                ImmutableMap.of("prop", "componentid", "label", "#DBID"),
                ImmutableMap.of("prop", "name", "label", "名称"),
                ImmutableMap.of("prop", "type", "label", "类型"),
                ImmutableMap.of("prop", "rangemax", "label", "最大作用距离(千米)")
        )));
        componentTableHead.put("electronicreconnaissancerability", new ArrayList<>(Arrays.asList(
                ImmutableMap.of("type", "index", "label", "序号"),
                ImmutableMap.of("prop", "directionaccuracy", "label", "测向精度(度)", "iskey", true),
                ImmutableMap.of("prop", "positionaccuracy", "label", "定位精度(米)", "iskey", true)
        )));
        componentTableHead.put("detectability", new ArrayList<>(Arrays.asList(
                ImmutableMap.of("type", "index", "label", "序号"),
                ImmutableMap.of("prop", "rcs", "label", "典型RCS(m2)", "iskey", true),
                ImmutableMap.of("prop", "speed", "label", "典型速度(m/s)", "iskey", true),
                ImmutableMap.of("prop", "height", "label", "典型高度(m)", "iskey", true),
                ImmutableMap.of("prop", "maxrange", "label", "远界(千米)"),
                ImmutableMap.of("prop", "minrange", "label", "近界(千米)"),
                ImmutableMap.of("prop", "maxheight", "label", "高界(米)"),
                ImmutableMap.of("prop", "minheight", "label", "低界(米)"),
                ImmutableMap.of("prop", "maxheightangle", "label", "最高角(度)"),
                ImmutableMap.of("prop", "minheightangle", "label", "最低角(度)"),
                ImmutableMap.of("prop", "maxheadingangle", "label", "结束方位角(度)"),
                ImmutableMap.of("prop", "minheadingangle", "label", "起始方位角(度)"),
                ImmutableMap.of("prop", "frameheight", "label", "架高(米)"),
                ImmutableMap.of("prop", "accuracy", "label", "精度(度)")
        )));
        componentTableHead.put("commradiateopmodefeature", new ArrayList<>(Arrays.asList(
                ImmutableMap.of("type", "index", "label", "序号"),
                ImmutableMap.of("prop", "mode", "label", "工作模式", "iskey", true),
                ImmutableMap.of("prop", "status", "label", "工作状态"),
                ImmutableMap.of("prop", "type_mode", "label", "辐射源调制方式"),
                ImmutableMap.of("prop", "type_sent", "label", "数据传输类型"),
                ImmutableMap.of("prop", "frequency", "label", "频率"),
                ImmutableMap.of("prop", "pulse_width", "label", "脉宽"),
                ImmutableMap.of("prop", "is_used_by", "label", "是否默认使用该工作模式")
        )));
        componentTableHead.put("radarradiateopmodefeature", new ArrayList<>(Arrays.asList(
                ImmutableMap.of("type", "index", "label", "序号"),
                ImmutableMap.of("prop", "mode", "label", "工作模式", "iskey", true),
                ImmutableMap.of("prop", "status", "label", "工作状态"),
                ImmutableMap.of("prop", "frequency", "label", "频率"),
                ImmutableMap.of("prop", "pluse_repetition_period", "label", "脉冲重复周期"),
                ImmutableMap.of("prop", "pulse_width", "label", "脉宽"),
                ImmutableMap.of("prop", "pluse_series_repetition_period", "label", "脉冲串重复周期"),
                ImmutableMap.of("prop", "pluse_series_width", "label", "脉冲串脉宽"),
                ImmutableMap.of("prop", "signal_spectral_width", "label", "信号谱宽"),
                ImmutableMap.of("prop", "is_used_by", "label", "是否默认使用该工作模式")
        )));
        componentTableHead.put("performance", new ArrayList<>(Arrays.asList(
                ImmutableMap.of("type", "index", "label", "序号"),
                ImmutableMap.of("prop", "altitudeband", "label", "工作高度带序号", "iskey", true),
                ImmutableMap.of("prop", "throttle", "label", "油门类型", "iskey", true),
                ImmutableMap.of("prop", "speed", "label", "速度(节)"),
                ImmutableMap.of("prop", "altitudemin", "label", "最低海拔(米)"),
                ImmutableMap.of("prop", "altitudemax", "label", "最高海拔(米)"),
                ImmutableMap.of("prop", "consumption", "label", "燃料消耗速度(飞机-公斤/分钟，武器-秒，其它(电池-分钟，其它-公斤/分钟))")
        )));
        componentTableHead.put("weapons", new ArrayList<>(Arrays.asList(
                ImmutableMap.of("type", "index", "label", "序号"),
                ImmutableMap.of("prop", "weaponid", "label", "#DBID"),
                ImmutableMap.of("prop", "name", "label", "武器名称"),
                ImmutableMap.of("prop", "defaultload", "label", "默认装载量"),
                ImmutableMap.of("prop", "maxload", "label", "最大装载量"),
                ImmutableMap.of("prop", "rof", "label", "发射间隔（秒)"),
                ImmutableMap.of("prop", "multiple", "label", "发射单元容量")
        )));
        componentTableHead.put("loadoutweapons", new ArrayList<>(Arrays.asList(
                ImmutableMap.of("type", "index", "label", "序号"),
                ImmutableMap.of("prop", "weaponid", "label", "#DBID"),
                ImmutableMap.of("prop", "name", "label", "武器名称"),
                ImmutableMap.of("prop", "defaultload", "label", "默认装载量"),
                ImmutableMap.of("prop", "maxload", "label", "最大装载量"),
                ImmutableMap.of("prop", "rof", "label", "发射间隔（秒)"),
                ImmutableMap.of("prop", "multiple", "label", "发射单元容量"),
                ImmutableMap.of("prop", "optional", "label", "可选"),
                ImmutableMap.of("prop", "internal", "label", "内部")
        )));

        componentTableHead.put("loadoutmissionprofile", new ArrayList<>(Arrays.asList(
                ImmutableMap.of("type", "index", "label", "序号"),
                ImmutableMap.of("prop", "fieldname", "label", "属性"),
                ImmutableMap.of("prop", "value", "label", "值")
        )));




        addComponentHead.put("sensors", new ArrayList<>(Arrays.asList(
                ImmutableMap.of("prop", "id", "label", "#DBID"),
                ImmutableMap.of("prop", "name", "label", "名称"),
                ImmutableMap.of("prop", "type", "label", "类型"),
                ImmutableMap.of("prop", "rangemax", "label", "最大作用距离(千米)")
        )));
        addComponentHead.put("comms", new ArrayList<>(Arrays.asList(
                ImmutableMap.of("prop", "id", "label", "#DBID"),
                ImmutableMap.of("prop", "name", "label", "名称"),
                ImmutableMap.of("prop", "type", "label", "类型"),
                ImmutableMap.of("prop", "comments", "label", "注释"),
                ImmutableMap.of("prop", "range", "label", "范围(千米)"),
                ImmutableMap.of("prop", "channels", "label", "频道(个)"),
                ImmutableMap.of("prop", "parentspecific", "label", "通信支持协同作战")
        )));
        addComponentHead.put("mounts", new ArrayList<>(Arrays.asList(
                ImmutableMap.of("prop", "id", "label", "#DBID"),
                ImmutableMap.of("prop", "name", "label", "名称"),
                ImmutableMap.of("prop", "comments", "label", "注释")
        )));
        addComponentHead.put("loadouts", new ArrayList<>(Arrays.asList(
                ImmutableMap.of("prop", "id", "label", "#DBID"),
                ImmutableMap.of("prop", "name", "label", "名称"),
                ImmutableMap.of("prop", "comments", "label", "注释"),
                ImmutableMap.of("prop", "loadoutrole", "label", "挂载方案的作用"),
                ImmutableMap.of("prop", "defaultmissionprofile", "label", "默认任务剖面")
        )));
        addComponentHead.put("signatures", new ArrayList<>(Arrays.asList(
                ImmutableMap.of("type", "index", "label", "序号"),
                ImmutableMap.of("prop", "type", "label", "类型"),
                ImmutableMap.of("prop", "front", "label", "正面"),
                ImmutableMap.of("prop", "side", "label", "侧面"),
                ImmutableMap.of("prop", "rear", "label", "后面"),
                ImmutableMap.of("prop", "top", "label", "上面")
        )));
        addComponentHead.put("weaponsignatures", new ArrayList<>(Arrays.asList(
                ImmutableMap.of("type", "index", "label", "序号"),
                ImmutableMap.of("prop", "type", "label", "类型"),
                ImmutableMap.of("prop", "front", "label", "正面"),
                ImmutableMap.of("prop", "side", "label", "侧面"),
                ImmutableMap.of("prop", "rear", "label", "后面")
        )));
        addComponentHead.put("codes", new ArrayList<>(Arrays.asList(
                ImmutableMap.of("type", "index", "label", "序号"),
                ImmutableMap.of("prop", "codeid", "label", "属性")
        )));
        addComponentHead.put("propulsion", new ArrayList<>(Arrays.asList(
                ImmutableMap.of("prop", "id", "label", "#DBID"),
                ImmutableMap.of("prop", "name", "label", "名称"),
                ImmutableMap.of("prop", "type", "label", "类型"),
                ImmutableMap.of("prop", "numberofengines", "label", "发动机数量(台)")
        )));
        addComponentHead.put("fuel", new ArrayList<>(Arrays.asList(
                ImmutableMap.of("prop", "id", "label", "#DBID"),
                ImmutableMap.of("prop", "type", "label", "燃油类型"),
                ImmutableMap.of("prop", "capacity", "label", "燃料容量(飞机-公斤，武器-秒，其它(电池-分钟，其它-公斤))")
        )));
        addComponentHead.put("aircraftfacilities", new ArrayList<>(Arrays.asList(
                ImmutableMap.of("prop", "id", "label", "#DBID"),
                ImmutableMap.of("prop", "type", "label", "类型"),
                ImmutableMap.of("prop", "physicalsize", "label", "物理尺寸级别"),
                ImmutableMap.of("prop", "capacity", "label", "容量"),
                ImmutableMap.of("prop", "runwaylength", "label", "跑道长度(米)")
        )));
        addComponentHead.put("magazines", new ArrayList<>(Arrays.asList(
                ImmutableMap.of("prop", "id", "label", "#DBID"),
                ImmutableMap.of("prop", "name", "label", "名称"),
                ImmutableMap.of("prop", "comments", "label", "注释"),
                ImmutableMap.of("prop", "capacity", "label", "容量")
        )));
        addComponentHead.put("warheads", new ArrayList<>(Arrays.asList(
                ImmutableMap.of("prop", "id", "label", "#DBID"),
                ImmutableMap.of("prop", "name", "label", "名称"),
                ImmutableMap.of("prop", "type", "label", "类型")
        )));
        addComponentHead.put("targets", new ArrayList<>(Arrays.asList(
                ImmutableMap.of("type", "index", "label", "序号"),
                ImmutableMap.of("prop", "codeid", "label", "目标类型")
        )));
        addComponentHead.put("dockingfacilities", new ArrayList<>(Arrays.asList(
                ImmutableMap.of("prop", "id", "label", "#DBID"),
                ImmutableMap.of("prop", "type", "label", "类型"),
                ImmutableMap.of("prop", "physicalsize", "label", "物理尺寸级别"),
                ImmutableMap.of("prop", "capacity", "label", "容量")
        )));
        addComponentHead.put("wra", new ArrayList<>(Arrays.asList(
                ImmutableMap.of("type", "index", "label", "序号"),
                ImmutableMap.of("prop", "codeid", "label", "目标类型"),
                ImmutableMap.of("prop", "weaponqty", "label", "武器齐射数"),
                ImmutableMap.of("prop", "shooterqty", "label", "齐射最大发射单元数"),
                ImmutableMap.of("prop", "selfdefencerange", "label", "自防御距离")
        )));
        addComponentHead.put("weapondamageability", new ArrayList<>(Arrays.asList(
                ImmutableMap.of("type", "index", "label", "序号"),
                ImmutableMap.of("prop", "rcs", "label", "典型RCS(m2)"),
                ImmutableMap.of("prop", "speed", "label", "典型速度(m/s)"),
                ImmutableMap.of("prop", "height", "label", "典型高度(m)"),
                ImmutableMap.of("prop", "maxrange", "label", "远界(千米)"),
                ImmutableMap.of("prop", "minrange", "label", "近界(千米)"),
                ImmutableMap.of("prop", "maxheight", "label", "高界(米)"),
                ImmutableMap.of("prop", "minheight", "label", "低界(米)"),
                ImmutableMap.of("prop", "maxapproachpoint", "label", "最大航捷(千米)"),
                ImmutableMap.of("prop", "maxfilghtpathangle", "label", "最大航路角(度)"),
                ImmutableMap.of("prop", "maxhighlowangle", "label", "最大高低角(度)"),
                ImmutableMap.of("prop", "averagespeed", "label", "弹药平均速度(m/s)"),
                ImmutableMap.of("prop", "ammunitionnum", "label", "弹药数量(枚)")
        )));
        addComponentHead.put("capabilities", new ArrayList<>(Arrays.asList(
                ImmutableMap.of("type", "index", "label", "序号"),
                ImmutableMap.of("prop", "codeid", "label", "属性")
        )));
        addComponentHead.put("frequencyilluminate", new ArrayList<>(Arrays.asList(
                ImmutableMap.of("type", "index", "label", "序号"),
                ImmutableMap.of("prop", "frequency", "label", "属性")
        )));
        addComponentHead.put("sensorgroups", new ArrayList<>(Arrays.asList(
                ImmutableMap.of("prop", "id", "label", "#DBID"),
                ImmutableMap.of("prop", "name", "label", "名称"),
                ImmutableMap.of("prop", "type", "label", "类型"),
                ImmutableMap.of("prop", "rangemax", "label", "最大作用距离(千米)")
        )));
        addComponentHead.put("electronicreconnaissancerability", new ArrayList<>(Arrays.asList(
                ImmutableMap.of("type", "index", "label", "序号"),
                ImmutableMap.of("prop", "directionaccuracy", "label", "测向精度(度)"),
                ImmutableMap.of("prop", "positionaccuracy", "label", "定位精度(米)")
        )));
        addComponentHead.put("detectability", new ArrayList<>(Arrays.asList(
                ImmutableMap.of("type", "index", "label", "序号"),
                ImmutableMap.of("prop", "rcs", "label", "典型RCS(m2)"),
                ImmutableMap.of("prop", "speed", "label", "典型速度(m/s)"),
                ImmutableMap.of("prop", "height", "label", "典型高度(m)"),
                ImmutableMap.of("prop", "maxrange", "label", "远界(千米)"),
                ImmutableMap.of("prop", "minrange", "label", "近界(千米)"),
                ImmutableMap.of("prop", "maxheight", "label", "高界(米)"),
                ImmutableMap.of("prop", "minheight", "label", "低界(米)"),
                ImmutableMap.of("prop", "maxheightangle", "label", "最高角(度)"),
                ImmutableMap.of("prop", "minheightangle", "label", "最低角(度)"),
                ImmutableMap.of("prop", "maxheadingangle", "label", "结束方位角(度)"),
                ImmutableMap.of("prop", "minheadingangle", "label", "起始方位角(度)"),
                ImmutableMap.of("prop", "frameheight", "label", "架高(米)"),
                ImmutableMap.of("prop", "accuracy", "label", "精度(度)")
        )));
        addComponentHead.put("commradiateopmodefeature", new ArrayList<>(Arrays.asList(
                ImmutableMap.of("type", "index", "label", "序号"),
                ImmutableMap.of("prop", "mode", "label", "工作模式"),
                ImmutableMap.of("prop", "status", "label", "工作状态"),
                ImmutableMap.of("prop", "type_mode", "label", "辐射源调制方式"),
                ImmutableMap.of("prop", "type_sent", "label", "数据传输类型"),
                ImmutableMap.of("prop", "frequency", "label", "频率"),
                ImmutableMap.of("prop", "pulse_width", "label", "脉宽"),
                ImmutableMap.of("prop", "is_used_by", "label", "是否默认使用该工作模式")
        )));
        addComponentHead.put("radarradiateopmodefeature", new ArrayList<>(Arrays.asList(
                ImmutableMap.of("type", "index", "label", "序号"),
                ImmutableMap.of("prop", "mode", "label", "工作模式"),
                ImmutableMap.of("prop", "status", "label", "工作状态"),
                ImmutableMap.of("prop", "frequency", "label", "频率"),
                ImmutableMap.of("prop", "pluse_repetition_period", "label", "脉冲重复周期"),
                ImmutableMap.of("prop", "pulse_width", "label", "脉宽"),
                ImmutableMap.of("prop", "pluse_series_repetition_period", "label", "脉冲串重复周期"),
                ImmutableMap.of("prop", "pluse_series_width", "label", "脉冲串脉宽"),
                ImmutableMap.of("prop", "signal_spectral_width", "label", "信号谱宽"),
                ImmutableMap.of("prop", "is_used_by", "label", "是否默认使用该工作模式")
        )));
        addComponentHead.put("performance", new ArrayList<>(Arrays.asList(
                ImmutableMap.of("type", "index", "label", "序号"),
                ImmutableMap.of("prop", "altitudeband", "label", "工作高度带序号"),
                ImmutableMap.of("prop", "throttle", "label", "油门类型"),
                ImmutableMap.of("prop", "speed", "label", "速度(节)"),
                ImmutableMap.of("prop", "altitudemin", "label", "最低海拔(米)"),
                ImmutableMap.of("prop", "altitudemax", "label", "最高海拔(米)"),
                ImmutableMap.of("prop", "consumption", "label", "燃料消耗速度(飞机-公斤/分钟，武器-秒，其它(电池-分钟，其它-公斤/分钟))")
        )));
        addComponentHead.put("weapons", new ArrayList<>(Arrays.asList(
                ImmutableMap.of("prop", "id", "label", "#DBID"),
                ImmutableMap.of("prop", "name", "label", "武器名称"),
                ImmutableMap.of("prop", "defaultload", "label", "默认装载量"),
                ImmutableMap.of("prop", "maxload", "label", "最大装载量"),
                ImmutableMap.of("prop", "rof", "label", "发射间隔(秒)"),
                ImmutableMap.of("prop", "multiple", "label", "发射单元容量")
        )));
        addComponentHead.put("loadoutweapons", new ArrayList<>(Arrays.asList(
                ImmutableMap.of("prop", "id", "label", "#DBID"),
                ImmutableMap.of("prop", "name", "label", "武器名称"),
                ImmutableMap.of("prop", "defaultload", "label", "默认装载量"),
                ImmutableMap.of("prop", "maxload", "label", "最大装载量"),
                ImmutableMap.of("prop", "rof", "label", "发射间隔(秒)"),
                ImmutableMap.of("prop", "multiple", "label", "发射单元容量"),
                ImmutableMap.of("prop", "optional", "label", "可选"),
                ImmutableMap.of("prop", "internal", "label", "内部")
        )));

        // 添加武器/弹药库的表头
        addComponentHead.put("weaponadd", new ArrayList<>(Arrays.asList(
                ImmutableMap.of("prop", "id", "label", "#DBID"),
                ImmutableMap.of("prop", "name", "label", "武器名称"),
                ImmutableMap.of("prop", "comments", "label", "注释")
        )));
        // 添加任务剖面
        addComponentHead.put("loadoutmissionprofile", new ArrayList<>(Arrays.asList(
                ImmutableMap.of("type", "index", "label", "序号"),
                ImmutableMap.of("prop", "id", "label", "#DBID"),
                ImmutableMap.of("prop", "description", "label", "名称")
        )));
        addComponentHead.put("rcs", new ArrayList<>(Arrays.asList(
                ImmutableMap.of("type", "index", "label", "序号"),
                ImmutableMap.of("prop", "rcs", "label", "RCS(m2)")
        )));
        addComponentHead.put("speed", new ArrayList<>(Arrays.asList(
                ImmutableMap.of("type", "index", "label", "序号"),
                ImmutableMap.of("prop", "speed", "label", "速度(m/s)")
        )));
        addComponentHead.put("height", new ArrayList<>(Arrays.asList(
                ImmutableMap.of("type", "index", "label", "序号"),
                ImmutableMap.of("prop", "height", "label", "高度(m)")
        )));

        mobileCategoryMap.put("None", "未分类");
        mobileCategoryMap.put("Inf", "步兵团");
        mobileCategoryMap.put("Armored", "装甲车");
        mobileCategoryMap.put("Arty", "火炮");
        mobileCategoryMap.put("SSM", "炮兵部队地地导弹");
        mobileCategoryMap.put("AAA", "防空高炮");
        mobileCategoryMap.put("SAM", "地空导弹");
        mobileCategoryMap.put("Engineer", "工程");
        mobileCategoryMap.put("Supply", "补给车");
        mobileCategoryMap.put("Radar", "监控车");
        mobileCategoryMap.put("Recon", "侦察车");
        mobileCategoryMap.put("Mech", "机械化步兵");

        beamtypeMap.put("0", "窄波束");
        beamtypeMap.put("1", "宽波束");

        mobileCategoryList.add(ImmutableMap.of("value", "None", "label", "未分类"));
        mobileCategoryList.add(ImmutableMap.of("value", "Inf", "label", "步兵团"));
        mobileCategoryList.add(ImmutableMap.of("value", "Armored", "label", "装甲车"));
        mobileCategoryList.add(ImmutableMap.of("value", "Arty", "label", "火炮"));
        mobileCategoryList.add(ImmutableMap.of("value", "SSM", "label", "炮兵部队地地导弹"));
        mobileCategoryList.add(ImmutableMap.of("value", "AAA", "label", "防空高炮"));
        mobileCategoryList.add(ImmutableMap.of("value", "SAM", "label", "地空导弹"));
        mobileCategoryList.add(ImmutableMap.of("value", "Engineer", "label", "工程"));
        mobileCategoryList.add(ImmutableMap.of("value", "Supply", "label", "补给车"));
        mobileCategoryList.add(ImmutableMap.of("value", "Radar", "label", "监控车"));
        mobileCategoryList.add(ImmutableMap.of("value", "Recon", "label", "侦察车"));
        mobileCategoryList.add(ImmutableMap.of("value", "Mech", "label", "机械化步兵"));

        beamtypeList.add(ImmutableMap.of("value", "0", "label", "窄波束"));
        beamtypeList.add(ImmutableMap.of("value", "1", "label", "宽波束"));


        fuelCapacity.add(ImmutableMap.of("value", "", "label", "全部"));
        fuelCapacity.add(ImmutableMap.of("value", "0,1000", "label", "小于等于1000"));
        fuelCapacity.add(ImmutableMap.of("value", "1001,2000", "label", "1001~2000"));
        fuelCapacity.add(ImmutableMap.of("value", "2001,3000", "label", "2001~3000"));
        fuelCapacity.add(ImmutableMap.of("value", "3001,4000", "label", "3001~4000"));
        fuelCapacity.add(ImmutableMap.of("value", "4001,5000", "label", "4001~5000"));
        fuelCapacity.add(ImmutableMap.of("value", "5001,6000", "label", "5001~6000"));
        fuelCapacity.add(ImmutableMap.of("value", "6001,7000", "label", "6001~7000"));
        fuelCapacity.add(ImmutableMap.of("value", "7001,8000", "label", "7001~8000"));
        fuelCapacity.add(ImmutableMap.of("value", "8001,9000", "label", "8001~9000"));
        fuelCapacity.add(ImmutableMap.of("value", "9001,10000", "label", "9001~10000"));
        fuelCapacity.add(ImmutableMap.of("value", "10001,100000", "label", "10001~100000"));
        fuelCapacity.add(ImmutableMap.of("value", "100001,500000", "label", "100001~500000"));
        fuelCapacity.add(ImmutableMap.of("value", "500001,1000000", "label", "500001~1000000"));
        fuelCapacity.add(ImmutableMap.of("value", "1000001,2000000", "label", "1000001~2000000"));
        fuelCapacity.add(ImmutableMap.of("value", "2000000", "label", "2000000及以上"));

        HashMap<String, String> middleMap = new HashMap<String, String>();

        middleMap.put("fieldname", "名称");
        middleMap.put("columnname", "dirname");
        treeDetailColumnList.add(middleMap);

        middleMap = new HashMap();
        middleMap.put("fieldname", "备注");
        middleMap.put("columnname", "comments");
        treeDetailColumnList.add(middleMap);

        middleMap = new HashMap();
        middleMap.put("fieldname", "创建人");
        middleMap.put("columnname", "createby");
        treeDetailColumnList.add(middleMap);

        middleMap = new HashMap();
        middleMap.put("fieldname", "创建时间");
        middleMap.put("columnname", "createtime");
        treeDetailColumnList.add(middleMap);

        middleMap = new HashMap();
        middleMap.put("fieldname", "类型");
        middleMap.put("columnname", "translate");
        treeDetailColumnList.add(middleMap);

        middleMap = new HashMap();
        middleMap.put("fieldname", "所有子分类个数");
        middleMap.put("columnname", "categorynum");
        treeDetailColumnList.add(middleMap);

        middleMap = new HashMap();
        middleMap.put("fieldname", "包含所有的实体个数");
        middleMap.put("columnname", "entitynum");
        treeDetailColumnList.add(middleMap);

        middleMap = new HashMap();
        middleMap.put("fieldname", "默认类型");
        middleMap.put("columnname", "defaultCategory");
        treeDetailColumnList.add(middleMap);

        middleMap = new HashMap();
        middleMap.put("fieldname", "默认类别");
        middleMap.put("columnname", "defaultType");
        treeDetailColumnList.add(middleMap);

        /**
         * 部队编制详情数据
         * */
        middleMap = new HashMap();
        middleMap.put("fieldname", "名称");
        middleMap.put("columnname", "dirname");
        armyTreeDetailColumnList.add(middleMap);

        middleMap = new HashMap();
        middleMap.put("fieldname", "备注");
        middleMap.put("columnname", "comments");
        armyTreeDetailColumnList.add(middleMap);

        middleMap = new HashMap();
        middleMap.put("fieldname", "创建人");
        middleMap.put("columnname", "createby");
        armyTreeDetailColumnList.add(middleMap);

        middleMap = new HashMap();
        middleMap.put("fieldname", "创建时间");
        middleMap.put("columnname", "createtime");
        armyTreeDetailColumnList.add(middleMap);

        middleMap = new HashMap();
        middleMap.put("fieldname", "所有子分类个数");
        middleMap.put("columnname", "categorynum");
        armyTreeDetailColumnList.add(middleMap);

        middleMap = new HashMap();
        middleMap.put("fieldname", "包含所有的装备和设置种类");
        middleMap.put("columnname", "equiptypenum");
        armyTreeDetailColumnList.add(middleMap);

        middleMap = new HashMap();
        middleMap.put("fieldname", "包含所有的装备和设施个数");
        middleMap.put("columnname", "equipnum");
        armyTreeDetailColumnList.add(middleMap);


        commonThrottleSelectData.add(ImmutableMap.of("value", 0, "label", "悬停"));
        commonThrottleSelectData.add(ImmutableMap.of("value", 1, "label", "低速"));
        commonThrottleSelectData.add(ImmutableMap.of("value", 2, "label", "巡航"));
        commonThrottleSelectData.add(ImmutableMap.of("value", 3, "label", "军用"));
        commonThrottleSelectData.add(ImmutableMap.of("value", 4, "label", "加力"));
        commonThrottleSelectData.add(ImmutableMap.of("value", 5, "label", "滑行"));

        commonThrottleMapData = new ImmutableMap.Builder<Integer, String>()
                .put(0, "悬停")
                .put(1, "低速")
                .put(2, "巡航")
                .put(3, "军用")
                .put(4, "加力")
                .put(5, "滑行")
                .build();

        sailThrottleSelectData.add(ImmutableMap.of("value", 1, "label", "低速"));
        sailThrottleSelectData.add(ImmutableMap.of("value", 2, "label", "巡航"));
        sailThrottleSelectData.add(ImmutableMap.of("value", 3, "label", "军用"));
        sailThrottleSelectData.add(ImmutableMap.of("value", 4, "label", "加力"));

        enumCodeTableMap = new ImmutableMap.Builder<String, String>()
                .put("dataaircraftcodes", "enumaircraftcode")
                .put("datashipcodes", "enumshipcode")
                .put("datasubmarinecodes", "enumsubmarinecode")
                .put("dataweaponcodes", "enumweaponcode")
                .put("datasensorcodes", "enumsensorcode")
                .put("datasatellitecodes", "enumsatellitecode")
                .build();
    }

    private GlobalFinalData() {

    }
}
