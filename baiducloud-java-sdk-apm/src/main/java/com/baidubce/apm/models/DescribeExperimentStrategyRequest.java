package com.baidubce.apm.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DescribeExperimentStrategyRequest extends BaseBceRequest {

    /**
    * 实验策略 ID。
    */
    private String id;

    public String getId() {
        return id;
    }

    public DescribeExperimentStrategyRequest setId(String id) {
        this.id = id;
        return this;
    }

}
