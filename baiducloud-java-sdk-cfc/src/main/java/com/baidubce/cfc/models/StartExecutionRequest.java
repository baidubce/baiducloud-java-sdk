package com.baidubce.cfc.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class StartExecutionRequest extends BaseBceRequest {

    /**
    * 工作流名称
    */
    private String flowName;

    /**
    * 执行工作流的名称
    */
    private String executionName;

    /**
    * 输入数据
    */
    private String input;

    public String getFlowName() {
        return flowName;
    }

    public StartExecutionRequest setFlowName(String flowName) {
        this.flowName = flowName;
        return this;
    }

    public String getExecutionName() {
        return executionName;
    }

    public StartExecutionRequest setExecutionName(String executionName) {
        this.executionName = executionName;
        return this;
    }

    public String getInput() {
        return input;
    }

    public StartExecutionRequest setInput(String input) {
        this.input = input;
        return this;
    }

}
