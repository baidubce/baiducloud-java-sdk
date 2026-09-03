package com.baidubce.cfc.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class UpdateWorkflowRequest extends BaseBceRequest {

    /**
    * 要更新的工作流的名字，最大长度: 128，最小长度: 1
    */
    private String name;

    /**
    * 类型，当前为固定值"FDL"
    */
    private String type;

    /**
    * 满足工作流语法规范的YAML定义，最大长度10000
    */
    private String definition;

    /**
    * 工作流描述信息，最大长度128
    */
    private String description;

    public String getName() {
        return name;
    }

    public UpdateWorkflowRequest setName(String name) {
        this.name = name;
        return this;
    }

    public String getType() {
        return type;
    }

    public UpdateWorkflowRequest setType(String type) {
        this.type = type;
        return this;
    }

    public String getDefinition() {
        return definition;
    }

    public UpdateWorkflowRequest setDefinition(String definition) {
        this.definition = definition;
        return this;
    }

    public String getDescription() {
        return description;
    }

    public UpdateWorkflowRequest setDescription(String description) {
        this.description = description;
        return this;
    }

}
