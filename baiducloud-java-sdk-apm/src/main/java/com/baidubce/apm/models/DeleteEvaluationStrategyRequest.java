package com.baidubce.apm.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DeleteEvaluationStrategyRequest extends BaseBceRequest {

    /**
    * 评估策略 ID。
    */
    private String id;

    public String getId() {
        return id;
    }

    public DeleteEvaluationStrategyRequest setId(String id) {
        this.id = id;
        return this;
    }

}
