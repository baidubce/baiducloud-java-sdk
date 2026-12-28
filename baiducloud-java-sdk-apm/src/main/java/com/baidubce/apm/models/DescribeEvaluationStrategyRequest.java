package com.baidubce.apm.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DescribeEvaluationStrategyRequest extends BaseBceRequest {

    /**
    * 评估策略 ID。
    */
    private String id;

    public String getId() {
        return id;
    }

    public DescribeEvaluationStrategyRequest setId(String id) {
        this.id = id;
        return this;
    }

}
