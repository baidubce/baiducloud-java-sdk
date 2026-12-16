package com.baidubce.mongodb.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class UpdateCustomParameterTemplateRequest extends BaseBceRequest {

    /**
    * templateId
    */
    @JsonIgnore
    private String templateId;

    /**
    * 参数模板名称。
    */
    private String name;

    /**
    * 实例类型。创建后不可修改。
    */
    private String clusterType;

    /**
    * 数据库引擎版本。创建后不可修改。
    */
    private String engineVersion;

    /**
    * 参数模板描述。UTF-8 编码长度不超过 256 字节。
    */
    private String description;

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

    public String getTemplateId() {
        return templateId;
    }

    public UpdateCustomParameterTemplateRequest setTemplateId(String templateId) {
        this.templateId = templateId;
        return this;
    }

    public String getName() {
        return name;
    }

    public UpdateCustomParameterTemplateRequest setName(String name) {
        this.name = name;
        return this;
    }

    public String getClusterType() {
        return clusterType;
    }

    public UpdateCustomParameterTemplateRequest setClusterType(String clusterType) {
        this.clusterType = clusterType;
        return this;
    }

    public String getEngineVersion() {
        return engineVersion;
    }

    public UpdateCustomParameterTemplateRequest setEngineVersion(String engineVersion) {
        this.engineVersion = engineVersion;
        return this;
    }

    public String getDescription() {
        return description;
    }

    public UpdateCustomParameterTemplateRequest setDescription(String description) {
        this.description = description;
        return this;
    }

    public Array getParameters() {
        return parameters;
    }

    public UpdateCustomParameterTemplateRequest setParameters(Array parameters) {
        this.parameters = parameters;
        return this;
    }

    public String getParametersName() {
        return parametersName;
    }

    public UpdateCustomParameterTemplateRequest setParametersName(String parametersName) {
        this.parametersName = parametersName;
        return this;
    }

    public String getParametersValue() {
        return parametersValue;
    }

    public UpdateCustomParameterTemplateRequest setParametersValue(String parametersValue) {
        this.parametersValue = parametersValue;
        return this;
    }

}
