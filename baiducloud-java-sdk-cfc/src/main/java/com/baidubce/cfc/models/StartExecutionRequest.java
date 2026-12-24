package com.baidubce.cfc.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class StartExecutionRequest extends BaseBceRequest {

    /**
    * 工作流名称。
    */
    private String flowName;

    /**
    * 本次执行的名称。
    */
    private String executionName;

    /**
    * 执行输入。传递 JSON 时，先将内容序列化为字符串。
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
