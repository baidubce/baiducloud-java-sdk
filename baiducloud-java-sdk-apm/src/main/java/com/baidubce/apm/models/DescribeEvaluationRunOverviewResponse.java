package com.baidubce.apm.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DescribeEvaluationRunOverviewResponse extends BaseBceResponse {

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
    * 评估任务ID及其所属策略。
    */
    private String evaluationRunId;

    /**
    * 评估策略 ID。
    */
    private String evaluationStrategyId;

    /**
    * overview
    */
    private EvalOverviewStatistics overview;

    /**
    * 各评估器表现，按评估器维度聚合，按evaluatorId升序。
    */
    private List<EvalEvaluatorStatistics> evaluatorStatistics;

    /**
    * 统计是否不完整为BLS 未扫完时间范围，或枚举分布查询达到 1000 个「评估器、取值组合」分组的上限时为 true，分布计数可能偏小。
    */
    private Boolean incomplete;

    public Boolean getSuccess() {
        return success;
    }

    public DescribeEvaluationRunOverviewResponse setSuccess(Boolean success) {
        this.success = success;
        return this;
    }

    public String getCode() {
        return code;
    }

    public DescribeEvaluationRunOverviewResponse setCode(String code) {
        this.code = code;
        return this;
    }

    public String getMessage() {
        return message;
    }

    public DescribeEvaluationRunOverviewResponse setMessage(String message) {
        this.message = message;
        return this;
    }

    public String getRequestId() {
        return requestId;
    }

    public DescribeEvaluationRunOverviewResponse setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }

    public String getEvaluationRunId() {
        return evaluationRunId;
    }

    public DescribeEvaluationRunOverviewResponse setEvaluationRunId(String evaluationRunId) {
        this.evaluationRunId = evaluationRunId;
        return this;
    }

    public String getEvaluationStrategyId() {
        return evaluationStrategyId;
    }

    public DescribeEvaluationRunOverviewResponse setEvaluationStrategyId(String evaluationStrategyId) {
        this.evaluationStrategyId = evaluationStrategyId;
        return this;
    }

    public EvalOverviewStatistics getOverview() {
        return overview;
    }

    public DescribeEvaluationRunOverviewResponse setOverview(EvalOverviewStatistics overview) {
        this.overview = overview;
        return this;
    }

    public List<EvalEvaluatorStatistics> getEvaluatorStatistics() {
        return evaluatorStatistics;
    }

    public DescribeEvaluationRunOverviewResponse setEvaluatorStatistics(List<EvalEvaluatorStatistics> evaluatorStatistics) {
        this.evaluatorStatistics = evaluatorStatistics;
        return this;
    }

    public Boolean getIncomplete() {
        return incomplete;
    }

    public DescribeEvaluationRunOverviewResponse setIncomplete(Boolean incomplete) {
        this.incomplete = incomplete;
        return this;
    }

    @Override
    public String toString() {
        return "DescribeEvaluationRunOverviewResponse{" + "success=" + success + "\n" + "code=" + code + "\n" + "message=" + message + "\n" + "requestId=" + requestId + "\n"
                + "evaluationRunId=" + evaluationRunId + "\n" + "evaluationStrategyId=" + evaluationStrategyId + "\n" + "overview=" + overview + "\n" + "evaluatorStatistics="
                + evaluatorStatistics + "\n" + "incomplete=" + incomplete + "\n" + "}";
    }

}
