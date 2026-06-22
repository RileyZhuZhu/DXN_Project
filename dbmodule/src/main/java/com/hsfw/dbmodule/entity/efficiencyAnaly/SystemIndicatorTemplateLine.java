package com.hsfw.dbmodule.entity.efficiencyAnaly;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * @author 邓康欣
 * @date 20200106
 * @description 体系关联节点的属性
 */
public class SystemIndicatorTemplateLine implements Serializable {
    private Integer id;
    @ApiModelProperty(value = "模板ID")
    private Integer templateId;
    @ApiModelProperty(value = "父节点ID")
    private Integer parentId;
    @ApiModelProperty(value = "节点名称")
    private String nodeName;
    @ApiModelProperty(value = "节点CODE")
    private String nodeCode;
    @ApiModelProperty(value = "指标ID")
    private Integer indicatorId;
    @ApiModelProperty(value = "权重")
    private BigDecimal weight;
    @ApiModelProperty(value = "创建人")
    private String createUser;

    @ApiModelProperty(value = "归0点数")
    private String pointZero;

    @ApiModelProperty(value = "中间折点点数")
    private String pointMiddle;
    @ApiModelProperty(value = "归一点数")
    private String pointOne;
    @ApiModelProperty(value = "创建时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createDate;
    @ApiModelProperty(value = "修改人")
    private String updateUser;
    @ApiModelProperty(value = "更新日期")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date updateDate;

    @ApiModelProperty(value = "效用函数")
    private String nodeFunction;

    @ApiModelProperty(value = "满意值")
    private String goodValue;

    @ApiModelProperty(value = "不满意值")
    private String badValue;

    @ApiModelProperty(value = "折点值")
    private String turnValue;

    @ApiModelProperty(value = "折点函数")
    private String turnWorkValue;

    @ApiModelProperty(value = "节点描述")
    private String nodeDesc;
    @ApiModelProperty(value = "父节点Key")
    private String parentName;
    private String expression;

    private static final long serialVersionUID = 1L;
    private List<Integer> lineIds;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getTemplateId() {
        return templateId;
    }

    public void setTemplateId(Integer templateId) {
        this.templateId = templateId;
    }

    public Integer getParentId() {
        return parentId;
    }

    public void setParentId(Integer parentId) {
        this.parentId = parentId;
    }

    public String getNodeName() {
        return nodeName;
    }

    public void setNodeName(String nodeName) {
        this.nodeName = nodeName;
    }

    public String getNodeCode() {
        return nodeCode;
    }

    public void setNodeCode(String nodeCode) {
        this.nodeCode = nodeCode;
    }

    public Integer getIndicatorId() {
        return indicatorId;
    }

    public void setIndicatorId(Integer indicatorId) {
        this.indicatorId = indicatorId;
    }

    public BigDecimal getWeight() {
        return weight;
    }

    public void setWeight(BigDecimal weight) {
        this.weight = weight;
    }

    public String getCreateUser() {
        return createUser;
    }

    public void setCreateUser(String createUser) {
        this.createUser = createUser;
    }

    public String getPointZero() {
        return pointZero;
    }

    public void setPointZero(String pointZero) {
        this.pointZero = pointZero;
    }

    public String getPointMiddle() {
        return pointMiddle;
    }

    public void setPointMiddle(String pointMiddle) {
        this.pointMiddle = pointMiddle;
    }

    public String getPointOne() {
        return pointOne;
    }

    public void setPointOne(String pointOne) {
        this.pointOne = pointOne;
    }

    public Date getCreateDate() {
        return createDate;
    }

    public void setCreateDate(Date createDate) {
        this.createDate = createDate;
    }

    public String getUpdateUser() {
        return updateUser;
    }

    public void setUpdateUser(String updateUser) {
        this.updateUser = updateUser;
    }

    public Date getUpdateDate() {
        return updateDate;
    }

    public void setUpdateDate(Date updateDate) {
        this.updateDate = updateDate;
    }

    public String getNodeFunction() {
        return nodeFunction;
    }

    public void setNodeFunction(String nodeFunction) {
        this.nodeFunction = nodeFunction;
    }

    public String getGoodValue() {
        return goodValue;
    }

    public void setGoodValue(String goodValue) {
        this.goodValue = goodValue;
    }

    public String getBadValue() {
        return badValue;
    }

    public void setBadValue(String badValue) {
        this.badValue = badValue;
    }

    public String getTurnValue() {
        return turnValue;
    }

    public void setTurnValue(String turnValue) {
        this.turnValue = turnValue;
    }

    public String getTurnWorkValue() {
        return turnWorkValue;
    }

    public void setTurnWorkValue(String turnWorkValue) {
        this.turnWorkValue = turnWorkValue;
    }

    public String getNodeDesc() {
        return nodeDesc;
    }

    public void setNodeDesc(String nodeDesc) {
        this.nodeDesc = nodeDesc;
    }

    public String getParentName() {
        return parentName;
    }

    public void setParentName(String parentName) {
        this.parentName = parentName;
    }

    public List<Integer> getLineIds() {
        return lineIds;
    }

    public void setLineIds(List<Integer> lineIds) {
        this.lineIds = lineIds;
    }

    public String getExpression() {
        return expression;
    }

    public void setExpression(String expression) {
        this.expression = expression;
    }
}