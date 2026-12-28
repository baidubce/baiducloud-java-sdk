package com.baidubce.apm.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class EvaluationResultGroup {
    /**
     * 聚合键，三者只返回其中一个为 数据来源为数据集时返回datasetRecordId，granule=SESSION返回sessionId，granule=TRACE返回traceId。
     */
    private String sessionId;

    /**
     * 评估对象，即被评估的应用名。
     */
    private String service;

    /**
     * 成功的 NUMBER 评分的归一化平均值，取值为 0 到 1。没有可计分的样本时可省略。
     */
    private Double normalizedScoreAvg;

    /**
     * 该条数据上的评估结果数量统计 评估结果总数 = 成功 + 失败。
     */
    private Long totalCount;

    /**
     * 成功数。
     */
    private Long successCount;

    /**
     * 失败数。
     */
    private Long failedCount;

    /**
     * 被评估数据自身的时间，单位为毫秒时间戳。跨多次运行合并时取最大值。
     */
    private Long dataTimestamp;

    /**
     * 该条数据上的评估结果，列表项结构与5.3一致。
     */
    private List<EvaluationResult> evaluationResults;

    /**
     * 链路 ID。
     */
    private String traceId;

    /**
     * 数据集记录 ID，按单个 ID 精确匹配。
     */
    private String datasetRecordId;

    public EvaluationResultGroup setSessionId(String sessionId) {
        this.sessionId = sessionId;
        return this;
    }

    public String getSessionId() {
        return this.sessionId;
    }

    public EvaluationResultGroup setService(String service) {
        this.service = service;
        return this;
    }

    public String getService() {
        return this.service;
    }

    public EvaluationResultGroup setNormalizedScoreAvg(Double normalizedScoreAvg) {
        this.normalizedScoreAvg = normalizedScoreAvg;
        return this;
    }

    public Double getNormalizedScoreAvg() {
        return this.normalizedScoreAvg;
    }

    public EvaluationResultGroup setTotalCount(Long totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public Long getTotalCount() {
        return this.totalCount;
    }

    public EvaluationResultGroup setSuccessCount(Long successCount) {
        this.successCount = successCount;
        return this;
    }

    public Long getSuccessCount() {
        return this.successCount;
    }

    public EvaluationResultGroup setFailedCount(Long failedCount) {
        this.failedCount = failedCount;
        return this;
    }

    public Long getFailedCount() {
        return this.failedCount;
    }

    public EvaluationResultGroup setDataTimestamp(Long dataTimestamp) {
        this.dataTimestamp = dataTimestamp;
        return this;
    }

    public Long getDataTimestamp() {
        return this.dataTimestamp;
    }

    public EvaluationResultGroup setEvaluationResults(List<EvaluationResult> evaluationResults) {
        this.evaluationResults = evaluationResults;
        return this;
    }

    public List<EvaluationResult> getEvaluationResults() {
        return this.evaluationResults;
    }

    public EvaluationResultGroup setTraceId(String traceId) {
        this.traceId = traceId;
        return this;
    }

    public String getTraceId() {
        return this.traceId;
    }

    public EvaluationResultGroup setDatasetRecordId(String datasetRecordId) {
        this.datasetRecordId = datasetRecordId;
        return this;
    }

    public String getDatasetRecordId() {
        return this.datasetRecordId;
    }

    @Override
    public String toString() {
        return "EvaluationResultGroup{" + "sessionId=" + sessionId + "\n" + "service=" + service + "\n" + "normalizedScoreAvg=" + normalizedScoreAvg + "\n" + "totalCount="
                + totalCount + "\n" + "successCount=" + successCount + "\n" + "failedCount=" + failedCount + "\n" + "dataTimestamp=" + dataTimestamp + "\n" + "evaluationResults="
                + evaluationResults + "\n" + "traceId=" + traceId + "\n" + "datasetRecordId=" + datasetRecordId + "\n" + "}";
    }

}