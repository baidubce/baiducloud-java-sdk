package com.baidubce.apm.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ExperimentStrategyEvaluationRequest {
    /**
     * 绑定评估器，选填。
     */
    private List<EvaluatorReference> evaluators;

    /**
     * 判定模型ID，绑定的评估器中存在 method=LLM_AS_A_JUDGE 时必填。
     */
    private String llmApiId;

    public ExperimentStrategyEvaluationRequest setEvaluators(List<EvaluatorReference> evaluators) {
        this.evaluators = evaluators;
        return this;
    }

    public List<EvaluatorReference> getEvaluators() {
        return this.evaluators;
    }

    public ExperimentStrategyEvaluationRequest setLlmApiId(String llmApiId) {
        this.llmApiId = llmApiId;
        return this;
    }

    public String getLlmApiId() {
        return this.llmApiId;
    }

    @Override
    public String toString() {
        return "ExperimentStrategyEvaluationRequest{" + "evaluators=" + evaluators + "\n" + "llmApiId=" + llmApiId + "\n" + "}";
    }

}