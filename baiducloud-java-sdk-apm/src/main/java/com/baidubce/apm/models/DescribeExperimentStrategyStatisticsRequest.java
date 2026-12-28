package com.baidubce.apm.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DescribeExperimentStrategyStatisticsRequest extends BaseBceRequest {

    /**
    * 实验策略 ID。
    */
    private String id;

    /**
    * 筛选开始时间，UTC时间。
    */
    private String beginTimestamp;

    /**
    * 筛选结束时间，UTC时间。
    */
    private String endTimestamp;

    public String getId() {
        return id;
    }

    public DescribeExperimentStrategyStatisticsRequest setId(String id) {
        this.id = id;
        return this;
    }

    public String getBeginTimestamp() {
        return beginTimestamp;
    }

    public DescribeExperimentStrategyStatisticsRequest setBeginTimestamp(String beginTimestamp) {
        this.beginTimestamp = beginTimestamp;
        return this;
    }

    public String getEndTimestamp() {
        return endTimestamp;
    }

    public DescribeExperimentStrategyStatisticsRequest setEndTimestamp(String endTimestamp) {
        this.endTimestamp = endTimestamp;
        return this;
    }

}
