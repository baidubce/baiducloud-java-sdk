package com.baidubce.cfc.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonValue;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class InvocationsRequest extends BaseBceRequest {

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

    /**
     * The event passed to the function. It is serialized as the complete HTTP request body.
     */
    private Object payload;

    public String getFunctionName() {
        return functionName;
    }

    public InvocationsRequest setFunctionName(String functionName) {
        this.functionName = functionName;
        return this;
    }

    public String getInvocationType() {
        return invocationType;
    }

    public InvocationsRequest setInvocationType(String invocationType) {
        this.invocationType = invocationType;
        return this;
    }

    public String getLogType() {
        return logType;
    }

    public InvocationsRequest setLogType(String logType) {
        this.logType = logType;
        return this;
    }

    public String getQualifier() {
        return qualifier;
    }

    public InvocationsRequest setQualifier(String qualifier) {
        this.qualifier = qualifier;
        return this;
    }

    @JsonValue
    public Object getPayload() {
        return payload;
    }

    public InvocationsRequest setPayload(Object payload) {
        this.payload = payload;
        return this;
    }

}
