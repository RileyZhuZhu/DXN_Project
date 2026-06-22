package com.hsfw.dbmodule.vo.wqzf;

/**
 * 多技术点对比评估结果返回
 */
import java.util.List;
import java.util.Map;

import io.swagger.annotations.ApiModelProperty;

public class AnalysisResultVo {

    @ApiModelProperty(value = "表格数据")
    private Table table;

    @ApiModelProperty(value = "雷达图数据")
    private List<RadarChart> radarChart;

    @ApiModelProperty(value = "柱状图数据")
    private List<BarChart> barChart;

    public static class Table {
        List<TableName> nameList;
        List<Object> data;
    }

    public static class TableName {
        private String label;
        private String prop;

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getProp() {
        return prop;
    }

    public void setProp(String prop) {
        this.prop = prop;
    }
    }

    /**
     * 表格项目（一级指标）
     */
    public static class TableItem {
        @ApiModelProperty(value = "指标ID")
        private Integer id;

        @ApiModelProperty(value = "指标名称")
        private String name;

        @ApiModelProperty(value = "二级指标集合")
        private List<Map<String, Object>> children;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Map<String, Object>> getChildren() {
        return children;
    }

    public void setChildren(List<Map<String, Object>> children) {
        this.children = children;
    }
    }

    /**
     * 表格子项目（二级指标）
     */
    public static class TableChildItem {
        @ApiModelProperty(value = "子指标ID")
        private Integer id;

        @ApiModelProperty(value = "子指标名称")
        private String name;

        @ApiModelProperty(value = "技术点一得分")
        private Integer score1;

        @ApiModelProperty(value = "技术点二得分")
        private Integer score2;

        @ApiModelProperty(value = "技术点三得分")
        private Integer score3;

    public Integer getScore1() {
        return score1;
    }

    public void setScore1(Integer score1) {
        this.score1 = score1;
    }

    public Integer getScore2() {
        return score2;
    }

    public void setScore2(Integer score2) {
        this.score2 = score2;
    }

    public Integer getScore3() {
        return score3;
    }

    public void setScore3(Integer score3) {
        this.score3 = score3;
    }
    }

    /**
     * 雷达图数据
     */
    public static class RadarChart {
        @ApiModelProperty(value = "一级指标")
        private String key;

        @ApiModelProperty(value = "雷达图系列数据")
        private RadarChartItem data;

    public String getKey() {
        return key;
    }

    public void setKey(String key) {
        this.key = key;
    }

    public RadarChartItem getData() {
        return data;
    }

    public void setData(RadarChartItem data) {
        this.data = data;
    }
    }

    public static class RadarChartItem {
        @ApiModelProperty(value = "雷达图指标")
        private List<Indicator> indicator;

        @ApiModelProperty(value = "雷达图系列数据")
        private List<SeriesData> seriesData;

    public List<Indicator> getIndicator() {
        return indicator;
    }

    public void setIndicator(List<Indicator> indicator) {
        this.indicator = indicator;
    }

    public List<SeriesData> getSeriesData() {
        return seriesData;
    }

    public void setSeriesData(List<SeriesData> seriesData) {
        this.seriesData = seriesData;
    }
    }

    /**
     * 雷达图指标
     */
    public static class Indicator {
        @ApiModelProperty(value = "指标名称")
        private String name;

        @ApiModelProperty(value = "指标最大值")
        private Integer max;

    public Integer getMax() {
        return max;
    }

    public void setMax(Integer max) {
        this.max = max;
    }
    }

    /**
     * 雷达图系列数据
     */
    public static class SeriesData {
        @ApiModelProperty(value = "技术点名称")
        private String name;

        @ApiModelProperty(value = "技术点数据")
        private List<Double> data;
    }

    /**
     * 柱状图数据
     */
    public static class BarChart {
        
        private String key;

        @ApiModelProperty(value = "技术点数值列表")
        private BarChartItem data;
    }
    public static class BarChartItem {
        @ApiModelProperty(value = "技术点名称")
        private List<String> name;

        @ApiModelProperty(value = "技术点数值")
        private List<Double> value;

    public List<Double> getValue() {
        return value;
    }

    public void setValue(List<Double> value) {
        this.value = value;
    }
    }

    public Table getTable() {
        return table;
    }
    public List<RadarChart> getRadarChart() {
        return radarChart;
    }
    public List<BarChart> getBarChart() {
        return barChart;
    }
    public void setTable(Table table) {
        this.table = table;
    }
    public void setRadarChart(List<RadarChart> radarChart) {
        this.radarChart = radarChart;
    }
    public void setBarChart(List<BarChart> barChart) {
        this.barChart = barChart;
    }


}