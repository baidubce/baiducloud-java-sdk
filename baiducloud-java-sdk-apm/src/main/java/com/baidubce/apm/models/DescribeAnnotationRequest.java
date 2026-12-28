package com.baidubce.apm.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DescribeAnnotationRequest extends BaseBceRequest {

    /**
    * 要查询的 Trace ID。
    */
    private String traceId;

    public String getTraceId() {
        return traceId;
    }

    public DescribeAnnotationRequest setTraceId(String traceId) {
        this.traceId = traceId;
        return this;
    }

}
