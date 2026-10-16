package com.baidubce.cfc.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class UpdateAliasRequest extends BaseBceRequest {

    /**
    * functionName
    */
    @JsonIgnore
    private String functionName;

    /**
    * aliasName
    */
    @JsonIgnore
    private String aliasName;

    /**
    * 别名指向函数版本(($LATEST\|[0-9]+)
    */
    @JsonProperty("FunctionVersion")
    private String functionVersion;

    /**
    * 别名描述
    */
    @JsonProperty("Description")
    private String description;

    public String getFunctionName() {
        return functionName;
    }

    public UpdateAliasRequest setFunctionName(String functionName) {
        this.functionName = functionName;
        return this;
    }

    public String getAliasName() {
        return aliasName;
    }

    public UpdateAliasRequest setAliasName(String aliasName) {
        this.aliasName = aliasName;
        return this;
    }

    public String getFunctionVersion() {
        return functionVersion;
    }

    public UpdateAliasRequest setFunctionVersion(String functionVersion) {
        this.functionVersion = functionVersion;
        return this;
    }

    public String getDescription() {
        return description;
    }

    public UpdateAliasRequest setDescription(String description) {
        this.description = description;
        return this;
    }

}
