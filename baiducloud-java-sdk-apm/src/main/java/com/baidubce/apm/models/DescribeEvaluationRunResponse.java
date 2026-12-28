package com.baidubce.apm.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DescribeEvaluationRunResponse extends BaseBceResponse {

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
    * 评估任务 ID。
    */
    private String id;

    /**
    * 任务自身名称，与策略名称独立。
    */
    private String name;

    /**
    * 任务创建时选择的判定模型。
    */
    private String llmApiId;

    /**
    * llmApi
    */
    private EvalRunLlmApi llmApi;

    /**
    * 策略ID。
    */
    private String evaluationStrategyId;

    /**
    * 策略当前名称，策略已删除时为空。
    */
    private String evaluationStrategyName;

    /**
    * 创建时间，使用 UTC 时间。
    */
    private String createdTimestamp;

    /**
    * 运行开始时间，UTC时间。
    */
    private String beginTimestamp;

    /**
    * 运行结束时间，UTC时间，未结束时不返回。
    */
    private String endTimestamp;

    /**
    * 运行状态，可选项为 RUNNING - 运行中 COMPLETED - 已完成 FAILED - 失败 TERMINATED - 已终止。
    */
    private String state;

    /**
    * 处于当前状态的原因。
    */
    private String stateReason;

    /**
    * 统计数据 已评估总数 = successCount + failedCount。
    */
    private Long totalCount;

    /**
    * 成功评估数。
    */
    private Long successCount;

    /**
    * 失败评估数。
    */
    private Long failedCount;

    /**
    * 评估样本数。
    */
    private Long dataCount;

    /**
    * 成功的 NUMBER 评分的归一化平均值，取值为 0 到 1。没有可计分的样本时可省略。
    */
    private Double normalizedScoreAvg;

    /**
    * 消耗token总数（输入 + 输出）。
    */
    private Long tokenCountSum;

    /**
    * = tokenCountSum / totalCount。
    */
    private Double tokenCountAvg;

    /**
    * 评估耗时总和，单位为毫秒。
    */
    private Long durationMsSum;

    /**
    * = durationMsSum / totalCount。
    */
    private Double durationMsAvg;

    /**
    * 按评估器的统计，每个产出过结果的评估器一项。还没有结果时返回[]。
    */
    private List<EvalRunEvaluatorSummary> evaluatorSummaries;

    /**
    * runStrategy
    */
    private EvalRunMode runStrategy;

    public Boolean getSuccess() {
        return success;
    }

    public DescribeEvaluationRunResponse setSuccess(Boolean success) {
        this.success = success;
        return this;
    }

    public String getCode() {
        return code;
    }

    public DescribeEvaluationRunResponse setCode(String code) {
        this.code = code;
        return this;
    }

    public String getMessage() {
        return message;
    }

    public DescribeEvaluationRunResponse setMessage(String message) {
        this.message = message;
        return this;
    }

    public String getRequestId() {
        return requestId;
    }

    public DescribeEvaluationRunResponse setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }

    public String getId() {
        return id;
    }

    public DescribeEvaluationRunResponse setId(String id) {
        this.id = id;
        return this;
    }

    public String getName() {
        return name;
    }

    public DescribeEvaluationRunResponse setName(String name) {
        this.name = name;
        return this;
    }

    public String getLlmApiId() {
        return llmApiId;
    }

    public DescribeEvaluationRunResponse setLlmApiId(String llmApiId) {
        this.llmApiId = llmApiId;
        return this;
    }

    public EvalRunLlmApi getLlmApi() {
        return llmApi;
    }

    public DescribeEvaluationRunResponse setLlmApi(EvalRunLlmApi llmApi) {
        this.llmApi = llmApi;
        return this;
    }

    public String getEvaluationStrategyId() {
        return evaluationStrategyId;
    }

    public DescribeEvaluationRunResponse setEvaluationStrategyId(String evaluationStrategyId) {
        this.evaluationStrategyId = evaluationStrategyId;
        return this;
    }

    public String getEvaluationStrategyName() {
        return evaluationStrategyName;
    }

    public DescribeEvaluationRunResponse setEvaluationStrategyName(String evaluationStrategyName) {
        this.evaluationStrategyName = evaluationStrategyName;
        return this;
    }

    public String getCreatedTimestamp() {
        return createdTimestamp;
    }

    public DescribeEvaluationRunResponse setCreatedTimestamp(String createdTimestamp) {
        this.createdTimestamp = createdTimestamp;
        return this;
    }

    public String getBeginTimestamp() {
        return beginTimestamp;
    }

    public DescribeEvaluationRunResponse setBeginTimestamp(String beginTimestamp) {
        this.beginTimestamp = beginTimestamp;
        return this;
    }

    public String getEndTimestamp() {
        return endTimestamp;
    }

    public DescribeEvaluationRunResponse setEndTimestamp(String endTimestamp) {
        this.endTimestamp = endTimestamp;
        return this;
    }

    public String getState() {
        return state;
    }

    public DescribeEvaluationRunResponse setState(String state) {
        this.state = state;
        return this;
    }

    public String getStateReason() {
        return stateReason;
    }

    public DescribeEvaluationRunResponse setStateReason(String stateReason) {
        this.stateReason = stateReason;
        return this;
    }

    public Long getTotalCount() {
        return totalCount;
    }

    public DescribeEvaluationRunResponse setTotalCount(Long totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public Long getSuccessCount() {
        return successCount;
    }

    public DescribeEvaluationRunResponse setSuccessCount(Long successCount) {
        this.successCount = successCount;
        return this;
    }

    public Long getFailedCount() {
        return failedCount;
    }

    public DescribeEvaluationRunResponse setFailedCount(Long failedCount) {
        this.failedCount = failedCount;
        return this;
    }

    public Long getDataCount() {
        return dataCount;
    }

    public DescribeEvaluationRunResponse setDataCount(Long dataCount) {
        this.dataCount = dataCount;
        return this;
    }

    public Double getNormalizedScoreAvg() {
        return normalizedScoreAvg;
    }

    public DescribeEvaluationRunResponse setNormalizedScoreAvg(Double normalizedScoreAvg) {
        this.normalizedScoreAvg = normalizedScoreAvg;
        return this;
    }

    public Long getTokenCountSum() {
        return tokenCountSum;
    }

    public DescribeEvaluationRunResponse setTokenCountSum(Long tokenCountSum) {
        this.tokenCountSum = tokenCountSum;
        return this;
    }

    public Double getTokenCountAvg() {
        return tokenCountAvg;
    }

    public DescribeEvaluationRunResponse setTokenCountAvg(Double tokenCountAvg) {
        this.tokenCountAvg = tokenCountAvg;
        return this;
    }

    public Long getDurationMsSum() {
        return durationMsSum;
    }

    public DescribeEvaluationRunResponse setDurationMsSum(Long durationMsSum) {
        this.durationMsSum = durationMsSum;
        return this;
    }

    public Double getDurationMsAvg() {
        return durationMsAvg;
    }

    public DescribeEvaluationRunResponse setDurationMsAvg(Double durationMsAvg) {
        this.durationMsAvg = durationMsAvg;
        return this;
    }

    public List<EvalRunEvaluatorSummary> getEvaluatorSummaries() {
        return evaluatorSummaries;
    }

    public DescribeEvaluationRunResponse setEvaluatorSummaries(List<EvalRunEvaluatorSummary> evaluatorSummaries) {
        this.evaluatorSummaries = evaluatorSummaries;
        return this;
    }

    public EvalRunMode getRunStrategy() {
        return runStrategy;
    }

    public DescribeEvaluationRunResponse setRunStrategy(EvalRunMode runStrategy) {
        this.runStrategy = runStrategy;
        return this;
    }

    @Override
    public String toString() {
        return "DescribeEvaluationRunResponse{" + "success=" + success + "\n" + "code=" + code + "\n" + "message=" + message + "\n" + "requestId=" + requestId + "\n" + "id=" + id
                + "\n" + "name=" + name + "\n" + "llmApiId=" + llmApiId + "\n" + "llmApi=" + llmApi + "\n" + "evaluationStrategyId=" + evaluationStrategyId + "\n"
                + "evaluationStrategyName=" + evaluationStrategyName + "\n" + "createdTimestamp=" + createdTimestamp + "\n" + "beginTimestamp=" + beginTimestamp + "\n"
                + "endTimestamp=" + endTimestamp + "\n" + "state=" + state + "\n" + "stateReason=" + stateReason + "\n" + "totalCount=" + totalCount + "\n" + "successCount="
                + successCount + "\n" + "failedCount=" + failedCount + "\n" + "dataCount=" + dataCount + "\n" + "normalizedScoreAvg=" + normalizedScoreAvg + "\n"
                + "tokenCountSum=" + tokenCountSum + "\n" + "tokenCountAvg=" + tokenCountAvg + "\n" + "durationMsSum=" + durationMsSum + "\n" + "durationMsAvg=" + durationMsAvg
                + "\n" + "evaluatorSummaries=" + evaluatorSummaries + "\n" + "runStrategy=" + runStrategy + "\n" + "}";
    }

}
