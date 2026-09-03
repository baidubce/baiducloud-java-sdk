package com.baidubce.cfc.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DescribeExecutionRequest extends BaseBceRequest {

    /**
    * flowName
    */
    @JsonIgnore
    private String flowName;

    /**
    * executionName
    */
    @JsonIgnore
    private String executionName;

    public String getFlowName() {
        return flowName;
    }

    public DescribeExecutionRequest setFlowName(String flowName) {
        this.flowName = flowName;
        return this;
    }

    public String getExecutionName() {
        return executionName;
    }

    public DescribeExecutionRequest setExecutionName(String executionName) {
        this.executionName = executionName;
        return this;
    }

}
