package com.baidubce.cfc.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class WorkflowListListflowResponse extends BaseBceResponse {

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

    public WorkflowListListflowResponse setFlows(List<Map<String, String>> flows) {
        this.flows = flows;
        return this;
    }

    public String getFlowsCreatedTime() {
        return flowsCreatedTime;
    }

    public WorkflowListListflowResponse setFlowsCreatedTime(String flowsCreatedTime) {
        this.flowsCreatedTime = flowsCreatedTime;
        return this;
    }

    public String getFlowsDefinition() {
        return flowsDefinition;
    }

    public WorkflowListListflowResponse setFlowsDefinition(String flowsDefinition) {
        this.flowsDefinition = flowsDefinition;
        return this;
    }

    public String getFlowsDescription() {
        return flowsDescription;
    }

    public WorkflowListListflowResponse setFlowsDescription(String flowsDescription) {
        this.flowsDescription = flowsDescription;
        return this;
    }

    public String getFlowsLastModifiedTime() {
        return flowsLastModifiedTime;
    }

    public WorkflowListListflowResponse setFlowsLastModifiedTime(String flowsLastModifiedTime) {
        this.flowsLastModifiedTime = flowsLastModifiedTime;
        return this;
    }

    public String getFlowsName() {
        return flowsName;
    }

    public WorkflowListListflowResponse setFlowsName(String flowsName) {
        this.flowsName = flowsName;
        return this;
    }

    public String getFlowsType() {
        return flowsType;
    }

    public WorkflowListListflowResponse setFlowsType(String flowsType) {
        this.flowsType = flowsType;
        return this;
    }

    @Override
    public String toString() {
        return "WorkflowListListflowResponse{" + "flows=" + flows + "\n" + "flowsCreatedTime=" + flowsCreatedTime + "\n" + "flowsDefinition=" + flowsDefinition + "\n"
                + "flowsDescription=" + flowsDescription + "\n" + "flowsLastModifiedTime=" + flowsLastModifiedTime + "\n" + "flowsName=" + flowsName + "\n" + "flowsType="
                + flowsType + "\n" + "}";
    }

}
