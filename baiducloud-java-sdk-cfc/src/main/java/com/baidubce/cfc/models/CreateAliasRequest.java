package com.baidubce.cfc.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class CreateAliasRequest extends BaseBceRequest {

    /**
    * functionName
    */
    @JsonIgnore
    private String functionName;

    /**
    * 别名指向函数版本 ($LATEST\|[0-9]+)
    */
    @JsonProperty("FunctionVersion")
    private String functionVersion;

    /**
    * 别名名称 (?!^[0-9]+$)([a-zA-Z0-9-_]+)
    */
    @JsonProperty("Name")
    private String name;

    /**
    * 别名描述
    */
    @JsonProperty("Description")
    private String description;

    public String getFunctionName() {
        return functionName;
    }

    public CreateAliasRequest setFunctionName(String functionName) {
        this.functionName = functionName;
        return this;
    }

    public String getFunctionVersion() {
        return functionVersion;
    }

    public CreateAliasRequest setFunctionVersion(String functionVersion) {
        this.functionVersion = functionVersion;
        return this;
    }

    public String getName() {
        return name;
    }

    public CreateAliasRequest setName(String name) {
        this.name = name;
        return this;
    }

    public String getDescription() {
        return description;
    }

    public CreateAliasRequest setDescription(String description) {
        this.description = description;
        return this;
    }

}
