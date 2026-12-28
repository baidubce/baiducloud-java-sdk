package com.baidubce.apm.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class EvalResultExecutionDetail {
    /**
     * 评估方法，LLM_AS_A_JUDGE 表示模型评估，AGENT_AS_A_JUDGE 表示智能体评估，CODE_AS_A_JUDGE 表示代码评估。
     */
    private String method;

    /**
     * 本次评估使用的LLM API ID。
     */
    private String llmApiId;

    /**
     * 模型名称，取自LLM API配置，LLM API已被删除时为空。
     */
    private String modelName;

    /**
     * 评估器当前挂载的skill列表，评估器已被删除时为空数组。
     */
    private List<EvalResultSkill> skills;

    /**
     * 评估开始/结束时间，单位为毫秒时间戳。
     */
    private Long startedTimestamp;

    /**
     * 执行结束时间。
     */
    private Long finishedTimestamp;

    /**
     * 判定用时，单位为毫秒，= finishedTimestamp - startedTimestamp。
     */
    private Long durationMs;

    /**
     * token消耗 输入token数。
     */
    private Long inputTokenCount;

    /**
     * 输出token数。
     */
    private Long outputTokenCount;

    /**
     * token总数 = 输入 + 输出。
     */
    private Long totalTokenCount;

    public EvalResultExecutionDetail setMethod(String method) {
        this.method = method;
        return this;
    }

    public String getMethod() {
        return this.method;
    }

    public EvalResultExecutionDetail setLlmApiId(String llmApiId) {
        this.llmApiId = llmApiId;
        return this;
    }

    public String getLlmApiId() {
        return this.llmApiId;
    }

    public EvalResultExecutionDetail setModelName(String modelName) {
        this.modelName = modelName;
        return this;
    }

    public String getModelName() {
        return this.modelName;
    }

    public EvalResultExecutionDetail setSkills(List<EvalResultSkill> skills) {
        this.skills = skills;
        return this;
    }

    public List<EvalResultSkill> getSkills() {
        return this.skills;
    }

    public EvalResultExecutionDetail setStartedTimestamp(Long startedTimestamp) {
        this.startedTimestamp = startedTimestamp;
        return this;
    }

    public Long getStartedTimestamp() {
        return this.startedTimestamp;
    }

    public EvalResultExecutionDetail setFinishedTimestamp(Long finishedTimestamp) {
        this.finishedTimestamp = finishedTimestamp;
        return this;
    }

    public Long getFinishedTimestamp() {
        return this.finishedTimestamp;
    }

    public EvalResultExecutionDetail setDurationMs(Long durationMs) {
        this.durationMs = durationMs;
        return this;
    }

    public Long getDurationMs() {
        return this.durationMs;
    }

    public EvalResultExecutionDetail setInputTokenCount(Long inputTokenCount) {
        this.inputTokenCount = inputTokenCount;
        return this;
    }

    public Long getInputTokenCount() {
        return this.inputTokenCount;
    }

    public EvalResultExecutionDetail setOutputTokenCount(Long outputTokenCount) {
        this.outputTokenCount = outputTokenCount;
        return this;
    }

    public Long getOutputTokenCount() {
        return this.outputTokenCount;
    }

    public EvalResultExecutionDetail setTotalTokenCount(Long totalTokenCount) {
        this.totalTokenCount = totalTokenCount;
        return this;
    }

    public Long getTotalTokenCount() {
        return this.totalTokenCount;
    }

    @Override
    public String toString() {
        return "EvalResultExecutionDetail{" + "method=" + method + "\n" + "llmApiId=" + llmApiId + "\n" + "modelName=" + modelName + "\n" + "skills=" + skills + "\n"
                + "startedTimestamp=" + startedTimestamp + "\n" + "finishedTimestamp=" + finishedTimestamp + "\n" + "durationMs=" + durationMs + "\n" + "inputTokenCount="
                + inputTokenCount + "\n" + "outputTokenCount=" + outputTokenCount + "\n" + "totalTokenCount=" + totalTokenCount + "\n" + "}";
    }

}