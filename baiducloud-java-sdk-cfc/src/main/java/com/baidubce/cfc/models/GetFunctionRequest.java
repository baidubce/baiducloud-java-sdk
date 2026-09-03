package com.baidubce.cfc.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class GetFunctionRequest extends BaseBceRequest {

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

    public GetFunctionRequest setFunctionName(String functionName) {
        this.functionName = functionName;
        return this;
    }

    public String getQualifier() {
        return qualifier;
    }

    public GetFunctionRequest setQualifier(String qualifier) {
        this.qualifier = qualifier;
        return this;
    }

}
