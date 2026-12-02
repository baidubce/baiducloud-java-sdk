package com.baidubce.bls.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DescribePipelineTaskRequest extends BaseBceRequest {

    /**
    * pipelineId
    */
    @JsonIgnore
    private String pipelineId;

    public String getPipelineId() {
        return pipelineId;
    }

    public DescribePipelineTaskRequest setPipelineId(String pipelineId) {
        this.pipelineId = pipelineId;
        return this;
    }

}
