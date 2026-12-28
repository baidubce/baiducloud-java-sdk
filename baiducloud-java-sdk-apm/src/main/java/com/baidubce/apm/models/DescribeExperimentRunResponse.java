package com.baidubce.apm.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DescribeExperimentRunResponse extends BaseBceResponse {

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
    * 实验记录 ID。
    */
    private String id;

    /**
    * 实验记录。
    */
    private String name;

    /**
    * 创建时间，使用 UTC 时间。
    */
    private String createdTimestamp;

    /**
    * 最近更新时间，使用 UTC 时间。
    */
    private String updatedTimestamp;

    /**
    * 结束时间，UTC时间。
    */
    private String completedTimestamp;

    /**
    * 执行状态，可选项为 PENDING - 待运行 RUNNING - 运行中 COMPLETED - 已完成 FAILED - 失败 CANCELED - 已取消。
    */
    private String state;

    /**
    * 处于当前状态的原因。
    */
    private String reason;

    /**
    * experimentStrategy
    */
    private ExperimentRunStrategy experimentStrategy;

    /**
    * dataset
    */
    private ExperimentRunDataset dataset;

    /**
    * 执行方式，可选项为 PLATFORM - 平台执行 LOCAL - 本地执行。
    */
    private String executeType;

    /**
    * target
    */
    private ExperimentRunTarget target;

    /**
    * 执行结果统计信息 成功执行结果数。
    */
    private Long successResultCount;

    /**
    * 失败执行结果数。
    */
    private Long failedResultCount;

    /**
    * 总token数。
    */
    private Long totalTokenCount;

    /**
    * 总归一化得分，只统计成功的 NUMBER 评估结果 总归一化得分。
    */
    private Double evaluationNormalizedScore;

    /**
    * 评估结果。NUMBER 返回归一化平均分，BOOLEAN 和 ENUM 返回 scoreDistribution。 评估结果。
    */
    private List<ExperimentEvaluatorScore> evaluationResults;

    public Boolean getSuccess() {
        return success;
    }

    public DescribeExperimentRunResponse setSuccess(Boolean success) {
        this.success = success;
        return this;
    }

    public String getCode() {
        return code;
    }

    public DescribeExperimentRunResponse setCode(String code) {
        this.code = code;
        return this;
    }

    public String getMessage() {
        return message;
    }

    public DescribeExperimentRunResponse setMessage(String message) {
        this.message = message;
        return this;
    }

    public String getRequestId() {
        return requestId;
    }

    public DescribeExperimentRunResponse setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }

    public String getId() {
        return id;
    }

    public DescribeExperimentRunResponse setId(String id) {
        this.id = id;
        return this;
    }

    public String getName() {
        return name;
    }

    public DescribeExperimentRunResponse setName(String name) {
        this.name = name;
        return this;
    }

    public String getCreatedTimestamp() {
        return createdTimestamp;
    }

    public DescribeExperimentRunResponse setCreatedTimestamp(String createdTimestamp) {
        this.createdTimestamp = createdTimestamp;
        return this;
    }

    public String getUpdatedTimestamp() {
        return updatedTimestamp;
    }

    public DescribeExperimentRunResponse setUpdatedTimestamp(String updatedTimestamp) {
        this.updatedTimestamp = updatedTimestamp;
        return this;
    }

    public String getCompletedTimestamp() {
        return completedTimestamp;
    }

    public DescribeExperimentRunResponse setCompletedTimestamp(String completedTimestamp) {
        this.completedTimestamp = completedTimestamp;
        return this;
    }

    public String getState() {
        return state;
    }

    public DescribeExperimentRunResponse setState(String state) {
        this.state = state;
        return this;
    }

    public String getReason() {
        return reason;
    }

    public DescribeExperimentRunResponse setReason(String reason) {
        this.reason = reason;
        return this;
    }

    public ExperimentRunStrategy getExperimentStrategy() {
        return experimentStrategy;
    }

    public DescribeExperimentRunResponse setExperimentStrategy(ExperimentRunStrategy experimentStrategy) {
        this.experimentStrategy = experimentStrategy;
        return this;
    }

    public ExperimentRunDataset getDataset() {
        return dataset;
    }

    public DescribeExperimentRunResponse setDataset(ExperimentRunDataset dataset) {
        this.dataset = dataset;
        return this;
    }

    public String getExecuteType() {
        return executeType;
    }

    public DescribeExperimentRunResponse setExecuteType(String executeType) {
        this.executeType = executeType;
        return this;
    }

    public ExperimentRunTarget getTarget() {
        return target;
    }

    public DescribeExperimentRunResponse setTarget(ExperimentRunTarget target) {
        this.target = target;
        return this;
    }

    public Long getSuccessResultCount() {
        return successResultCount;
    }

    public DescribeExperimentRunResponse setSuccessResultCount(Long successResultCount) {
        this.successResultCount = successResultCount;
        return this;
    }

    public Long getFailedResultCount() {
        return failedResultCount;
    }

    public DescribeExperimentRunResponse setFailedResultCount(Long failedResultCount) {
        this.failedResultCount = failedResultCount;
        return this;
    }

    public Long getTotalTokenCount() {
        return totalTokenCount;
    }

    public DescribeExperimentRunResponse setTotalTokenCount(Long totalTokenCount) {
        this.totalTokenCount = totalTokenCount;
        return this;
    }

    public Double getEvaluationNormalizedScore() {
        return evaluationNormalizedScore;
    }

    public DescribeExperimentRunResponse setEvaluationNormalizedScore(Double evaluationNormalizedScore) {
        this.evaluationNormalizedScore = evaluationNormalizedScore;
        return this;
    }

    public List<ExperimentEvaluatorScore> getEvaluationResults() {
        return evaluationResults;
    }

    public DescribeExperimentRunResponse setEvaluationResults(List<ExperimentEvaluatorScore> evaluationResults) {
        this.evaluationResults = evaluationResults;
        return this;
    }

    @Override
    public String toString() {
        return "DescribeExperimentRunResponse{" + "success=" + success + "\n" + "code=" + code + "\n" + "message=" + message + "\n" + "requestId=" + requestId + "\n" + "id=" + id
                + "\n" + "name=" + name + "\n" + "createdTimestamp=" + createdTimestamp + "\n" + "updatedTimestamp=" + updatedTimestamp + "\n" + "completedTimestamp="
                + completedTimestamp + "\n" + "state=" + state + "\n" + "reason=" + reason + "\n" + "experimentStrategy=" + experimentStrategy + "\n" + "dataset=" + dataset + "\n"
                + "executeType=" + executeType + "\n" + "target=" + target + "\n" + "successResultCount=" + successResultCount + "\n" + "failedResultCount=" + failedResultCount
                + "\n" + "totalTokenCount=" + totalTokenCount + "\n" + "evaluationNormalizedScore=" + evaluationNormalizedScore + "\n" + "evaluationResults=" + evaluationResults
                + "\n" + "}";
    }

}
