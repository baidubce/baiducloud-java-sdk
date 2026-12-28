package com.baidubce.apm.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class UpdateExperimentRunStatisticsDeltaRequest extends BaseBceRequest {

    /**
    * 实验记录 ID。
    */
    private String id;

    /**
    * 以下统计值为*增量*更新，统计结果将累加到总量之中 成功结果数。
    */
    private Long successResultCount;

    /**
    * 失败结果数。
    */
    private Long failedResultCount;

    /**
    * 输入token数。
    */
    private Long inputTokenCount;

    /**
    * 输出token数。
    */
    private Long outputTokenCount;

    public String getId() {
        return id;
    }

    public UpdateExperimentRunStatisticsDeltaRequest setId(String id) {
        this.id = id;
        return this;
    }

    public Long getSuccessResultCount() {
        return successResultCount;
    }

    public UpdateExperimentRunStatisticsDeltaRequest setSuccessResultCount(Long successResultCount) {
        this.successResultCount = successResultCount;
        return this;
    }

    public Long getFailedResultCount() {
        return failedResultCount;
    }

    public UpdateExperimentRunStatisticsDeltaRequest setFailedResultCount(Long failedResultCount) {
        this.failedResultCount = failedResultCount;
        return this;
    }

    public Long getInputTokenCount() {
        return inputTokenCount;
    }

    public UpdateExperimentRunStatisticsDeltaRequest setInputTokenCount(Long inputTokenCount) {
        this.inputTokenCount = inputTokenCount;
        return this;
    }

    public Long getOutputTokenCount() {
        return outputTokenCount;
    }

    public UpdateExperimentRunStatisticsDeltaRequest setOutputTokenCount(Long outputTokenCount) {
        this.outputTokenCount = outputTokenCount;
        return this;
    }

}
