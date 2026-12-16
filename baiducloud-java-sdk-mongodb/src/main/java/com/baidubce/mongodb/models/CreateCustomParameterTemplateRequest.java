package com.baidubce.mongodb.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class CreateCustomParameterTemplateRequest extends BaseBceRequest {

    /**
    * 参数模板名称。长度为 1～64 个字符，首字符必须为字母或中文，仅支持中文、字母、数字以及 `-`、`_`、`.` 等字符，且不能以 `system_` 开头。
    */
    private String name;

    /**
    * 实例类型。取值：`replica`：副本集；`sharding`：分片集。
    */
    private String clusterType;

    /**
    * 数据库引擎版本。
    */
    private String engineVersion;

    /**
    * 参数模板描述。UTF-8 编码长度不超过 256 字节。
    */
    private String description;

    /**
    * 源模板 ID。基于已有模板创建自定义模板时传入。
    */
    private String sourceTemplateId;

    /**
    * parameters
    */
    private Array parameters;

    /**
    * 参数名称。
    */
    @JsonProperty("parameters[].name")
    private String parametersName;

    /**
    * 参数值。
    */
    @JsonProperty("parameters[].value")
    private String parametersValue;

    public String getName() {
        return name;
    }

    public CreateCustomParameterTemplateRequest setName(String name) {
        this.name = name;
        return this;
    }

    public String getClusterType() {
        return clusterType;
    }

    public CreateCustomParameterTemplateRequest setClusterType(String clusterType) {
        this.clusterType = clusterType;
        return this;
    }

    public String getEngineVersion() {
        return engineVersion;
    }

    public CreateCustomParameterTemplateRequest setEngineVersion(String engineVersion) {
        this.engineVersion = engineVersion;
        return this;
    }

    public String getDescription() {
        return description;
    }

    public CreateCustomParameterTemplateRequest setDescription(String description) {
        this.description = description;
        return this;
    }

    public String getSourceTemplateId() {
        return sourceTemplateId;
    }

    public CreateCustomParameterTemplateRequest setSourceTemplateId(String sourceTemplateId) {
        this.sourceTemplateId = sourceTemplateId;
        return this;
    }

    public Array getParameters() {
        return parameters;
    }

    public CreateCustomParameterTemplateRequest setParameters(Array parameters) {
        this.parameters = parameters;
        return this;
    }

    public String getParametersName() {
        return parametersName;
    }

    public CreateCustomParameterTemplateRequest setParametersName(String parametersName) {
        this.parametersName = parametersName;
        return this;
    }

    public String getParametersValue() {
        return parametersValue;
    }

    public CreateCustomParameterTemplateRequest setParametersValue(String parametersValue) {
        this.parametersValue = parametersValue;
        return this;
    }

}
