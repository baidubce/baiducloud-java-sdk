package com.baidubce.apm.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class TrajectoryView {
    /**
     * 链路 ID。
     */
    private String traceId;

    /**
     * 会话 ID。
     */
    private String sessionId;

    /**
     * 轨迹开始时间，使用 UTC 时间，精确到毫秒。
     */
    private String startTime;

    /**
     * 结束时间，使用 UTC 时间。
     */
    private String endTime;

    /**
     * 入口应用名称。
     */
    private String entryServiceName;

    /**
     * 业务用户标识。
     */
    private String userId;

    /**
     * 执行耗时，单位为毫秒。
     */
    private Long duration;

    /**
     * 执行步骤数。
     */
    private Long stepCount;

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
     * 错误次数。
     */
    private Long errorCount;

    /**
     * Span 总数。
     */
    private Long spanCount;

    /**
     * 模型调用次数。
     */
    private Long llmCallCount;

    /**
     * 应用名称列表。
     */
    private List<String> serviceNames;

    /**
     * 轨迹涉及的大模型名称列表。
     */
    private List<String> models;

    /**
     * 轨迹调用的工具名称列表。
     */
    private List<String> tools;

    /**
     * 工具调用次数。
     */
    private Long toolCallCount;

    /**
     * 输入内容。
     */
    private String input;

    /**
     * 输出内容。
     */
    private String output;

    /**
     * 
     */
    private Object trajectory;

    public TrajectoryView setTraceId(String traceId) {
        this.traceId = traceId;
        return this;
    }

    public String getTraceId() {
        return this.traceId;
    }

    public TrajectoryView setSessionId(String sessionId) {
        this.sessionId = sessionId;
        return this;
    }

    public String getSessionId() {
        return this.sessionId;
    }

    public TrajectoryView setStartTime(String startTime) {
        this.startTime = startTime;
        return this;
    }

    public String getStartTime() {
        return this.startTime;
    }

    public TrajectoryView setEndTime(String endTime) {
        this.endTime = endTime;
        return this;
    }

    public String getEndTime() {
        return this.endTime;
    }

    public TrajectoryView setEntryServiceName(String entryServiceName) {
        this.entryServiceName = entryServiceName;
        return this;
    }

    public String getEntryServiceName() {
        return this.entryServiceName;
    }

    public TrajectoryView setUserId(String userId) {
        this.userId = userId;
        return this;
    }

    public String getUserId() {
        return this.userId;
    }

    public TrajectoryView setDuration(Long duration) {
        this.duration = duration;
        return this;
    }

    public Long getDuration() {
        return this.duration;
    }

    public TrajectoryView setStepCount(Long stepCount) {
        this.stepCount = stepCount;
        return this;
    }

    public Long getStepCount() {
        return this.stepCount;
    }

    public TrajectoryView setInputTokens(Long inputTokens) {
        this.inputTokens = inputTokens;
        return this;
    }

    public Long getInputTokens() {
        return this.inputTokens;
    }

    public TrajectoryView setOutputTokens(Long outputTokens) {
        this.outputTokens = outputTokens;
        return this;
    }

    public Long getOutputTokens() {
        return this.outputTokens;
    }

    public TrajectoryView setTotalTokens(Long totalTokens) {
        this.totalTokens = totalTokens;
        return this;
    }

    public Long getTotalTokens() {
        return this.totalTokens;
    }

    public TrajectoryView setErrorCount(Long errorCount) {
        this.errorCount = errorCount;
        return this;
    }

    public Long getErrorCount() {
        return this.errorCount;
    }

    public TrajectoryView setSpanCount(Long spanCount) {
        this.spanCount = spanCount;
        return this;
    }

    public Long getSpanCount() {
        return this.spanCount;
    }

    public TrajectoryView setLlmCallCount(Long llmCallCount) {
        this.llmCallCount = llmCallCount;
        return this;
    }

    public Long getLlmCallCount() {
        return this.llmCallCount;
    }

    public TrajectoryView setServiceNames(List<String> serviceNames) {
        this.serviceNames = serviceNames;
        return this;
    }

    public List<String> getServiceNames() {
        return this.serviceNames;
    }

    public TrajectoryView setModels(List<String> models) {
        this.models = models;
        return this;
    }

    public List<String> getModels() {
        return this.models;
    }

    public TrajectoryView setTools(List<String> tools) {
        this.tools = tools;
        return this;
    }

    public List<String> getTools() {
        return this.tools;
    }

    public TrajectoryView setToolCallCount(Long toolCallCount) {
        this.toolCallCount = toolCallCount;
        return this;
    }

    public Long getToolCallCount() {
        return this.toolCallCount;
    }

    public TrajectoryView setInput(String input) {
        this.input = input;
        return this;
    }

    public String getInput() {
        return this.input;
    }

    public TrajectoryView setOutput(String output) {
        this.output = output;
        return this;
    }

    public String getOutput() {
        return this.output;
    }

    public TrajectoryView setTrajectory(Object trajectory) {
        this.trajectory = trajectory;
        return this;
    }

    public Object getTrajectory() {
        return this.trajectory;
    }

    @Override
    public String toString() {
        return "TrajectoryView{" + "traceId=" + traceId + "\n" + "sessionId=" + sessionId + "\n" + "startTime=" + startTime + "\n" + "endTime=" + endTime + "\n"
                + "entryServiceName=" + entryServiceName + "\n" + "userId=" + userId + "\n" + "duration=" + duration + "\n" + "stepCount=" + stepCount + "\n" + "inputTokens="
                + inputTokens + "\n" + "outputTokens=" + outputTokens + "\n" + "totalTokens=" + totalTokens + "\n" + "errorCount=" + errorCount + "\n" + "spanCount=" + spanCount
                + "\n" + "llmCallCount=" + llmCallCount + "\n" + "serviceNames=" + serviceNames + "\n" + "models=" + models + "\n" + "tools=" + tools + "\n" + "toolCallCount="
                + toolCallCount + "\n" + "input=" + input + "\n" + "output=" + output + "\n" + "trajectory=" + trajectory + "\n" + "}";
    }

}