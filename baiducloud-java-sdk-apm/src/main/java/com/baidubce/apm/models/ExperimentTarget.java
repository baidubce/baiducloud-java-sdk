package com.baidubce.apm.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ExperimentTarget {
    /**
     * agent
     */
    private ExperimentAgent agent;

    /**
     * llm
     */
    private ExperimentLLM llm;

    public ExperimentTarget setAgent(ExperimentAgent agent) {
        this.agent = agent;
        return this;
    }

    public ExperimentAgent getAgent() {
        return this.agent;
    }

    public ExperimentTarget setLlm(ExperimentLLM llm) {
        this.llm = llm;
        return this;
    }

    public ExperimentLLM getLlm() {
        return this.llm;
    }

    @Override
    public String toString() {
        return "ExperimentTarget{" + "agent=" + agent + "\n" + "llm=" + llm + "\n" + "}";
    }

}