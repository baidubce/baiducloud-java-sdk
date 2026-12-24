package com.baidubce.cfc.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class CreateFlowRequest extends BaseBceRequest {

    /**
    * 工作流名称，长度为 1 至 128 个字符。
    */
    private String name;

    /**
    * 工作流类型，当前固定为 FDL。
    */
    private String type;

    /**
    * YAML 格式的工作流定义，最长 10000 个字符。以 JSON 字符串传入，换行符须转义。
    */
    private String definition;

    /**
    * 工作流描述，最多 128 个字符。
    */
    private String description;

    public String getName() {
        return name;
    }

    public CreateFlowRequest setName(String name) {
        this.name = name;
        return this;
    }

    public String getType() {
        return type;
    }

    public CreateFlowRequest setType(String type) {
        this.type = type;
        return this;
    }

    public String getDefinition() {
        return definition;
    }

    public CreateFlowRequest setDefinition(String definition) {
        this.definition = definition;
        return this;
    }

    public String getDescription() {
        return description;
    }

    public CreateFlowRequest setDescription(String description) {
        this.description = description;
        return this;
    }

}
