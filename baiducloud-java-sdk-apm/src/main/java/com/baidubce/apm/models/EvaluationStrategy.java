package com.baidubce.apm.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class EvaluationStrategy {
    /**
     * 评估策略 ID。
     */
    private String id;

    /**
     * 评估策略名称。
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

    public EvaluationStrategy setId(String id) {
        this.id = id;
        return this;
    }

    public String getId() {
        return this.id;
    }

    public EvaluationStrategy setName(String name) {
        this.name = name;
        return this;
    }

    public String getName() {
        return this.name;
    }

    public EvaluationStrategy setDescription(String description) {
        this.description = description;
        return this;
    }

    public String getDescription() {
        return this.description;
    }

    public EvaluationStrategy setCreatedTimestamp(String createdTimestamp) {
        this.createdTimestamp = createdTimestamp;
        return this;
    }

    public String getCreatedTimestamp() {
        return this.createdTimestamp;
    }

    public EvaluationStrategy setUpdatedTimestamp(String updatedTimestamp) {
        this.updatedTimestamp = updatedTimestamp;
        return this;
    }

    public String getUpdatedTimestamp() {
        return this.updatedTimestamp;
    }

    public EvaluationStrategy setRunningRunCount(Integer runningRunCount) {
        this.runningRunCount = runningRunCount;
        return this;
    }

    public Integer getRunningRunCount() {
        return this.runningRunCount;
    }

    public EvaluationStrategy setRunningRuns(List<EvalRunBrief> runningRuns) {
        this.runningRuns = runningRuns;
        return this;
    }

    public List<EvalRunBrief> getRunningRuns() {
        return this.runningRuns;
    }

    public EvaluationStrategy setDatasource(EvalDatasource datasource) {
        this.datasource = datasource;
        return this;
    }

    public EvalDatasource getDatasource() {
        return this.datasource;
    }

    public EvaluationStrategy setEvaluators(List<EvalEvaluatorBinding> evaluators) {
        this.evaluators = evaluators;
        return this;
    }

    public List<EvalEvaluatorBinding> getEvaluators() {
        return this.evaluators;
    }

    @Override
    public String toString() {
        return "EvaluationStrategy{" + "id=" + id + "\n" + "name=" + name + "\n" + "description=" + description + "\n" + "createdTimestamp=" + createdTimestamp + "\n"
                + "updatedTimestamp=" + updatedTimestamp + "\n" + "runningRunCount=" + runningRunCount + "\n" + "runningRuns=" + runningRuns + "\n" + "datasource=" + datasource
                + "\n" + "evaluators=" + evaluators + "\n" + "}";
    }

}