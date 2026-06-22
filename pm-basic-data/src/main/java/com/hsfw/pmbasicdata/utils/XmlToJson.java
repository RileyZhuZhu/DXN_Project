package com.hsfw.pmbasicdata.utils;

import cn.hutool.json.JSONObject;
import cn.hutool.json.XML;
import org.dom4j.Element;
import org.dom4j.io.OutputFormat;
import org.dom4j.io.XMLWriter;
import org.springframework.stereotype.Component;

import java.io.StringWriter;

@Component
public class XmlToJson {
    /**
     * xml 转json
     *@author xupei
     *@date 2023/4/12 12:00
     *@param
     *@return java.lang.String
     */
    public JSONObject convert(String xmlString){
        JSONObject jsonObject = XML.toJSONObject(xmlString);
        return jsonObject;
    }
    /**
     * 节点转成字符串
     *@author xupei
     *@date 2023/4/12 12:09
     *@param
     *@return java.lang.String
     */
    public String nodeToString(Element node) throws Exception{
        StringWriter sw = new StringWriter();
        OutputFormat format = OutputFormat.createPrettyPrint();
        XMLWriter writer = new XMLWriter(sw,format);
        writer.write(node);
        writer.flush();
        return sw.toString();
    }
}
