package com.baidubce.apm.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ExperimentRunEvaluation {
    /**
     * 评估器列表。
     */
    private List<ExperimentRunEvaluatorRef> evaluators;

    /**
     * LLM_AS_A_JUDGE 评估器使用的模型ID。
     */
    private String llmApiId;

    /**
     * LLM_AS_A_JUDGE 评估器使用的模型名称。
     */
    private String llmApiName;

    public ExperimentRunEvaluation setEvaluators(List<ExperimentRunEvaluatorRef> evaluators) {
        this.evaluators = evaluators;
        return this;
    }

    public List<ExperimentRunEvaluatorRef> getEvaluators() {
        return this.evaluators;
    }

    public ExperimentRunEvaluation setLlmApiId(String llmApiId) {
        this.llmApiId = llmApiId;
        return this;
    }

    public String getLlmApiId() {
        return this.llmApiId;
    }

    public ExperimentRunEvaluation setLlmApiName(String llmApiName) {
        this.llmApiName = llmApiName;
        return this;
    }

    public String getLlmApiName() {
        return this.llmApiName;
    }

    @Override
    public String toString() {
        return "ExperimentRunEvaluation{" + "evaluators=" + evaluators + "\n" + "llmApiId=" + llmApiId + "\n" + "llmApiName=" + llmApiName + "\n" + "}";
    }

}