package com.baidubce.apm.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class UpdateEvaluationRunStatusRequest extends BaseBceRequest {

    /**
    * 评估任务 ID。
    */
    private String id;

    /**
    * 目标状态，可选项为 TERMINATED - 终止。
    */
    private String state;

    public String getId() {
        return id;
    }

    public UpdateEvaluationRunStatusRequest setId(String id) {
        this.id = id;
        return this;
    }

    public String getState() {
        return state;
    }

    public UpdateEvaluationRunStatusRequest setState(String state) {
        this.state = state;
        return this;
    }

}
