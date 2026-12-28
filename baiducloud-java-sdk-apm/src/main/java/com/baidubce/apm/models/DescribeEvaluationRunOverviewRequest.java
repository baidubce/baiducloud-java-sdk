package com.baidubce.apm.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DescribeEvaluationRunOverviewRequest extends BaseBceRequest {

    /**
    * 评估任务ID。
    */
    private String evaluationRunId;

    /**
    * 开始时间，Unix 毫秒时间戳。
    */
    private Long beginTimestamp;

    /**
    * 结束时间，Unix 毫秒时间戳。
    */
    private Long endTimestamp;

    public String getEvaluationRunId() {
        return evaluationRunId;
    }

    public DescribeEvaluationRunOverviewRequest setEvaluationRunId(String evaluationRunId) {
        this.evaluationRunId = evaluationRunId;
        return this;
    }

    public Long getBeginTimestamp() {
        return beginTimestamp;
    }

    public DescribeEvaluationRunOverviewRequest setBeginTimestamp(Long beginTimestamp) {
        this.beginTimestamp = beginTimestamp;
        return this;
    }

    public Long getEndTimestamp() {
        return endTimestamp;
    }

    public DescribeEvaluationRunOverviewRequest setEndTimestamp(Long endTimestamp) {
        this.endTimestamp = endTimestamp;
        return this;
    }

}
