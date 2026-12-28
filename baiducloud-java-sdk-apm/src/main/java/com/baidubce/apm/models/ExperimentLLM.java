package com.baidubce.apm.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ExperimentLLM {
    /**
     * 目标模型服务 ID，必填。
     */
    private String id;

    /**
     * modelParameters
     */
    private ExperimentModelParameters modelParameters;

    /**
     * 模型输入，必填。
     */
    private List<PromptMessage> promptTemplate;

    public ExperimentLLM setId(String id) {
        this.id = id;
        return this;
    }

    public String getId() {
        return this.id;
    }

    public ExperimentLLM setModelParameters(ExperimentModelParameters modelParameters) {
        this.modelParameters = modelParameters;
        return this;
    }

    public ExperimentModelParameters getModelParameters() {
        return this.modelParameters;
    }

    public ExperimentLLM setPromptTemplate(List<PromptMessage> promptTemplate) {
        this.promptTemplate = promptTemplate;
        return this;
    }

    public List<PromptMessage> getPromptTemplate() {
        return this.promptTemplate;
    }

    @Override
    public String toString() {
        return "ExperimentLLM{" + "id=" + id + "\n" + "modelParameters=" + modelParameters + "\n" + "promptTemplate=" + promptTemplate + "\n" + "}";
    }

}