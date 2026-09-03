package com.baidubce.cfc.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DeleteFunctionRequest extends BaseBceRequest {

    /**
    * functionName
    */
    @JsonIgnore
    private String functionName;

    /**
    * qualifier
    */
    @JsonIgnore
    private String qualifier;

    public String getFunctionName() {
        return functionName;
    }

    public DeleteFunctionRequest setFunctionName(String functionName) {
        this.functionName = functionName;
        return this;
    }

    public String getQualifier() {
        return qualifier;
    }

    public DeleteFunctionRequest setQualifier(String qualifier) {
        this.qualifier = qualifier;
        return this;
    }

}
