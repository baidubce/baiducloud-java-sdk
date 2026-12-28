package com.baidubce.apm.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DescribeEvaluationResultRequest extends BaseBceRequest {

    /**
    * 评估结果 ID。
    */
    private String id;

    public String getId() {
        return id;
    }

    public DescribeEvaluationResultRequest setId(String id) {
        this.id = id;
        return this;
    }

}
