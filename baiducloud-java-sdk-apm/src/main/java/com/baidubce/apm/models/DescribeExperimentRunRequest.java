package com.baidubce.apm.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DescribeExperimentRunRequest extends BaseBceRequest {

    /**
    * 实验记录 ID。
    */
    private String id;

    public String getId() {
        return id;
    }

    public DescribeExperimentRunRequest setId(String id) {
        this.id = id;
        return this;
    }

}
