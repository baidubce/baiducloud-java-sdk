package com.baidubce.apm.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DescribeExperimentStrategyStatisticsResponse extends BaseBceResponse {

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
    * 成功执行次数。
    */
    private Integer experimentRunSuccessCount;

    /**
    * 成功执行次数。
    */
    private Integer experimentRunFailedCount;

    /**
    * 平均执行耗时，单位为秒。
    */
    private Double experimentRunAvgLantency;

    /**
    * 总token数。
    */
    private Long totalTokenCount;

    public Boolean getSuccess() {
        return success;
    }

    public DescribeExperimentStrategyStatisticsResponse setSuccess(Boolean success) {
        this.success = success;
        return this;
    }

    public String getCode() {
        return code;
    }

    public DescribeExperimentStrategyStatisticsResponse setCode(String code) {
        this.code = code;
        return this;
    }

    public String getMessage() {
        return message;
    }

    public DescribeExperimentStrategyStatisticsResponse setMessage(String message) {
        this.message = message;
        return this;
    }

    public String getRequestId() {
        return requestId;
    }

    public DescribeExperimentStrategyStatisticsResponse setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }

    public Integer getExperimentRunSuccessCount() {
        return experimentRunSuccessCount;
    }

    public DescribeExperimentStrategyStatisticsResponse setExperimentRunSuccessCount(Integer experimentRunSuccessCount) {
        this.experimentRunSuccessCount = experimentRunSuccessCount;
        return this;
    }

    public Integer getExperimentRunFailedCount() {
        return experimentRunFailedCount;
    }

    public DescribeExperimentStrategyStatisticsResponse setExperimentRunFailedCount(Integer experimentRunFailedCount) {
        this.experimentRunFailedCount = experimentRunFailedCount;
        return this;
    }

    public Double getExperimentRunAvgLantency() {
        return experimentRunAvgLantency;
    }

    public DescribeExperimentStrategyStatisticsResponse setExperimentRunAvgLantency(Double experimentRunAvgLantency) {
        this.experimentRunAvgLantency = experimentRunAvgLantency;
        return this;
    }

    public Long getTotalTokenCount() {
        return totalTokenCount;
    }

    public DescribeExperimentStrategyStatisticsResponse setTotalTokenCount(Long totalTokenCount) {
        this.totalTokenCount = totalTokenCount;
        return this;
    }

    @Override
    public String toString() {
        return "DescribeExperimentStrategyStatisticsResponse{" + "success=" + success + "\n" + "code=" + code + "\n" + "message=" + message + "\n" + "requestId=" + requestId
                + "\n" + "experimentRunSuccessCount=" + experimentRunSuccessCount + "\n" + "experimentRunFailedCount=" + experimentRunFailedCount + "\n"
                + "experimentRunAvgLantency=" + experimentRunAvgLantency + "\n" + "totalTokenCount=" + totalTokenCount + "\n" + "}";
    }

}
