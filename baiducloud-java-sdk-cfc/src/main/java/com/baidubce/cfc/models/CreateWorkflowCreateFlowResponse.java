package com.baidubce.cfc.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class CreateWorkflowCreateFlowResponse extends BaseBceResponse {

    /**
    * 工作流的名称，只能由数字、字母、-或\\_组成，必须以字母或\\_开头，长度小于64个字符
    */
    private String name;

    /**
    * 类型，当前为固定值 \"FDL\"
    */
    private String type;

    /**
    * 满足工作流语法规范的 yaml 定义
    */
    private String definition;

    /**
    * 工作流描述，0-128字符
    */
    private String description;

    /**
    * 工作流创建时间。[ISO-8601 格式](https://www.w3.org/TR/NOTE-datetime) (YYYY-MM-DDThh:mm:ss.sTZD)
    */
    @JsonProperty("created_at")
    private String createdAt;

    /**
    * 工作流最新更新时间。[ISO-8601 格式](https://www.w3.org/TR/NOTE-datetime) (YYYY-MM-DDThh:mm:ss.sTZD)
    */
    @JsonProperty("updated_at")
    private String updatedAt;

    public String getName() {
        return name;
    }

    public CreateWorkflowCreateFlowResponse setName(String name) {
        this.name = name;
        return this;
    }

    public String getType() {
        return type;
    }

    public CreateWorkflowCreateFlowResponse setType(String type) {
        this.type = type;
        return this;
    }

    public String getDefinition() {
        return definition;
    }

    public CreateWorkflowCreateFlowResponse setDefinition(String definition) {
        this.definition = definition;
        return this;
    }

    public String getDescription() {
        return description;
    }

    public CreateWorkflowCreateFlowResponse setDescription(String description) {
        this.description = description;
        return this;
    }

    public String getCreatedAt() {
        return createdAt;
    }

    public CreateWorkflowCreateFlowResponse setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public String getUpdatedAt() {
        return updatedAt;
    }

    public CreateWorkflowCreateFlowResponse setUpdatedAt(String updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    @Override
    public String toString() {
        return "CreateWorkflowCreateFlowResponse{" + "name=" + name + "\n" + "type=" + type + "\n" + "definition=" + definition + "\n" + "description=" + description + "\n"
                + "createdAt=" + createdAt + "\n" + "updatedAt=" + updatedAt + "\n" + "}";
    }

}
