package com.baidubce.cfc.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class RetrieveExecutionHistoryRequest extends BaseBceRequest {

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

    public RetrieveExecutionHistoryRequest setFlowName(String flowName) {
        this.flowName = flowName;
        return this;
    }

    public String getExecutionName() {
        return executionName;
    }

    public RetrieveExecutionHistoryRequest setExecutionName(String executionName) {
        this.executionName = executionName;
        return this;
    }

    public Integer getLimit() {
        return limit;
    }

    public RetrieveExecutionHistoryRequest setLimit(Integer limit) {
        this.limit = limit;
        return this;
    }

}
