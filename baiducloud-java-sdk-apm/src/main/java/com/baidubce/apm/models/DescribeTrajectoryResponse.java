package com.baidubce.apm.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;
import java.util.Map;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DescribeTrajectoryResponse extends BaseBceResponse {

    /**
    * 请求是否成功。
    */
    private Boolean success;

    /**
    * 业务状态码。成功时为 OK。
    */
    private String code;

    /**
    * 错误说明，成功时可省略。
    */
    private String message;

    /**
    * 失败时返回的请求 ID。
    */
    private String requestId;

    /**
    * trace ID。
    */
    private String traceId;

    /**
    * session ID。
    */
    private String sessionId;

    /**
    * 轨迹开始时间，使用 UTC 时间，精确到毫秒。
    */
    private String startTime;

    /**
    * 结束时间，UTC时间。
    */
    private String endTime;

    /**
    * 入口应用名称。
    */
    private String entryServiceName;

    /**
    * 用户ID。
    */
    private String userId;

    /**
    * 执行耗时，单位为毫秒。
    */
    private Long duration;

    /**
    * 总步骤数。
    */
    private Long stepCount;

    /**
    * 输入token数。
    */
    private Long inputTokens;

    /**
    * 输出token数。
    */
    private Long outputTokens;

    /**
    * 总token数。
    */
    private Long totalTokens;

    /**
    * 错误span个数。
    */
    private Long errorCount;

    /**
    * span 个数。
    */
    private Long spanCount;

    /**
    * 大模型调用个数。
    */
    private Long llmCallCount;

    /**
    * 包含的service列表。
    */
    private List<String> serviceNames;

    /**
    * 访问的模型列表。
    */
    private List<String> models;

    /**
    * 使用的工具列表。
    */
    private List<String> tools;

    /**
    * 工具调用次数。
    */
    private Long toolCallCount;

    /**
    * 输入。
    */
    private String input;

    /**
    * 输出。
    */
    private String output;

    /**
    * ATIF 格式的轨迹内容，包括 Agent 信息、步骤和汇总指标。
    */
    private Map<String, Object> trajectory;

    public Boolean getSuccess() {
        return success;
    }

    public DescribeTrajectoryResponse setSuccess(Boolean success) {
        this.success = success;
        return this;
    }

    public String getCode() {
        return code;
    }

    public DescribeTrajectoryResponse setCode(String code) {
        this.code = code;
        return this;
    }

    public String getMessage() {
        return message;
    }

    public DescribeTrajectoryResponse setMessage(String message) {
        this.message = message;
        return this;
    }

    public String getRequestId() {
        return requestId;
    }

    public DescribeTrajectoryResponse setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }

    public String getTraceId() {
        return traceId;
    }

    public DescribeTrajectoryResponse setTraceId(String traceId) {
        this.traceId = traceId;
        return this;
    }

    public String getSessionId() {
        return sessionId;
    }

    public DescribeTrajectoryResponse setSessionId(String sessionId) {
        this.sessionId = sessionId;
        return this;
    }

    public String getStartTime() {
        return startTime;
    }

    public DescribeTrajectoryResponse setStartTime(String startTime) {
        this.startTime = startTime;
        return this;
    }

    public String getEndTime() {
        return endTime;
    }

    public DescribeTrajectoryResponse setEndTime(String endTime) {
        this.endTime = endTime;
        return this;
    }

    public String getEntryServiceName() {
        return entryServiceName;
    }

    public DescribeTrajectoryResponse setEntryServiceName(String entryServiceName) {
        this.entryServiceName = entryServiceName;
        return this;
    }

    public String getUserId() {
        return userId;
    }

    public DescribeTrajectoryResponse setUserId(String userId) {
        this.userId = userId;
        return this;
    }

    public Long getDuration() {
        return duration;
    }

    public DescribeTrajectoryResponse setDuration(Long duration) {
        this.duration = duration;
        return this;
    }

    public Long getStepCount() {
        return stepCount;
    }

    public DescribeTrajectoryResponse setStepCount(Long stepCount) {
        this.stepCount = stepCount;
        return this;
    }

    public Long getInputTokens() {
        return inputTokens;
    }

    public DescribeTrajectoryResponse setInputTokens(Long inputTokens) {
        this.inputTokens = inputTokens;
        return this;
    }

    public Long getOutputTokens() {
        return outputTokens;
    }

    public DescribeTrajectoryResponse setOutputTokens(Long outputTokens) {
        this.outputTokens = outputTokens;
        return this;
    }

    public Long getTotalTokens() {
        return totalTokens;
    }

    public DescribeTrajectoryResponse setTotalTokens(Long totalTokens) {
        this.totalTokens = totalTokens;
        return this;
    }

    public Long getErrorCount() {
        return errorCount;
    }

    public DescribeTrajectoryResponse setErrorCount(Long errorCount) {
        this.errorCount = errorCount;
        return this;
    }

    public Long getSpanCount() {
        return spanCount;
    }

    public DescribeTrajectoryResponse setSpanCount(Long spanCount) {
        this.spanCount = spanCount;
        return this;
    }

    public Long getLlmCallCount() {
        return llmCallCount;
    }

    public DescribeTrajectoryResponse setLlmCallCount(Long llmCallCount) {
        this.llmCallCount = llmCallCount;
        return this;
    }

    public List<String> getServiceNames() {
        return serviceNames;
    }

    public DescribeTrajectoryResponse setServiceNames(List<String> serviceNames) {
        this.serviceNames = serviceNames;
        return this;
    }

    public List<String> getModels() {
        return models;
    }

    public DescribeTrajectoryResponse setModels(List<String> models) {
        this.models = models;
        return this;
    }

    public List<String> getTools() {
        return tools;
    }

    public DescribeTrajectoryResponse setTools(List<String> tools) {
        this.tools = tools;
        return this;
    }

    public Long getToolCallCount() {
        return toolCallCount;
    }

    public DescribeTrajectoryResponse setToolCallCount(Long toolCallCount) {
        this.toolCallCount = toolCallCount;
        return this;
    }

    public String getInput() {
        return input;
    }

    public DescribeTrajectoryResponse setInput(String input) {
        this.input = input;
        return this;
    }

    public String getOutput() {
        return output;
    }

    public DescribeTrajectoryResponse setOutput(String output) {
        this.output = output;
        return this;
    }

    public Map<String, Object> getTrajectory() {
        return trajectory;
    }

    public DescribeTrajectoryResponse setTrajectory(Map<String, Object> trajectory) {
        this.trajectory = trajectory;
        return this;
    }

    @Override
    public String toString() {
        return "DescribeTrajectoryResponse{" + "success=" + success + "\n" + "code=" + code + "\n" + "message=" + message + "\n" + "requestId=" + requestId + "\n" + "traceId="
                + traceId + "\n" + "sessionId=" + sessionId + "\n" + "startTime=" + startTime + "\n" + "endTime=" + endTime + "\n" + "entryServiceName=" + entryServiceName + "\n"
                + "userId=" + userId + "\n" + "duration=" + duration + "\n" + "stepCount=" + stepCount + "\n" + "inputTokens=" + inputTokens + "\n" + "outputTokens="
                + outputTokens + "\n" + "totalTokens=" + totalTokens + "\n" + "errorCount=" + errorCount + "\n" + "spanCount=" + spanCount + "\n" + "llmCallCount=" + llmCallCount
                + "\n" + "serviceNames=" + serviceNames + "\n" + "models=" + models + "\n" + "tools=" + tools + "\n" + "toolCallCount=" + toolCallCount + "\n" + "input=" + input
                + "\n" + "output=" + output + "\n" + "trajectory=" + trajectory + "\n" + "}";
    }

}
