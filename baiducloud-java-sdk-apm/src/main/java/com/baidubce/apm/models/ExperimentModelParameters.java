package com.baidubce.apm.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ExperimentModelParameters {
    /**
     * 采样温度。
     */
    private Double temperature;

    /**
     * 核采样的累积概率阈值。
     */
    private Double topP;

    /**
     * 新增主题的惩罚系数。
     */
    private Double presencePenalty;

    /**
     * 重复内容的频率惩罚系数。
     */
    private Double frequencyPenalty;

    /**
     * 单次生成的最大 Token 数。
     */
    private Integer maxTokens;

    /**
     * 每步采样保留的候选数量。
     */
    private Integer topK;

    /**
     * 触发停止生成的字符串列表。
     */
    private List<String> stopSequences;

    public ExperimentModelParameters setTemperature(Double temperature) {
        this.temperature = temperature;
        return this;
    }

    public Double getTemperature() {
        return this.temperature;
    }

    public ExperimentModelParameters setTopP(Double topP) {
        this.topP = topP;
        return this;
    }

    public Double getTopP() {
        return this.topP;
    }

    public ExperimentModelParameters setPresencePenalty(Double presencePenalty) {
        this.presencePenalty = presencePenalty;
        return this;
    }

    public Double getPresencePenalty() {
        return this.presencePenalty;
    }

    public ExperimentModelParameters setFrequencyPenalty(Double frequencyPenalty) {
        this.frequencyPenalty = frequencyPenalty;
        return this;
    }

    public Double getFrequencyPenalty() {
        return this.frequencyPenalty;
    }

    public ExperimentModelParameters setMaxTokens(Integer maxTokens) {
        this.maxTokens = maxTokens;
        return this;
    }

    public Integer getMaxTokens() {
        return this.maxTokens;
    }

    public ExperimentModelParameters setTopK(Integer topK) {
        this.topK = topK;
        return this;
    }

    public Integer getTopK() {
        return this.topK;
    }

    public ExperimentModelParameters setStopSequences(List<String> stopSequences) {
        this.stopSequences = stopSequences;
        return this;
    }

    public List<String> getStopSequences() {
        return this.stopSequences;
    }

    @Override
    public String toString() {
        return "ExperimentModelParameters{" + "temperature=" + temperature + "\n" + "topP=" + topP + "\n" + "presencePenalty=" + presencePenalty + "\n" + "frequencyPenalty="
                + frequencyPenalty + "\n" + "maxTokens=" + maxTokens + "\n" + "topK=" + topK + "\n" + "stopSequences=" + stopSequences + "\n" + "}";
    }

}