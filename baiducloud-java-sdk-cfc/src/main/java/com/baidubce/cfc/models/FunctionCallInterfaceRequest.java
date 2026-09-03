package com.baidubce.cfc.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class FunctionCallInterfaceRequest extends BaseBceRequest {

    /**
    * functionName
    */
    @JsonIgnore
    private String functionName;

    /**
    * invocationType
    */
    @JsonIgnore
    private String invocationType;

    /**
    * logType
    */
    @JsonIgnore
    private String logType;

    /**
    * qualifier
    */
    @JsonIgnore
    private String qualifier;

    public String getFunctionName() {
        return functionName;
    }

    public FunctionCallInterfaceRequest setFunctionName(String functionName) {
        this.functionName = functionName;
        return this;
    }

    public String getInvocationType() {
        return invocationType;
    }

    public FunctionCallInterfaceRequest setInvocationType(String invocationType) {
        this.invocationType = invocationType;
        return this;
    }

    public String getLogType() {
        return logType;
    }

    public FunctionCallInterfaceRequest setLogType(String logType) {
        this.logType = logType;
        return this;
    }

    public String getQualifier() {
        return qualifier;
    }

    public FunctionCallInterfaceRequest setQualifier(String qualifier) {
        this.qualifier = qualifier;
        return this;
    }

}
