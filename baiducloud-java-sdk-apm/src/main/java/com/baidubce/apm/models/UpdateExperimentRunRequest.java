package com.baidubce.apm.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class UpdateExperimentRunRequest extends BaseBceRequest {

    /**
    * 实验记录 ID。
    */
    private String id;

    /**
    * 实验状态。支持 RUNNING、CANCELED、EVALUATING、COMPLETED、FAILED。仅更新统计时可省略。
    */
    private String state;

    /**
    * 处于该状态的原因。
    */
    private String reason;

    /**
    * statistics
    */
    private ExperimentRunStatisticsRequest statistics;

    public String getId() {
        return id;
    }

    public UpdateExperimentRunRequest setId(String id) {
        this.id = id;
        return this;
    }

    public String getState() {
        return state;
    }

    public UpdateExperimentRunRequest setState(String state) {
        this.state = state;
        return this;
    }

    public String getReason() {
        return reason;
    }

    public UpdateExperimentRunRequest setReason(String reason) {
        this.reason = reason;
        return this;
    }

    public ExperimentRunStatisticsRequest getStatistics() {
        return statistics;
    }

    public UpdateExperimentRunRequest setStatistics(ExperimentRunStatisticsRequest statistics) {
        this.statistics = statistics;
        return this;
    }

}
