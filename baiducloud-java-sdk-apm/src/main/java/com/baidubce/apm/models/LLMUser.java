package com.baidubce.apm.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class LLMUser {
    /**
     * 业务系统上报的用户 ID。
     */
    private String userId;

    /**
     * 去重后的会话数。
     */
    private Integer sessionCount;

    /**
     * Trace 数量。
     */
    private Integer traceCount;

    /**
     * Span 数量。
     */
    private Integer spanCount;

    /**
     * 大模型调用次数。
     */
    private Integer llmCallCount;

    /**
     * 输入 Token 数。
     */
    private Integer inputTokens;

    /**
     * 输出 Token 数。
     */
    private Integer outputTokens;

    /**
     * Token 总数。
     */
    private Integer totalTokens;

    /**
     * 该用户的 Trace 累计耗时，单位为秒。
     */
    private Double durationSeconds;

    /**
     * 最近一次活动的 UTC 时间，无活动记录时为空字符串。
     */
    private String lastActiveTime;

    public LLMUser setUserId(String userId) {
        this.userId = userId;
        return this;
    }

    public String getUserId() {
        return this.userId;
    }

    public LLMUser setSessionCount(Integer sessionCount) {
        this.sessionCount = sessionCount;
        return this;
    }

    public Integer getSessionCount() {
        return this.sessionCount;
    }

    public LLMUser setTraceCount(Integer traceCount) {
        this.traceCount = traceCount;
        return this;
    }

    public Integer getTraceCount() {
        return this.traceCount;
    }

    public LLMUser setSpanCount(Integer spanCount) {
        this.spanCount = spanCount;
        return this;
    }

    public Integer getSpanCount() {
        return this.spanCount;
    }

    public LLMUser setLlmCallCount(Integer llmCallCount) {
        this.llmCallCount = llmCallCount;
        return this;
    }

    public Integer getLlmCallCount() {
        return this.llmCallCount;
    }

    public LLMUser setInputTokens(Integer inputTokens) {
        this.inputTokens = inputTokens;
        return this;
    }

    public Integer getInputTokens() {
        return this.inputTokens;
    }

    public LLMUser setOutputTokens(Integer outputTokens) {
        this.outputTokens = outputTokens;
        return this;
    }

    public Integer getOutputTokens() {
        return this.outputTokens;
    }

    public LLMUser setTotalTokens(Integer totalTokens) {
        this.totalTokens = totalTokens;
        return this;
    }

    public Integer getTotalTokens() {
        return this.totalTokens;
    }

    public LLMUser setDurationSeconds(Double durationSeconds) {
        this.durationSeconds = durationSeconds;
        return this;
    }

    public Double getDurationSeconds() {
        return this.durationSeconds;
    }

    public LLMUser setLastActiveTime(String lastActiveTime) {
        this.lastActiveTime = lastActiveTime;
        return this;
    }

    public String getLastActiveTime() {
        return this.lastActiveTime;
    }

    @Override
    public String toString() {
        return "LLMUser{" + "userId=" + userId + "\n" + "sessionCount=" + sessionCount + "\n" + "traceCount=" + traceCount + "\n" + "spanCount=" + spanCount + "\n"
                + "llmCallCount=" + llmCallCount + "\n" + "inputTokens=" + inputTokens + "\n" + "outputTokens=" + outputTokens + "\n" + "totalTokens=" + totalTokens + "\n"
                + "durationSeconds=" + durationSeconds + "\n" + "lastActiveTime=" + lastActiveTime + "\n" + "}";
    }

}