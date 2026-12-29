package com.baidubce.cce.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class AddonInstanceStatus {
    /**
     * 组件当前的状态
     */
    private String phase;

    /**
     * 组件状态异常时，其错误码内容
     */
    private String code;

    /**
     * 组件状态异常时，其错误详情
     */
    private String message;

    /**
     * 组件状态异常时，其故障ID
     */
    private String traceID;

    public AddonInstanceStatus setPhase(String phase) {
        this.phase = phase;
        return this;
    }

    public String getPhase() {
        return this.phase;
    }

    public AddonInstanceStatus setCode(String code) {
        this.code = code;
        return this;
    }

    public String getCode() {
        return this.code;
    }

    public AddonInstanceStatus setMessage(String message) {
        this.message = message;
        return this;
    }

    public String getMessage() {
        return this.message;
    }

    public AddonInstanceStatus setTraceID(String traceID) {
        this.traceID = traceID;
        return this;
    }

    public String getTraceID() {
        return this.traceID;
    }

    @Override
    public String toString() {
        return "AddonInstanceStatus{" + "phase=" + phase + "\n" + "code=" + code + "\n" + "message=" + message + "\n" + "traceID=" + traceID + "\n" + "}";
    }

}