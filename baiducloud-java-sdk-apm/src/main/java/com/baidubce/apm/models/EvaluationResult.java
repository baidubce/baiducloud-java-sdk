package com.baidubce.apm.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class EvaluationResult {
    /**
     * 评估结果 ID。
     */
    private String id;

    /**
     * 评估器ID。
     */
    private String evaluatorId;

    /**
     * 评估器名称。
     */
    private String evaluatorName;

    /**
     * 聚合键，三者只返回其中一个为 数据来源为数据集时返回datasetRecordId，granule=SESSION返回sessionId，granule=TRACE返回traceId。
     */
    private String sessionId;

    /**
     * 评估对象，即被评估的应用名。
     */
    private String service;

    /**
     * 评估状态。
     */
    private String state;

    /**
     * 处于当前状态的原因。
     */
    private String stateReason;

    /**
     * 得分类型。NUMBER 为数值，BOOLEAN 为布尔，ENUM 为枚举。
     */
    private String scoreType;

    /**
     * 原始得分，仅评估成功且评分类型为 NUMBER 时返回。
     */
    private Double score;

    /**
     * 归一化得分，仅评估成功且评分类型为 NUMBER 时返回。
     */
    private Double normalizedScore;

    /**
     * 评分结果字符串列表，执行失败时为空数组。
     */
    private List<String> scoreValues;

    /**
     * 评估耗时，单位为毫秒。
     */
    private Long durationMs;

    /**
     * 输入token数。
     */
    private Long inputTokenCount;

    /**
     * 输出token数。
     */
    private Long outputTokenCount;

    /**
     * token总数。
     */
    private Long totalTokenCount;

    /**
     * 评估方法，LLM_AS_A_JUDGE 表示模型评估，AGENT_AS_A_JUDGE 表示智能体评估，CODE_AS_A_JUDGE 表示代码评估。
     */
    private String method;

    /**
     * 模型名称。
     */
    private String modelName;

    /**
     * 评估开始时间，单位为毫秒时间戳。
     */
    private Long startedTimestamp;

    /**
     * 评估结束时间，单位为毫秒时间戳。
     */
    private Long finishedTimestamp;

    /**
     * 链路 ID。
     */
    private String traceId;

    /**
     * 数据集记录 ID，按单个 ID 精确匹配。
     */
    private String datasetRecordId;

    public EvaluationResult setId(String id) {
        this.id = id;
        return this;
    }

    public String getId() {
        return this.id;
    }

    public EvaluationResult setEvaluatorId(String evaluatorId) {
        this.evaluatorId = evaluatorId;
        return this;
    }

    public String getEvaluatorId() {
        return this.evaluatorId;
    }

    public EvaluationResult setEvaluatorName(String evaluatorName) {
        this.evaluatorName = evaluatorName;
        return this;
    }

    public String getEvaluatorName() {
        return this.evaluatorName;
    }

    public EvaluationResult setSessionId(String sessionId) {
        this.sessionId = sessionId;
        return this;
    }

    public String getSessionId() {
        return this.sessionId;
    }

    public EvaluationResult setService(String service) {
        this.service = service;
        return this;
    }

    public String getService() {
        return this.service;
    }

    public EvaluationResult setState(String state) {
        this.state = state;
        return this;
    }

    public String getState() {
        return this.state;
    }

    public EvaluationResult setStateReason(String stateReason) {
        this.stateReason = stateReason;
        return this;
    }

    public String getStateReason() {
        return this.stateReason;
    }

    public EvaluationResult setScoreType(String scoreType) {
        this.scoreType = scoreType;
        return this;
    }

    public String getScoreType() {
        return this.scoreType;
    }

    public EvaluationResult setScore(Double score) {
        this.score = score;
        return this;
    }

    public Double getScore() {
        return this.score;
    }

    public EvaluationResult setNormalizedScore(Double normalizedScore) {
        this.normalizedScore = normalizedScore;
        return this;
    }

    public Double getNormalizedScore() {
        return this.normalizedScore;
    }

    public EvaluationResult setScoreValues(List<String> scoreValues) {
        this.scoreValues = scoreValues;
        return this;
    }

    public List<String> getScoreValues() {
        return this.scoreValues;
    }

    public EvaluationResult setDurationMs(Long durationMs) {
        this.durationMs = durationMs;
        return this;
    }

    public Long getDurationMs() {
        return this.durationMs;
    }

    public EvaluationResult setInputTokenCount(Long inputTokenCount) {
        this.inputTokenCount = inputTokenCount;
        return this;
    }

    public Long getInputTokenCount() {
        return this.inputTokenCount;
    }

    public EvaluationResult setOutputTokenCount(Long outputTokenCount) {
        this.outputTokenCount = outputTokenCount;
        return this;
    }

    public Long getOutputTokenCount() {
        return this.outputTokenCount;
    }

    public EvaluationResult setTotalTokenCount(Long totalTokenCount) {
        this.totalTokenCount = totalTokenCount;
        return this;
    }

    public Long getTotalTokenCount() {
        return this.totalTokenCount;
    }

    public EvaluationResult setMethod(String method) {
        this.method = method;
        return this;
    }

    public String getMethod() {
        return this.method;
    }

    public EvaluationResult setModelName(String modelName) {
        this.modelName = modelName;
        return this;
    }

    public String getModelName() {
        return this.modelName;
    }

    public EvaluationResult setStartedTimestamp(Long startedTimestamp) {
        this.startedTimestamp = startedTimestamp;
        return this;
    }

    public Long getStartedTimestamp() {
        return this.startedTimestamp;
    }

    public EvaluationResult setFinishedTimestamp(Long finishedTimestamp) {
        this.finishedTimestamp = finishedTimestamp;
        return this;
    }

    public Long getFinishedTimestamp() {
        return this.finishedTimestamp;
    }

    public EvaluationResult setTraceId(String traceId) {
        this.traceId = traceId;
        return this;
    }

    public String getTraceId() {
        return this.traceId;
    }

    public EvaluationResult setDatasetRecordId(String datasetRecordId) {
        this.datasetRecordId = datasetRecordId;
        return this;
    }

    public String getDatasetRecordId() {
        return this.datasetRecordId;
    }

    @Override
    public String toString() {
        return "EvaluationResult{" + "id=" + id + "\n" + "evaluatorId=" + evaluatorId + "\n" + "evaluatorName=" + evaluatorName + "\n" + "sessionId=" + sessionId + "\n"
                + "service=" + service + "\n" + "state=" + state + "\n" + "stateReason=" + stateReason + "\n" + "scoreType=" + scoreType + "\n" + "score=" + score + "\n"
                + "normalizedScore=" + normalizedScore + "\n" + "scoreValues=" + scoreValues + "\n" + "durationMs=" + durationMs + "\n" + "inputTokenCount=" + inputTokenCount
                + "\n" + "outputTokenCount=" + outputTokenCount + "\n" + "totalTokenCount=" + totalTokenCount + "\n" + "method=" + method + "\n" + "modelName=" + modelName + "\n"
                + "startedTimestamp=" + startedTimestamp + "\n" + "finishedTimestamp=" + finishedTimestamp + "\n" + "traceId=" + traceId + "\n" + "datasetRecordId="
                + datasetRecordId + "\n" + "}";
    }

}