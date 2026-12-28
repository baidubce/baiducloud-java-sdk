package com.baidubce.apm.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class AnnotationTrace {
    /**
     * 必填。
     */
    private String traceId;

    /**
     * 必填，该 Trace 的开始时间。
     */
    private String startTime;

    /**
     * 必填，该 Trace 的结束时间。
     */
    private String endTime;

    public AnnotationTrace setTraceId(String traceId) {
        this.traceId = traceId;
        return this;
    }

    public String getTraceId() {
        return this.traceId;
    }

    public AnnotationTrace setStartTime(String startTime) {
        this.startTime = startTime;
        return this;
    }

    public String getStartTime() {
        return this.startTime;
    }

    public AnnotationTrace setEndTime(String endTime) {
        this.endTime = endTime;
        return this;
    }

    public String getEndTime() {
        return this.endTime;
    }

    @Override
    public String toString() {
        return "AnnotationTrace{" + "traceId=" + traceId + "\n" + "startTime=" + startTime + "\n" + "endTime=" + endTime + "\n" + "}";
    }

}