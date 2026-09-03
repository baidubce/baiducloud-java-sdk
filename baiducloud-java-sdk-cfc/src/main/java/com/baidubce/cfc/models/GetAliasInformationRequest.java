package com.baidubce.cfc.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class GetAliasInformationRequest extends BaseBceRequest {

    /**
    * aliasName
    */
    @JsonIgnore
    private String aliasName;

    /**
    * functionName
    */
    @JsonIgnore
    private String functionName;

    public String getAliasName() {
        return aliasName;
    }

    public GetAliasInformationRequest setAliasName(String aliasName) {
        this.aliasName = aliasName;
        return this;
    }

    public String getFunctionName() {
        return functionName;
    }

    public GetAliasInformationRequest setFunctionName(String functionName) {
        this.functionName = functionName;
        return this;
    }

}
