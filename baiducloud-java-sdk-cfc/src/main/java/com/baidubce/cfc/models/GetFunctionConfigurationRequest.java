package com.baidubce.cfc.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class GetFunctionConfigurationRequest extends BaseBceRequest {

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

    public GetFunctionConfigurationRequest setFunctionName(String functionName) {
        this.functionName = functionName;
        return this;
    }

    public String getQualifier() {
        return qualifier;
    }

    public GetFunctionConfigurationRequest setQualifier(String qualifier) {
        this.qualifier = qualifier;
        return this;
    }

}
