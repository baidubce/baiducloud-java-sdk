package com.baidubce.apm.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DescribeAgentMetricDataResponse extends BaseBceResponse {

    /**
    * 请求是否成功。
    */
    private Boolean success;

    /**
    * 业务状态码。成功时为 OK。
    */
    private String code;

    /**
    * 错误说明，成功时可省略。
    */
    private String message;

    /**
    * 失败时返回的请求 ID。
    */
    private String requestId;

    /**
    * 时序曲线列表，每个维度组合一条。
    */
    private List<AgentTimeSeries> timeseries;

    /**
    * BLS未扫完整个时间范围或查询结果被截断时为true，统计可能偏小。
    */
    private Boolean incomplete;

    public Boolean getSuccess() {
        return success;
    }

    public DescribeAgentMetricDataResponse setSuccess(Boolean success) {
        this.success = success;
        return this;
    }

    public String getCode() {
        return code;
    }

    public DescribeAgentMetricDataResponse setCode(String code) {
        this.code = code;
        return this;
    }

    public String getMessage() {
        return message;
    }

    public DescribeAgentMetricDataResponse setMessage(String message) {
        this.message = message;
        return this;
    }

    public String getRequestId() {
        return requestId;
    }

    public DescribeAgentMetricDataResponse setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }

    public List<AgentTimeSeries> getTimeseries() {
        return timeseries;
    }

    public DescribeAgentMetricDataResponse setTimeseries(List<AgentTimeSeries> timeseries) {
        this.timeseries = timeseries;
        return this;
    }

    public Boolean getIncomplete() {
        return incomplete;
    }

    public DescribeAgentMetricDataResponse setIncomplete(Boolean incomplete) {
        this.incomplete = incomplete;
        return this;
    }

    @Override
    public String toString() {
        return "DescribeAgentMetricDataResponse{" + "success=" + success + "\n" + "code=" + code + "\n" + "message=" + message + "\n" + "requestId=" + requestId + "\n"
                + "timeseries=" + timeseries + "\n" + "incomplete=" + incomplete + "\n" + "}";
    }

}
