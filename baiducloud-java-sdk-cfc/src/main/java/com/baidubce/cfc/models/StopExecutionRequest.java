package com.baidubce.cfc.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class StopExecutionRequest extends BaseBceRequest {

    /**
    * 工作流名称。
    */
    private String flowName;

    /**
    * 要停止的执行名称。
    */
    private String executionName;

    public String getFlowName() {
        return flowName;
    }

    public StopExecutionRequest setFlowName(String flowName) {
        this.flowName = flowName;
        return this;
    }

    public String getExecutionName() {
        return executionName;
    }

    public StopExecutionRequest setExecutionName(String executionName) {
        this.executionName = executionName;
        return this;
    }

}
