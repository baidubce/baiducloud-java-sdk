package com.baidubce.cfc.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DescribeFlowResponse extends BaseBceResponse {

    /**
    * 工作流名称
    */
    private String name;

    /**
    * 工作空间id
    */
    private String workspaceId;

    /**
    * 类型，当前为固定值\"FDL\"
    */
    private String type;

    /**
    * 工作流的YAML定义
    */
    private String definition;

    /**
    * 工作流创建时间。[ISO-8601](https://www.w3.org/TR/NOTE-datetime)格式 (YYYY-MM-DDThh:mm:ss.sTZD)
    */
    @JsonProperty("created_at")
    private String createdAt;

    /**
    * 工作流最新更新时间。[ISO-8601](https://www.w3.org/TR/NOTE-datetime)格式 (YYYY-MM-DDThh:mm:ss.sTZD)
    */
    @JsonProperty("updated_at")
    private String updatedAt;

    /**
    * 工作流描述
    */
    private String description;

    public String getName() {
        return name;
    }

    public DescribeFlowResponse setName(String name) {
        this.name = name;
        return this;
    }

    public String getWorkspaceId() {
        return workspaceId;
    }

    public DescribeFlowResponse setWorkspaceId(String workspaceId) {
        this.workspaceId = workspaceId;
        return this;
    }

    public String getType() {
        return type;
    }

    public DescribeFlowResponse setType(String type) {
        this.type = type;
        return this;
    }

    public String getDefinition() {
        return definition;
    }

    public DescribeFlowResponse setDefinition(String definition) {
        this.definition = definition;
        return this;
    }

    public String getCreatedAt() {
        return createdAt;
    }

    public DescribeFlowResponse setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public String getUpdatedAt() {
        return updatedAt;
    }

    public DescribeFlowResponse setUpdatedAt(String updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public String getDescription() {
        return description;
    }

    public DescribeFlowResponse setDescription(String description) {
        this.description = description;
        return this;
    }

    @Override
    public String toString() {
        return "DescribeFlowResponse{" + "name=" + name + "\n" + "workspaceId=" + workspaceId + "\n" + "type=" + type + "\n" + "definition=" + definition + "\n" + "createdAt="
                + createdAt + "\n" + "updatedAt=" + updatedAt + "\n" + "description=" + description + "\n" + "}";
    }

}
