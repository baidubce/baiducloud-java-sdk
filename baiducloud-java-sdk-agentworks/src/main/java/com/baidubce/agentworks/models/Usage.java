package com.baidubce.agentworks.models;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class Usage {
    /**
     * 输入 token 数。
     */
    @JsonProperty("prompt_tokens")
    private Long promptTokens;

    /**
     * 输出 token 数。
     */
    @JsonProperty("completion_tokens")
    private Long completionTokens;

    /**
     * 合计 token 数。
     */
    @JsonProperty("total_tokens")
    private Long totalTokens;

    /**
     * 思考 token 明细，已计入 completion_tokens，不额外计费。
     */
    @JsonProperty("completion_tokens_details")
    private Object completionTokensDetails;

    /**
     * 思考 token 数，当前通常为 0，不代表没有思考。
     */
    @JsonProperty("completion_tokens_details.reasoning_tokens")
    private Long completionTokensDetailsReasoningTokens;

    /**
     * 本轮费用（美元），拿不到时为 0 或省略。
     */
    @JsonProperty("cost_usd")
    private Double costUsd;

    /**
     * 本轮耗时（毫秒）。
     */
    @JsonProperty("duration_ms")
    private Long durationMs;

    public Usage setPromptTokens(Long promptTokens) {
        this.promptTokens = promptTokens;
        return this;
    }

    public Long getPromptTokens() {
        return this.promptTokens;
    }

    public Usage setCompletionTokens(Long completionTokens) {
        this.completionTokens = completionTokens;
        return this;
    }

    public Long getCompletionTokens() {
        return this.completionTokens;
    }

    public Usage setTotalTokens(Long totalTokens) {
        this.totalTokens = totalTokens;
        return this;
    }

    public Long getTotalTokens() {
        return this.totalTokens;
    }

    public Usage setCompletionTokensDetails(Object completionTokensDetails) {
        this.completionTokensDetails = completionTokensDetails;
        return this;
    }

    public Object getCompletionTokensDetails() {
        return this.completionTokensDetails;
    }

    public Usage setCompletionTokensDetailsReasoningTokens(Long completionTokensDetailsReasoningTokens) {
        this.completionTokensDetailsReasoningTokens = completionTokensDetailsReasoningTokens;
        return this;
    }

    public Long getCompletionTokensDetailsReasoningTokens() {
        return this.completionTokensDetailsReasoningTokens;
    }

    public Usage setCostUsd(Double costUsd) {
        this.costUsd = costUsd;
        return this;
    }

    public Double getCostUsd() {
        return this.costUsd;
    }

    public Usage setDurationMs(Long durationMs) {
        this.durationMs = durationMs;
        return this;
    }

    public Long getDurationMs() {
        return this.durationMs;
    }

    @Override
    public String toString() {
        return "Usage{" + "promptTokens=" + promptTokens + "\n" + "completionTokens=" + completionTokens + "\n" + "totalTokens=" + totalTokens + "\n" + "completionTokensDetails="
                + completionTokensDetails + "\n" + "completionTokensDetailsReasoningTokens=" + completionTokensDetailsReasoningTokens + "\n" + "costUsd=" + costUsd + "\n"
                + "durationMs=" + durationMs + "\n" + "}";
    }

}