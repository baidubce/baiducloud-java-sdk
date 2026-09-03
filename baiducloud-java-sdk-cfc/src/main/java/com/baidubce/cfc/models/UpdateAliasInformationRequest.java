package com.baidubce.cfc.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class UpdateAliasInformationRequest extends BaseBceRequest {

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

    public UpdateAliasInformationRequest setFunctionName(String functionName) {
        this.functionName = functionName;
        return this;
    }

    public String getAliasName() {
        return aliasName;
    }

    public UpdateAliasInformationRequest setAliasName(String aliasName) {
        this.aliasName = aliasName;
        return this;
    }

    public String getFunctionVersion() {
        return functionVersion;
    }

    public UpdateAliasInformationRequest setFunctionVersion(String functionVersion) {
        this.functionVersion = functionVersion;
        return this;
    }

    public String getDescription() {
        return description;
    }

    public UpdateAliasInformationRequest setDescription(String description) {
        this.description = description;
        return this;
    }

}
