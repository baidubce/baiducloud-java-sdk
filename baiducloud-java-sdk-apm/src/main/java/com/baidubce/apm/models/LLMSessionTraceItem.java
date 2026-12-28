package com.baidubce.apm.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class LLMSessionTraceItem {
    /**
     * 调用链 ID。
     */
    private String traceId;

    /**
     * 开始时间，UTC。
     */
    private String startTime;

    /**
     * 结束时间，UTC。
     */
    private String endTime;

    /**
     * 持续时间，单位为毫秒。
     */
    private Long duration;

    /**
     * 业务系统上报的用户 ID。
     */
    private String userId;

    /**
     * 输入 Token 数。
     */
    private Long inputTokens;

    /**
     * 输出 Token 数。
     */
    private Long outputTokens;

    /**
     * Token 总数。
     */
    private Long totalTokens;

    /**
     * Trace 的输入内容。
     */
    private String input;

    /**
     * Trace 的输出内容。
     */
    private String output;

    /**
     * 本次调用涉及的模型。
     */
    private List<String> models;

    /**
     * 本次调用使用的工具。
     */
    private List<String> tools;

    public LLMSessionTraceItem setTraceId(String traceId) {
        this.traceId = traceId;
        return this;
    }

    public String getTraceId() {
        return this.traceId;
    }

    public LLMSessionTraceItem setStartTime(String startTime) {
        this.startTime = startTime;
        return this;
    }

    public String getStartTime() {
        return this.startTime;
    }

    public LLMSessionTraceItem setEndTime(String endTime) {
        this.endTime = endTime;
        return this;
    }

    public String getEndTime() {
        return this.endTime;
    }

    public LLMSessionTraceItem setDuration(Long duration) {
        this.duration = duration;
        return this;
    }

    public Long getDuration() {
        return this.duration;
    }

    public LLMSessionTraceItem setUserId(String userId) {
        this.userId = userId;
        return this;
    }

    public String getUserId() {
        return this.userId;
    }

    public LLMSessionTraceItem setInputTokens(Long inputTokens) {
        this.inputTokens = inputTokens;
        return this;
    }

    public Long getInputTokens() {
        return this.inputTokens;
    }

    public LLMSessionTraceItem setOutputTokens(Long outputTokens) {
        this.outputTokens = outputTokens;
        return this;
    }

    public Long getOutputTokens() {
        return this.outputTokens;
    }

    public LLMSessionTraceItem setTotalTokens(Long totalTokens) {
        this.totalTokens = totalTokens;
        return this;
    }

    public Long getTotalTokens() {
        return this.totalTokens;
    }

    public LLMSessionTraceItem setInput(String input) {
        this.input = input;
        return this;
    }

    public String getInput() {
        return this.input;
    }

    public LLMSessionTraceItem setOutput(String output) {
        this.output = output;
        return this;
    }

    public String getOutput() {
        return this.output;
    }

    public LLMSessionTraceItem setModels(List<String> models) {
        this.models = models;
        return this;
    }

    public List<String> getModels() {
        return this.models;
    }

    public LLMSessionTraceItem setTools(List<String> tools) {
        this.tools = tools;
        return this;
    }

    public List<String> getTools() {
        return this.tools;
    }

    @Override
    public String toString() {
        return "LLMSessionTraceItem{" + "traceId=" + traceId + "\n" + "startTime=" + startTime + "\n" + "endTime=" + endTime + "\n" + "duration=" + duration + "\n" + "userId="
                + userId + "\n" + "inputTokens=" + inputTokens + "\n" + "outputTokens=" + outputTokens + "\n" + "totalTokens=" + totalTokens + "\n" + "input=" + input + "\n"
                + "output=" + output + "\n" + "models=" + models + "\n" + "tools=" + tools + "\n" + "}";
    }

}