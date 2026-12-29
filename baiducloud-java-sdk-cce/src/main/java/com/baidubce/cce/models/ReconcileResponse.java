package com.baidubce.cce.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ReconcileResponse {
    /**
     * 响应码
     */
    private String code;

    /**
     * 响应信息
     */
    private String message;

    /**
     * 请求 ID, 问题定位提供该 ID
     */
    private String traceID;

    /**
     * 建议信息
     */
    private Integer suggestion;

    public ReconcileResponse setCode(String code) {
        this.code = code;
        return this;
    }

    public String getCode() {
        return this.code;
    }

    public ReconcileResponse setMessage(String message) {
        this.message = message;
        return this;
    }

    public String getMessage() {
        return this.message;
    }

    public ReconcileResponse setTraceID(String traceID) {
        this.traceID = traceID;
        return this;
    }

    public String getTraceID() {
        return this.traceID;
    }

    public ReconcileResponse setSuggestion(Integer suggestion) {
        this.suggestion = suggestion;
        return this;
    }

    public Integer getSuggestion() {
        return this.suggestion;
    }

    @Override
    public String toString() {
        return "ReconcileResponse{" + "code=" + code + "\n" + "message=" + message + "\n" + "traceID=" + traceID + "\n" + "suggestion=" + suggestion + "\n" + "}";
    }

}