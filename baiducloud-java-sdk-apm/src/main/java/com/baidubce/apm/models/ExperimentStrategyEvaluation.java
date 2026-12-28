package com.baidubce.apm.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ExperimentStrategyEvaluation {
    /**
     * 评估器列表。
     */
    private List<ExperimentStrategyEvaluator> evaluators;

    /**
     * LLM_AS_A_JUDGE 评估器使用的模型ID。
     */
    private String llmApiId;

    /**
     * LLM_AS_A_JUDGE 评估器使用的模型名称。
     */
    private String llmApiName;

    public ExperimentStrategyEvaluation setEvaluators(List<ExperimentStrategyEvaluator> evaluators) {
        this.evaluators = evaluators;
        return this;
    }

    public List<ExperimentStrategyEvaluator> getEvaluators() {
        return this.evaluators;
    }

    public ExperimentStrategyEvaluation setLlmApiId(String llmApiId) {
        this.llmApiId = llmApiId;
        return this;
    }

    public String getLlmApiId() {
        return this.llmApiId;
    }

    public ExperimentStrategyEvaluation setLlmApiName(String llmApiName) {
        this.llmApiName = llmApiName;
        return this;
    }

    public String getLlmApiName() {
        return this.llmApiName;
    }

    @Override
    public String toString() {
        return "ExperimentStrategyEvaluation{" + "evaluators=" + evaluators + "\n" + "llmApiId=" + llmApiId + "\n" + "llmApiName=" + llmApiName + "\n" + "}";
    }

}