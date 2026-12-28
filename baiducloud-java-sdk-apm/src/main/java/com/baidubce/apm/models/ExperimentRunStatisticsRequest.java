package com.baidubce.apm.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ExperimentRunStatisticsRequest {
    /**
     * 成功结果数，必填。
     */
    private Long successResultCount;

    /**
     * 失败结果数，必填。
     */
    private Long failedResultCount;

    /**
     * 输入token数，必填。
     */
    private Long inputTokenCount;

    /**
     * 输出token数，必填。
     */
    private Long outputTokenCount;

    public ExperimentRunStatisticsRequest setSuccessResultCount(Long successResultCount) {
        this.successResultCount = successResultCount;
        return this;
    }

    public Long getSuccessResultCount() {
        return this.successResultCount;
    }

    public ExperimentRunStatisticsRequest setFailedResultCount(Long failedResultCount) {
        this.failedResultCount = failedResultCount;
        return this;
    }

    public Long getFailedResultCount() {
        return this.failedResultCount;
    }

    public ExperimentRunStatisticsRequest setInputTokenCount(Long inputTokenCount) {
        this.inputTokenCount = inputTokenCount;
        return this;
    }

    public Long getInputTokenCount() {
        return this.inputTokenCount;
    }

    public ExperimentRunStatisticsRequest setOutputTokenCount(Long outputTokenCount) {
        this.outputTokenCount = outputTokenCount;
        return this;
    }

    public Long getOutputTokenCount() {
        return this.outputTokenCount;
    }

    @Override
    public String toString() {
        return "ExperimentRunStatisticsRequest{" + "successResultCount=" + successResultCount + "\n" + "failedResultCount=" + failedResultCount + "\n" + "inputTokenCount="
                + inputTokenCount + "\n" + "outputTokenCount=" + outputTokenCount + "\n" + "}";
    }

}