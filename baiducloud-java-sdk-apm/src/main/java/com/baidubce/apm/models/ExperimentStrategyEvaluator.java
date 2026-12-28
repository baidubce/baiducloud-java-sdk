package com.baidubce.apm.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ExperimentStrategyEvaluator {
    /**
     * 评估器 ID。
     */
    private String id;

    /**
     * 评估器名称。能够查询到所绑定的评估器名称时返回。
     */
    private String name;

    /**
     * 评估器参数。
     */
    private List<ExperimentStrategyParameter> parameters;

    public ExperimentStrategyEvaluator setId(String id) {
        this.id = id;
        return this;
    }

    public String getId() {
        return this.id;
    }

    public ExperimentStrategyEvaluator setName(String name) {
        this.name = name;
        return this;
    }

    public String getName() {
        return this.name;
    }

    public ExperimentStrategyEvaluator setParameters(List<ExperimentStrategyParameter> parameters) {
        this.parameters = parameters;
        return this;
    }

    public List<ExperimentStrategyParameter> getParameters() {
        return this.parameters;
    }

    @Override
    public String toString() {
        return "ExperimentStrategyEvaluator{" + "id=" + id + "\n" + "name=" + name + "\n" + "parameters=" + parameters + "\n" + "}";
    }

}