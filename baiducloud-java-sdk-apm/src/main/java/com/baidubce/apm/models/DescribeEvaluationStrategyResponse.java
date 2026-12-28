package com.baidubce.apm.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DescribeEvaluationStrategyResponse extends BaseBceResponse {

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
    * 评估策略 ID。
    */
    private String id;

    /**
    * 策略名称。
    */
    private String name;

    /**
    * 策略描述。
    */
    private String description;

    /**
    * 创建时间，使用 UTC 时间。
    */
    private String createdTimestamp;

    /**
    * 最近更新时间，使用 UTC 时间。
    */
    private String updatedTimestamp;

    /**
    * 等于runningRuns长度，只统计RUNNING任务。
    */
    private Integer runningRunCount;

    /**
    * 与当前策略绑定的正在运行任务。无任务时返回[]。
    */
    private List<EvalRunBrief> runningRuns;

    /**
    * datasource
    */
    private EvalDatasource datasource;

    /**
    * 绑定的评估器。
    */
    private List<EvalEvaluatorBinding> evaluators;

    public Boolean getSuccess() {
        return success;
    }

    public DescribeEvaluationStrategyResponse setSuccess(Boolean success) {
        this.success = success;
        return this;
    }

    public String getCode() {
        return code;
    }

    public DescribeEvaluationStrategyResponse setCode(String code) {
        this.code = code;
        return this;
    }

    public String getMessage() {
        return message;
    }

    public DescribeEvaluationStrategyResponse setMessage(String message) {
        this.message = message;
        return this;
    }

    public String getRequestId() {
        return requestId;
    }

    public DescribeEvaluationStrategyResponse setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }

    public String getId() {
        return id;
    }

    public DescribeEvaluationStrategyResponse setId(String id) {
        this.id = id;
        return this;
    }

    public String getName() {
        return name;
    }

    public DescribeEvaluationStrategyResponse setName(String name) {
        this.name = name;
        return this;
    }

    public String getDescription() {
        return description;
    }

    public DescribeEvaluationStrategyResponse setDescription(String description) {
        this.description = description;
        return this;
    }

    public String getCreatedTimestamp() {
        return createdTimestamp;
    }

    public DescribeEvaluationStrategyResponse setCreatedTimestamp(String createdTimestamp) {
        this.createdTimestamp = createdTimestamp;
        return this;
    }

    public String getUpdatedTimestamp() {
        return updatedTimestamp;
    }

    public DescribeEvaluationStrategyResponse setUpdatedTimestamp(String updatedTimestamp) {
        this.updatedTimestamp = updatedTimestamp;
        return this;
    }

    public Integer getRunningRunCount() {
        return runningRunCount;
    }

    public DescribeEvaluationStrategyResponse setRunningRunCount(Integer runningRunCount) {
        this.runningRunCount = runningRunCount;
        return this;
    }

    public List<EvalRunBrief> getRunningRuns() {
        return runningRuns;
    }

    public DescribeEvaluationStrategyResponse setRunningRuns(List<EvalRunBrief> runningRuns) {
        this.runningRuns = runningRuns;
        return this;
    }

    public EvalDatasource getDatasource() {
        return datasource;
    }

    public DescribeEvaluationStrategyResponse setDatasource(EvalDatasource datasource) {
        this.datasource = datasource;
        return this;
    }

    public List<EvalEvaluatorBinding> getEvaluators() {
        return evaluators;
    }

    public DescribeEvaluationStrategyResponse setEvaluators(List<EvalEvaluatorBinding> evaluators) {
        this.evaluators = evaluators;
        return this;
    }

    @Override
    public String toString() {
        return "DescribeEvaluationStrategyResponse{" + "success=" + success + "\n" + "code=" + code + "\n" + "message=" + message + "\n" + "requestId=" + requestId + "\n" + "id="
                + id + "\n" + "name=" + name + "\n" + "description=" + description + "\n" + "createdTimestamp=" + createdTimestamp + "\n" + "updatedTimestamp=" + updatedTimestamp
                + "\n" + "runningRunCount=" + runningRunCount + "\n" + "runningRuns=" + runningRuns + "\n" + "datasource=" + datasource + "\n" + "evaluators=" + evaluators + "\n"
                + "}";
    }

}
