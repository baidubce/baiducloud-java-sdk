package com.baidubce.apm.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DescribeTrajectoryRequest extends BaseBceRequest {

    /**
    * 轨迹开始时间，使用 UTC 时间，精确到毫秒。
    */
    private String startTime;

    /**
    * 轨迹ID。
    */
    private String traceId;

    public String getStartTime() {
        return startTime;
    }

    public DescribeTrajectoryRequest setStartTime(String startTime) {
        this.startTime = startTime;
        return this;
    }

    public String getTraceId() {
        return traceId;
    }

    public DescribeTrajectoryRequest setTraceId(String traceId) {
        this.traceId = traceId;
        return this;
    }

}
