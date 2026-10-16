package com.baidubce.cfc.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import java.util.Map;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ListFlowResponse extends BaseBceResponse {

    /**
    * 工作流列表；每项包含以下字段
    */
    private List<Map<String, String>> flows;

    /**
    * 工作流创建时间，ISO-8601 格式
    */
    @JsonProperty("flows[].createdTime")
    private String flowsCreatedTime;

    /**
    * 工作流定义 YAML 字符串
    */
    @JsonProperty("flows[].definition")
    private String flowsDefinition;

    /**
    * 工作流描述
    */
    @JsonProperty("flows[].description")
    private String flowsDescription;

    /**
    * 工作流最后修改时间，ISO-8601 格式
    */
    @JsonProperty("flows[].lastModifiedTime")
    private String flowsLastModifiedTime;

    /**
    * 工作流名称
    */
    @JsonProperty("flows[].name")
    private String flowsName;

    /**
    * 工作流类型，当前为 FDL
    */
    @JsonProperty("flows[].type")
    private String flowsType;

    public List<Map<String, String>> getFlows() {
        return flows;
    }

    public ListFlowResponse setFlows(List<Map<String, String>> flows) {
        this.flows = flows;
        return this;
    }

    public String getFlowsCreatedTime() {
        return flowsCreatedTime;
    }

    public ListFlowResponse setFlowsCreatedTime(String flowsCreatedTime) {
        this.flowsCreatedTime = flowsCreatedTime;
        return this;
    }

    public String getFlowsDefinition() {
        return flowsDefinition;
    }

    public ListFlowResponse setFlowsDefinition(String flowsDefinition) {
        this.flowsDefinition = flowsDefinition;
        return this;
    }

    public String getFlowsDescription() {
        return flowsDescription;
    }

    public ListFlowResponse setFlowsDescription(String flowsDescription) {
        this.flowsDescription = flowsDescription;
        return this;
    }

    public String getFlowsLastModifiedTime() {
        return flowsLastModifiedTime;
    }

    public ListFlowResponse setFlowsLastModifiedTime(String flowsLastModifiedTime) {
        this.flowsLastModifiedTime = flowsLastModifiedTime;
        return this;
    }

    public String getFlowsName() {
        return flowsName;
    }

    public ListFlowResponse setFlowsName(String flowsName) {
        this.flowsName = flowsName;
        return this;
    }

    public String getFlowsType() {
        return flowsType;
    }

    public ListFlowResponse setFlowsType(String flowsType) {
        this.flowsType = flowsType;
        return this;
    }

    @Override
    public String toString() {
        return "ListFlowResponse{" + "flows=" + flows + "\n" + "flowsCreatedTime=" + flowsCreatedTime + "\n" + "flowsDefinition=" + flowsDefinition + "\n"
                + "flowsDescription=" + flowsDescription + "\n" + "flowsLastModifiedTime=" + flowsLastModifiedTime + "\n" + "flowsName=" + flowsName + "\n" + "flowsType="
                + flowsType + "\n" + "}";
    }

}
