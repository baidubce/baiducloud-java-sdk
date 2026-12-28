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

    public ExperimentStrategyEvaluator setParameters(List<ExperimentStrategyParameter> parameters) {
        this.parameters = parameters;
        return this;
    }

    public List<ExperimentStrategyParameter> getParameters() {
        return this.parameters;
    }

    @Override
    public String toString() {
        return "ExperimentStrategyEvaluator{" + "id=" + id + "\n" + "parameters=" + parameters + "\n" + "}";
    }

}