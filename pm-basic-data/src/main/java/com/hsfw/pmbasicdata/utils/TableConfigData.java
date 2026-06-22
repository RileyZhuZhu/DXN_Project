package com.hsfw.pmbasicdata.utils;

import com.hsfw.dbmodule.dao.base.GetBasicDataDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.FileSystemXmlApplicationContext;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author 邓康欣
 * @date 20200927
 * @description 配置类，从TableConfig.xml中读取配置信息到对象，提供单例对象
 * */
@Component
public class TableConfigData {
    @Autowired
    GetBasicDataDao getBasicDataDao;

    /**
     * 单例模式的对象
     * */
    private static volatile TableConfigData tableConfigData;
    /**
     * 总体数据配置信息
     * */
    private HashMap<String, ArrayList<HashMap<String, Object>>> tableData;

    /**
     * 和实体/组件关联的组件配置信息
     * */
    private HashMap<String, ArrayList<HashMap<String, Object>>> componentData;

    /**
     * 和表名关联的相关配置信息
     * */
    private Map<String, Map<String, String>> tableNameData;

    /**
     * 6大实体类型和tacview的默认值对应信息
     * */
    private Map<String, Map<String, String>> tacviewDefaultValue;

    public HashMap<String, ArrayList<HashMap<String, Object>>> getTableData() {
        return tableData;
    }

    public void  setTableData(HashMap<String, ArrayList<HashMap<String, Object>>> tableData) {
        this.tableData = tableData;
    }

    public HashMap<String, ArrayList<HashMap<String, Object>>> getComponentData() {
        return componentData;
    }

    public void setComponentData(HashMap<String, ArrayList<HashMap<String, Object>>> componentData) {
        this.componentData = componentData;
    }

    public Map<String, Map<String, String>> getTableNameData() {
        return tableNameData;
    }

    public void setTableNameData(Map<String, Map<String, String>> tableNameData) {
        this.tableNameData = tableNameData;
    }

    private TableConfigData() {

    }

    @PostConstruct
    public void initColumnTip() {
        this.dealData(tableConfigData.getTableData());
        this.dealData(tableConfigData.getComponentData());
    }

    /**
     * @author 邓康欣
     * @date 20200928
     * @description xml转成的对象值都为string类型，暂时没有找到其他解决办法。现在这里做处理，根据需要把值转成具体的基本类型
     * @param tableData 要处理的数据
     * */
    private void dealData(HashMap<String, ArrayList<HashMap<String, Object>>> tableData) {
        for (Map.Entry<String, ArrayList<HashMap<String, Object>>> entry : tableData.entrySet()) {
            ArrayList<HashMap<String, Object>> data = entry.getValue();
            // 取总体数据的列注释
            String tableName = entry.getKey();
            List<HashMap<String, String>> columnTipList = getBasicDataDao.getOverallColumnTip(tableName.toUpperCase());
            data.forEach(each -> {
                // 列名
                String columnName = String.valueOf(each.get("columnname"));
                // 把列注释放入对象中
                for (int i=0; i<columnTipList.size(); i++) {
                    HashMap<String, String> map = columnTipList.get(i);
                    if (columnName.equalsIgnoreCase(map.get("column_name"))) {
                        each.put("tip", map.get("column_comment"));
                        break;
                    }
                }

                if (each.containsKey("valuetype")) {
                    String valueType = String.valueOf(each.get("valuetype"));
                    if ("int".equalsIgnoreCase(valueType)) {
                        // int类型，一定含有default_value
                        each.put("default_value", Integer.valueOf(String.valueOf(each.get("default_value"))));
                        each.put("maxvalue", Integer.valueOf(String.valueOf(each.get("maxvalue"))));
                        each.put("minvalue", Integer.valueOf(String.valueOf(each.get("minvalue"))));
                        each.put("precision", Integer.valueOf(String.valueOf(each.get("precision"))));
                    } else if ("double".equalsIgnoreCase(valueType)) {
                        // int类型，一定含有default_value
                        each.put("default_value", Double.valueOf(String.valueOf(each.get("default_value"))));
                        each.put("maxvalue", Double.valueOf(String.valueOf(each.get("maxvalue"))));
                        each.put("minvalue", Double.valueOf(String.valueOf(each.get("minvalue"))));
                        each.put("precision", Integer.valueOf(String.valueOf(each.get("precision"))));
                    } else if ("combobox".equalsIgnoreCase(valueType) && each.containsKey("default_value")) {
                        // 下拉框类型，不一定含默认值，所以需要判断是否含有key为default_value
                        Boolean number = String.valueOf(each.get("default_value")).matches("^\\d+$");
                        if (number) {
                            each.put("default_value", Integer.valueOf(String.valueOf(each.get("default_value"))));
                        }
                    }
                }
            });
        }
    }

    public static TableConfigData getInstance(){
        if (null == tableConfigData) {
            synchronized (TableConfigData.class) {
                if (null == tableConfigData) {
                    // 读取TableConfig.xml中的配置信息生成配置对象tableConfigData
                    ApplicationContext path = new FileSystemXmlApplicationContext("classpath:TableConfig.xml");
                    tableConfigData = (TableConfigData) path.getBean("configData");
                }
            }
        }
        return tableConfigData;
    }

    public Map<String, Map<String, String>> getTacviewDefaultValue() {
        return tacviewDefaultValue;
    }

    public void setTacviewDefaultValue(Map<String, Map<String, String>> tacviewDefaultValue) {
        this.tacviewDefaultValue = tacviewDefaultValue;
    }




}
