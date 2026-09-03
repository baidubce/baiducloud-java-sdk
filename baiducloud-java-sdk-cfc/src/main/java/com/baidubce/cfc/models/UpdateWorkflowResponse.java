package com.baidubce.cfc.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class UpdateWorkflowResponse extends BaseBceResponse {

    /**
    * 工作流的名称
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
    * 工作流YAML定义
    */
    private String definition;

    /**
    * 工作流描述信息
    */
    private String description;

    /**
    * 工作流创建时间。[ISO-8601](https://www.w3.org/TR/NOTE-datetime)格式 (YYYY-MM-DDThh:mm:ss.sTZD)
    */
    @JsonProperty("created_at")
    private String createdAt;

    /**
    * 工作流更新时间。[ISO-8601](https://www.w3.org/TR/NOTE-datetime)格式 (YYYY-MM-DDThh:mm:ss.sTZD)
    */
    @JsonProperty("updated_at")
    private String updatedAt;

    public String getName() {
        return name;
    }

    public UpdateWorkflowResponse setName(String name) {
        this.name = name;
        return this;
    }

    public String getWorkspaceId() {
        return workspaceId;
    }

    public UpdateWorkflowResponse setWorkspaceId(String workspaceId) {
        this.workspaceId = workspaceId;
        return this;
    }

    public String getType() {
        return type;
    }

    public UpdateWorkflowResponse setType(String type) {
        this.type = type;
        return this;
    }

    public String getDefinition() {
        return definition;
    }

    public UpdateWorkflowResponse setDefinition(String definition) {
        this.definition = definition;
        return this;
    }

    public String getDescription() {
        return description;
    }

    public UpdateWorkflowResponse setDescription(String description) {
        this.description = description;
        return this;
    }

    public String getCreatedAt() {
        return createdAt;
    }

    public UpdateWorkflowResponse setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public String getUpdatedAt() {
        return updatedAt;
    }

    public UpdateWorkflowResponse setUpdatedAt(String updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    @Override
    public String toString() {
        return "UpdateWorkflowResponse{" + "name=" + name + "\n" + "workspaceId=" + workspaceId + "\n" + "type=" + type + "\n" + "definition=" + definition + "\n" + "description="
                + description + "\n" + "createdAt=" + createdAt + "\n" + "updatedAt=" + updatedAt + "\n" + "}";
    }

}
