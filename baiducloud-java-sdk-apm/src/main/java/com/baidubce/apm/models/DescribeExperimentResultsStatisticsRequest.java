package com.baidubce.apm.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DescribeExperimentResultsStatisticsRequest extends BaseBceRequest {

    /**
    * 实验记录ID。
    */
    private String experimentRunId;

    /**
    * 评估器ID，若未设置，表示归一化分数。
    */
    private String evaluatorId;

    public String getExperimentRunId() {
        return experimentRunId;
    }

    public DescribeExperimentResultsStatisticsRequest setExperimentRunId(String experimentRunId) {
        this.experimentRunId = experimentRunId;
        return this;
    }

    public String getEvaluatorId() {
        return evaluatorId;
    }

    public DescribeExperimentResultsStatisticsRequest setEvaluatorId(String evaluatorId) {
        this.evaluatorId = evaluatorId;
        return this;
    }

}
