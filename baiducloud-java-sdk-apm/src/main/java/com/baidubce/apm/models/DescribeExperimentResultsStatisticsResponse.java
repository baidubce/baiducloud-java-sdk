package com.baidubce.apm.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DescribeExperimentResultsStatisticsResponse extends BaseBceResponse {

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
    * 
    */
    private List<EvalScoreDistributionItem> evaluationScoreDistribution;

    /**
    * 成功评估的样本数。
    */
    private Long evaluationSuccessCount;

    public Boolean getSuccess() {
        return success;
    }

    public DescribeExperimentResultsStatisticsResponse setSuccess(Boolean success) {
        this.success = success;
        return this;
    }

    public String getCode() {
        return code;
    }

    public DescribeExperimentResultsStatisticsResponse setCode(String code) {
        this.code = code;
        return this;
    }

    public String getMessage() {
        return message;
    }

    public DescribeExperimentResultsStatisticsResponse setMessage(String message) {
        this.message = message;
        return this;
    }

    public String getRequestId() {
        return requestId;
    }

    public DescribeExperimentResultsStatisticsResponse setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }

    public List<EvalScoreDistributionItem> getEvaluationScoreDistribution() {
        return evaluationScoreDistribution;
    }

    public DescribeExperimentResultsStatisticsResponse setEvaluationScoreDistribution(List<EvalScoreDistributionItem> evaluationScoreDistribution) {
        this.evaluationScoreDistribution = evaluationScoreDistribution;
        return this;
    }

    public Long getEvaluationSuccessCount() {
        return evaluationSuccessCount;
    }

    public DescribeExperimentResultsStatisticsResponse setEvaluationSuccessCount(Long evaluationSuccessCount) {
        this.evaluationSuccessCount = evaluationSuccessCount;
        return this;
    }

    @Override
    public String toString() {
        return "DescribeExperimentResultsStatisticsResponse{" + "success=" + success + "\n" + "code=" + code + "\n" + "message=" + message + "\n" + "requestId=" + requestId + "\n"
                + "evaluationScoreDistribution=" + evaluationScoreDistribution + "\n" + "evaluationSuccessCount=" + evaluationSuccessCount + "\n" + "}";
    }

}
