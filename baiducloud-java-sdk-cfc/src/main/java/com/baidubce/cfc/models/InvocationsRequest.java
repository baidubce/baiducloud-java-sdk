package com.baidubce.cfc.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.io.InputStream;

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
    * 函数接收的原始事件。传递 JSON 事件时，直接发送 UTF-8 编码的 JSON 字节。同步调用上限 30 MB，异步调用上限 256 KB。
    */
    @JsonIgnore
    private InputStream body;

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

    public InputStream getBody() {
        return body;
    }

    public InvocationsRequest setBody(InputStream body) {
        this.body = body;
        return this;
    }

}
