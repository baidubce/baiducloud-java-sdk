package com.baidubce.cfc.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class GetExecutionHistoryRequest extends BaseBceRequest {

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

    /**
    * limit
    */
    @JsonIgnore
    private Integer limit;

    public String getFlowName() {
        return flowName;
    }

    public GetExecutionHistoryRequest setFlowName(String flowName) {
        this.flowName = flowName;
        return this;
    }

    public String getExecutionName() {
        return executionName;
    }

    public GetExecutionHistoryRequest setExecutionName(String executionName) {
        this.executionName = executionName;
        return this;
    }

    public Integer getLimit() {
        return limit;
    }

    public GetExecutionHistoryRequest setLimit(Integer limit) {
        this.limit = limit;
        return this;
    }

}
