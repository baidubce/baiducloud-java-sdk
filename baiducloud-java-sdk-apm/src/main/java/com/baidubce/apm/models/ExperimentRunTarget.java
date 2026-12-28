package com.baidubce.apm.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ExperimentRunTarget {
    /**
     * agent
     */
    private ExperimentRunTargetRef agent;

    /**
     * llm
     */
    private ExperimentRunLLMTarget llm;

    public ExperimentRunTarget setAgent(ExperimentRunTargetRef agent) {
        this.agent = agent;
        return this;
    }

    public ExperimentRunTargetRef getAgent() {
        return this.agent;
    }

    public ExperimentRunTarget setLlm(ExperimentRunLLMTarget llm) {
        this.llm = llm;
        return this;
    }

    public ExperimentRunLLMTarget getLlm() {
        return this.llm;
    }

    @Override
    public String toString() {
        return "ExperimentRunTarget{" + "agent=" + agent + "\n" + "llm=" + llm + "\n" + "}";
    }

}