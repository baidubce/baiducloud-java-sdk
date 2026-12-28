package com.baidubce.apm.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ApmDescribeAlarmMetricsResponse extends BaseBceResponse {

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
    * 报警规则涉及的可查询指标。
    */
    private List<AlarmEventMetric> metrics;

    /**
    * 所有指标共用的过滤条件。
    */
    private List<AlarmEventFilter> filters;

    /**
    * 聚合周期，单位为秒。每个周期生成一个数据点。
    */
    private Integer periodSeconds;

    public Boolean getSuccess() {
        return success;
    }

    public ApmDescribeAlarmMetricsResponse setSuccess(Boolean success) {
        this.success = success;
        return this;
    }

    public String getCode() {
        return code;
    }

    public ApmDescribeAlarmMetricsResponse setCode(String code) {
        this.code = code;
        return this;
    }

    public String getMessage() {
        return message;
    }

    public ApmDescribeAlarmMetricsResponse setMessage(String message) {
        this.message = message;
        return this;
    }

    public String getRequestId() {
        return requestId;
    }

    public ApmDescribeAlarmMetricsResponse setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }

    public List<AlarmEventMetric> getMetrics() {
        return metrics;
    }

    public ApmDescribeAlarmMetricsResponse setMetrics(List<AlarmEventMetric> metrics) {
        this.metrics = metrics;
        return this;
    }

    public List<AlarmEventFilter> getFilters() {
        return filters;
    }

    public ApmDescribeAlarmMetricsResponse setFilters(List<AlarmEventFilter> filters) {
        this.filters = filters;
        return this;
    }

    public Integer getPeriodSeconds() {
        return periodSeconds;
    }

    public ApmDescribeAlarmMetricsResponse setPeriodSeconds(Integer periodSeconds) {
        this.periodSeconds = periodSeconds;
        return this;
    }

    @Override
    public String toString() {
        return "ApmDescribeAlarmMetricsResponse{" + "success=" + success + "\n" + "code=" + code + "\n" + "message=" + message + "\n" + "requestId=" + requestId + "\n"
                + "metrics=" + metrics + "\n" + "filters=" + filters + "\n" + "periodSeconds=" + periodSeconds + "\n" + "}";
    }

}
