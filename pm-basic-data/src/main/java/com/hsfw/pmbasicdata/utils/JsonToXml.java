package com.hsfw.pmbasicdata.utils;

import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONUtil;
import com.google.gson.*;
import org.dom4j.Document;
import org.dom4j.DocumentHelper;
import org.dom4j.Element;
import org.dom4j.io.OutputFormat;
import org.dom4j.io.XMLWriter;
import org.springframework.stereotype.Component;
import java.io.File;
import java.io.FileOutputStream;
import java.util.Map;
import java.util.Set;

@Component
public class JsonToXml {
    private static final String STR_JSON = "{\n" +
            "                    \"RegionalRoute_MissionArea\": {\n" +
            "                        \"MissionAreas\": [],\n" +
            "                        \"MissionTypes\": [\n" +
            "                            {\n" +
            "                                \"MissionType\": \"3\"\n" +
            "                            },\n" +
            "                            {\n" +
            "                                \"MissionType\": \"5\"\n" +
            "                            }\n" +
            "                        ],\n" +
            "                        \"SideGuid\": \"53aeabd1-7018-4c23-a887-cee3b2010526\"\n" +
            "                    }\n" +
            "                }";
    /**
     * 将json字符串转换成xml
     *
     * @param json
     *            json字符串
     * @param parentElement
     *            xml根节点
     * @throws Exception
     */
    public  Element jsonToXml2(String json, Element parentElement) throws Exception {
        Element ee = null;
        JSONArray list = JSONUtil.parseArray(json);
        for (int i = 0; i <list.size() ; i++) {
            JsonObject jsonObject = JsonParser.parseString(list.get(i).toString()).getAsJsonObject();
             ee = toXml(jsonObject, parentElement, null);
        }
        return ee;
    }
    /**
      *
      *@author xupei
      *@date 2023/5/18 10:57
      *@param
      *@return org.dom4j.Element
    */
    public  Element jsonToXml(String json, Element parentElement) throws Exception {
        Element ee = null;
        JSONArray list = JSONUtil.parseArray(json);
        for (int i = 0; i <list.size() ; i++) {
            JsonObject jsonObject = JsonParser.parseString(list.get(i).toString()).getAsJsonObject();
            ee = toXml2(jsonObject, parentElement, null);
        }
        return ee;
    }
    /**
     * 将json字符串转换成xml
     *
     * @param jsonElement
     *            待解析json对象元素
     * @param parentElement
     *            上一层xml的dom对象
     * @param name
     *            父节点
     */
    public  Element toXml(JsonElement jsonElement, Element parentElement, String name) {
        if (jsonElement instanceof JsonArray) {
            //是json数据，需继续解析
            JsonArray sonJsonArray = (JsonArray)jsonElement;
            for (int i = 0; i < sonJsonArray.size(); i++) {
                JsonElement arrayElement = sonJsonArray.get(i);
                toXml(arrayElement, parentElement, name);
            }
        }else if (jsonElement instanceof JsonObject) {
            //说明是一个json对象字符串，需要继续解析
            JsonObject sonJsonObject = (JsonObject) jsonElement;
            Element currentElement = null;
            if (name != null) {
                if(parentElement.element("Sensors") != null && name.equals("Sensors")){
                    //处理任务，合并成一个节点 Postures
                    currentElement = parentElement.element("Sensors");
                }else{
                    currentElement = parentElement.addElement(name);
                }
            }
            Set<Map.Entry<String, JsonElement>> set = sonJsonObject.entrySet();
            for (Map.Entry<String, JsonElement> s : set) {
                toXml(s.getValue(), currentElement != null ? currentElement : parentElement, s.getKey());
            }
        } else {
            //说明是一个键值对的key,可以作为节点插入了
            addAttribute(parentElement, name, jsonElement.getAsString());
        }
        return parentElement;
    }
    /**
     * 将json字符串转换成xml
     * 区域航线特殊处理（RegionalRoute_MissionAreaList，RegionalRoute_TaskRouteList）
     * @param jsonElement
     *            待解析json对象元素
     * @param parentElement
     *            上一层xml的dom对象
     * @param name
     *            父节点
     */
    public  Element toXml2(JsonElement jsonElement, Element parentElement, String name) {
        if (jsonElement instanceof JsonArray) {
            //是json数据，需继续解析
            JsonArray sonJsonArray = (JsonArray)jsonElement;
            for (int i = 0; i < sonJsonArray.size(); i++) {
                JsonElement arrayElement = sonJsonArray.get(i);
                toXml2(arrayElement, parentElement, name);
            }
        }else if (jsonElement instanceof JsonObject) {
            //说明是一个json对象字符串，需要继续解析
            JsonObject sonJsonObject = (JsonObject) jsonElement;
            Element currentElement = null;
            if (name != null) {
                //处理任务区域，合并成一个节点
                if(parentElement.element("RegionalRoute_MissionAreaList") != null && name.equals("RegionalRoute_MissionAreaList")){
                    currentElement = parentElement.element("RegionalRoute_MissionAreaList");
                }else if(parentElement.element("RegionalRoute_TaskRouteList") != null && name.equals("RegionalRoute_TaskRouteList")){
                    //处理任务航线，合并成一个节点
                    currentElement = parentElement.element("RegionalRoute_TaskRouteList");
                }else if(parentElement.element("TaskList") != null && name.equals("TaskList")){
                    //处理任务，合并成一个节点 UnitTaskList
                    currentElement = parentElement.element("TaskList");
                }else if(parentElement.element("UnitTaskList") != null && name.equals("UnitTaskList")){
                    //处理任务，合并成一个节点
                    currentElement = parentElement.element("UnitTaskList");
                }else if(parentElement.element("Postures") != null && name.equals("Postures")){
                    //处理任务，合并成一个节点 Postures
                    currentElement = parentElement.element("Postures");
                }else if(parentElement.element("MW") != null && name.equals("MW")){
                    //处理任务，合并成一个节点 Postures
                    currentElement = parentElement.element("MW");
                }else{
                    currentElement = parentElement.addElement(name);
                }
            }
            Set<Map.Entry<String, JsonElement>> set = sonJsonObject.entrySet();
            for (Map.Entry<String, JsonElement> s : set) {
                toXml2(s.getValue(), currentElement != null ? currentElement : parentElement, s.getKey());
            }
        } else {
            //说明是一个键值对的key,可以作为节点插入了
            addAttribute(parentElement, name, jsonElement.getAsString());
        }
        return parentElement;
    }
    /**
     *
     * @param element   父节点
     * @param name      子节点的名字
     * @param value     子节点的值
     */
    public  void addAttribute(Element element, String name, String value) {
        //增加子节点，并为子节点赋值
        Element el = element.addElement(name);
        el.addText(value);
    }

    public void main(String[] args) throws Exception {

        Document document = DocumentHelper.createDocument();
        Element root =  document.addElement("stakeapply"); //默认根节点
        Element el = jsonToXml2(STR_JSON, root);
        System.out.println(el.asXML());
        try {
            //生成xml文件
            String fileName = "test.xml";
            OutputFormat format = OutputFormat.createPrettyPrint();
            format.setEncoding("UTF-8"); // 指定XML编码
            format.setExpandEmptyElements(true);//自动添加闭合标签
            document.setXMLEncoding("UTF-8");
            //指定文件路径，名字，格式
            XMLWriter writer = new XMLWriter(
                    new FileOutputStream(new File("D:" + File.separator + fileName)), format);
            writer.write(document);
            writer.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
