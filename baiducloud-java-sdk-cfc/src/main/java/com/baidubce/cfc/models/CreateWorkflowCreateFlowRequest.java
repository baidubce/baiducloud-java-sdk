package com.baidubce.cfc.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class CreateWorkflowCreateFlowRequest extends BaseBceRequest {

    /**
    * 工作流的名字，最大长度: 128，最小长度: 1
    */
    private String name;

    /**
    * 类型，当前为固定值 "FDL"
    */
    private String type;

    /**
    * 自定义的 yaml，最大长度10000
    */
    private String definition;

    /**
    * 一个简短的说明 0-128字符
    */
    private String description;

    public String getName() {
        return name;
    }

    public CreateWorkflowCreateFlowRequest setName(String name) {
        this.name = name;
        return this;
    }

    public String getType() {
        return type;
    }

    public CreateWorkflowCreateFlowRequest setType(String type) {
        this.type = type;
        return this;
    }

    public String getDefinition() {
        return definition;
    }

    public CreateWorkflowCreateFlowRequest setDefinition(String definition) {
        this.definition = definition;
        return this;
    }

    public String getDescription() {
        return description;
    }

    public CreateWorkflowCreateFlowRequest setDescription(String description) {
        this.description = description;
        return this;
    }

}
