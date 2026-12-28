package com.baidubce.apm.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ExperimentRunLLMTarget {
    /**
     * 目标模型服务 ID。
     */
    private String id;

    /**
     * 目标模型服务名称。
     */
    private String name;

    /**
     * modelParameters
     */
    private ExperimentModelParameters modelParameters;

    /**
     * 实验运行时的提示词模板。仅在实验目标为大模型且已配置模板时返回，消息顺序与运行时一致。
     */
    private List<PromptMessage> promptTemplate;

    public ExperimentRunLLMTarget setId(String id) {
        this.id = id;
        return this;
    }

    public String getId() {
        return this.id;
    }

    public ExperimentRunLLMTarget setName(String name) {
        this.name = name;
        return this;
    }

    public String getName() {
        return this.name;
    }

    public ExperimentRunLLMTarget setModelParameters(ExperimentModelParameters modelParameters) {
        this.modelParameters = modelParameters;
        return this;
    }

    public ExperimentModelParameters getModelParameters() {
        return this.modelParameters;
    }

    public ExperimentRunLLMTarget setPromptTemplate(List<PromptMessage> promptTemplate) {
        this.promptTemplate = promptTemplate;
        return this;
    }

    public List<PromptMessage> getPromptTemplate() {
        return this.promptTemplate;
    }

    @Override
    public String toString() {
        return "ExperimentRunLLMTarget{" + "id=" + id + "\n" + "name=" + name + "\n" + "modelParameters=" + modelParameters + "\n" + "promptTemplate=" + promptTemplate + "\n"
                + "}";
    }

}