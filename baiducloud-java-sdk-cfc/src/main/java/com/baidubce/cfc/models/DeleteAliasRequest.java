package com.baidubce.cfc.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DeleteAliasRequest extends BaseBceRequest {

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

    public String getFunctionName() {
        return functionName;
    }

    public DeleteAliasRequest setFunctionName(String functionName) {
        this.functionName = functionName;
        return this;
    }

    public String getAliasName() {
        return aliasName;
    }

    public DeleteAliasRequest setAliasName(String aliasName) {
        this.aliasName = aliasName;
        return this;
    }

}
