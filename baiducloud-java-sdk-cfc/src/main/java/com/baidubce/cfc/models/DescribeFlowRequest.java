package com.baidubce.cfc.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DescribeFlowRequest extends BaseBceRequest {

    /**
    * flowName
    */
    @JsonIgnore
    private String flowName;

    public String getFlowName() {
        return flowName;
    }

    public DescribeFlowRequest setFlowName(String flowName) {
        this.flowName = flowName;
        return this;
    }

}
