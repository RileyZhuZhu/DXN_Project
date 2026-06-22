package com.hsfw.pmefficencyanaly;

import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONUtil;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import org.dom4j.Document;
import org.dom4j.Element;
import org.dom4j.io.OutputFormat;
import org.dom4j.io.SAXReader;
import org.dom4j.io.XMLWriter;
import org.junit.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.io.File;
import java.io.FileOutputStream;
import java.util.List;
import java.util.Map;
import java.util.Set;

@SpringBootTest
public class JsonTOXml {
    private static final String STR_JSON="[\n" +
            "    {\n" +
            "        \"RegionalRoute_MissionAreaList\": [\n" +
            "            {\n" +
            "                \"RegionalRoute_MissionArea\": {\n" +
            "                }\n" +
            "            },\n" +
            "            {\n" +
            "                \"RegionalRoute_MissionArea\": {\n" +
            "                }\n" +
            "            }\n" +
            "        ]\n" +
            "    }\n" +
            "]";
    /**
     * 将json字符串转换成xml
     *
     * @param json
     *            json字符串
     * @param parentElement
     *            xml根节点
     * @throws Exception
     */
    public static Element jsonToXml2(String json, Element parentElement) throws Exception {
        Element ee = null;
        JSONArray list = JSONUtil.parseArray(json);
        for (int i = 0; i <list.size() ; i++) {
            JsonObject jsonObject = JsonParser.parseString(list.get(i).toString()).getAsJsonObject();
            ee = toXml(jsonObject, parentElement, null);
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
    public static Element toXml(JsonElement jsonElement, Element parentElement, String name) {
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
                currentElement = parentElement.addElement(name);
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
     *
     * @param element   父节点
     * @param name      子节点的名字
     * @param value     子节点的值
     */
    public static void addAttribute(Element element, String name, String value) {
        System.out.println(name);
        //增加子节点，并为子节点赋值
        Element el = element.addElement(name);
        el.addText(value);
    }
    @Test
    public static void main(String[] args) throws Exception {
        SAXReader saxReader = new SAXReader();
        File file = new File("C:\\Users\\QW\\Desktop\\xml\\联合反潜.scen.xml");
        Document document = saxReader.read(file);
        Element root1 = document.getRootElement();
        Element root =  root1.element("CExperimentalDesignModel").addElement("DesignDetailList").addElement("CExperimentalDesignDetailModel").addElement("RegionalRouteModel"); //默认根节点
        //推演设置
//        List<Element> deduceModelElemts = root.elements("DesignDetailList");
//        if(deduceModelElemts.size() > 0){
//            for (Element child: deduceModelElemts) {
//                root.remove(child);
//            }
//        }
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