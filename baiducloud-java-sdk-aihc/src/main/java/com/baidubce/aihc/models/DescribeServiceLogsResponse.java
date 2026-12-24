package com.baidubce.aihc.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DescribeServiceLogsResponse extends BaseBceResponse {

    /**
    * 请求ID
    */
    private String requestId;

    /**
    * 日志条目，没有日志时为null
    */
    private List<String> logs;

    /**
    * 下次查询的分页标识，没有更多日志时为空
    */
    private String nextMarker;

    public String getRequestId() {
        return requestId;
    }

    public DescribeServiceLogsResponse setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }

    public List<String> getLogs() {
        return logs;
    }

    public DescribeServiceLogsResponse setLogs(List<String> logs) {
        this.logs = logs;
        return this;
    }

    public String getNextMarker() {
        return nextMarker;
    }

    public DescribeServiceLogsResponse setNextMarker(String nextMarker) {
        this.nextMarker = nextMarker;
        return this;
    }

    @Override
    public String toString() {
        return "DescribeServiceLogsResponse{" + "requestId=" + requestId + "\n" + "logs=" + logs + "\n" + "nextMarker=" + nextMarker + "\n" + "}";
    }

}
