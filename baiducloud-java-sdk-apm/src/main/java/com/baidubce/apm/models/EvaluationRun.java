package com.baidubce.apm.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class EvaluationRun {
    /**
     * 评估任务 ID。
     */
    private String id;

    /**
     * 评估任务名称。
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
     * 按评估器的统计，结构见4.3。
     */
    private List<EvalRunEvaluatorSummary> evaluatorSummaries;

    /**
     * runStrategy
     */
    private EvalRunMode runStrategy;

    public EvaluationRun setId(String id) {
        this.id = id;
        return this;
    }

    public String getId() {
        return this.id;
    }

    public EvaluationRun setName(String name) {
        this.name = name;
        return this;
    }

    public String getName() {
        return this.name;
    }

    public EvaluationRun setLlmApiId(String llmApiId) {
        this.llmApiId = llmApiId;
        return this;
    }

    public String getLlmApiId() {
        return this.llmApiId;
    }

    public EvaluationRun setLlmApi(EvalRunLlmApi llmApi) {
        this.llmApi = llmApi;
        return this;
    }

    public EvalRunLlmApi getLlmApi() {
        return this.llmApi;
    }

    public EvaluationRun setEvaluationStrategyId(String evaluationStrategyId) {
        this.evaluationStrategyId = evaluationStrategyId;
        return this;
    }

    public String getEvaluationStrategyId() {
        return this.evaluationStrategyId;
    }

    public EvaluationRun setEvaluationStrategyName(String evaluationStrategyName) {
        this.evaluationStrategyName = evaluationStrategyName;
        return this;
    }

    public String getEvaluationStrategyName() {
        return this.evaluationStrategyName;
    }

    public EvaluationRun setCreatedTimestamp(String createdTimestamp) {
        this.createdTimestamp = createdTimestamp;
        return this;
    }

    public String getCreatedTimestamp() {
        return this.createdTimestamp;
    }

    public EvaluationRun setBeginTimestamp(String beginTimestamp) {
        this.beginTimestamp = beginTimestamp;
        return this;
    }

    public String getBeginTimestamp() {
        return this.beginTimestamp;
    }

    public EvaluationRun setEndTimestamp(String endTimestamp) {
        this.endTimestamp = endTimestamp;
        return this;
    }

    public String getEndTimestamp() {
        return this.endTimestamp;
    }

    public EvaluationRun setState(String state) {
        this.state = state;
        return this;
    }

    public String getState() {
        return this.state;
    }

    public EvaluationRun setStateReason(String stateReason) {
        this.stateReason = stateReason;
        return this;
    }

    public String getStateReason() {
        return this.stateReason;
    }

    public EvaluationRun setTotalCount(Long totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public Long getTotalCount() {
        return this.totalCount;
    }

    public EvaluationRun setSuccessCount(Long successCount) {
        this.successCount = successCount;
        return this;
    }

    public Long getSuccessCount() {
        return this.successCount;
    }

    public EvaluationRun setFailedCount(Long failedCount) {
        this.failedCount = failedCount;
        return this;
    }

    public Long getFailedCount() {
        return this.failedCount;
    }

    public EvaluationRun setDataCount(Long dataCount) {
        this.dataCount = dataCount;
        return this;
    }

    public Long getDataCount() {
        return this.dataCount;
    }

    public EvaluationRun setNormalizedScoreAvg(Double normalizedScoreAvg) {
        this.normalizedScoreAvg = normalizedScoreAvg;
        return this;
    }

    public Double getNormalizedScoreAvg() {
        return this.normalizedScoreAvg;
    }

    public EvaluationRun setTokenCountSum(Long tokenCountSum) {
        this.tokenCountSum = tokenCountSum;
        return this;
    }

    public Long getTokenCountSum() {
        return this.tokenCountSum;
    }

    public EvaluationRun setTokenCountAvg(Double tokenCountAvg) {
        this.tokenCountAvg = tokenCountAvg;
        return this;
    }

    public Double getTokenCountAvg() {
        return this.tokenCountAvg;
    }

    public EvaluationRun setDurationMsSum(Long durationMsSum) {
        this.durationMsSum = durationMsSum;
        return this;
    }

    public Long getDurationMsSum() {
        return this.durationMsSum;
    }

    public EvaluationRun setDurationMsAvg(Double durationMsAvg) {
        this.durationMsAvg = durationMsAvg;
        return this;
    }

    public Double getDurationMsAvg() {
        return this.durationMsAvg;
    }

    public EvaluationRun setEvaluatorSummaries(List<EvalRunEvaluatorSummary> evaluatorSummaries) {
        this.evaluatorSummaries = evaluatorSummaries;
        return this;
    }

    public List<EvalRunEvaluatorSummary> getEvaluatorSummaries() {
        return this.evaluatorSummaries;
    }

    public EvaluationRun setRunStrategy(EvalRunMode runStrategy) {
        this.runStrategy = runStrategy;
        return this;
    }

    public EvalRunMode getRunStrategy() {
        return this.runStrategy;
    }

    @Override
    public String toString() {
        return "EvaluationRun{" + "id=" + id + "\n" + "name=" + name + "\n" + "llmApiId=" + llmApiId + "\n" + "llmApi=" + llmApi + "\n" + "evaluationStrategyId="
                + evaluationStrategyId + "\n" + "evaluationStrategyName=" + evaluationStrategyName + "\n" + "createdTimestamp=" + createdTimestamp + "\n" + "beginTimestamp="
                + beginTimestamp + "\n" + "endTimestamp=" + endTimestamp + "\n" + "state=" + state + "\n" + "stateReason=" + stateReason + "\n" + "totalCount=" + totalCount + "\n"
                + "successCount=" + successCount + "\n" + "failedCount=" + failedCount + "\n" + "dataCount=" + dataCount + "\n" + "normalizedScoreAvg=" + normalizedScoreAvg + "\n"
                + "tokenCountSum=" + tokenCountSum + "\n" + "tokenCountAvg=" + tokenCountAvg + "\n" + "durationMsSum=" + durationMsSum + "\n" + "durationMsAvg=" + durationMsAvg
                + "\n" + "evaluatorSummaries=" + evaluatorSummaries + "\n" + "runStrategy=" + runStrategy + "\n" + "}";
    }

}