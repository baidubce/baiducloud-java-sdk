package com.baidubce.cfc.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class StartExecutionResponse extends BaseBceResponse {

    /**
    * 执行的输入数据
    */
    private String input;

    /**
    * 执行的输出信息，若还未执行完则为空字符串
    */
    private String output;

    /**
    * 执行的开始时间戳
    */
    private Integer startedTime;

    /**
    * 执行的结束时间戳，若未执行完则为0
    */
    private Integer stoppedTime;

    /**
    * 执行所属的工作流的名称
    */
    private String flowName;

    /**
    * 执行的名称
    */
    private String name;

    /**
    * 执行的状态，可能的值有Fail/Succeed/Running/Stopped/Timeout
    */
    private String status;

    /**
    * 执行的工作流的定义
    */
    private String flowDefinition;

    public String getInput() {
        return input;
    }

    public StartExecutionResponse setInput(String input) {
        this.input = input;
        return this;
    }

    public String getOutput() {
        return output;
    }

    public StartExecutionResponse setOutput(String output) {
        this.output = output;
        return this;
    }

    public Integer getStartedTime() {
        return startedTime;
    }

    public StartExecutionResponse setStartedTime(Integer startedTime) {
        this.startedTime = startedTime;
        return this;
    }

    public Integer getStoppedTime() {
        return stoppedTime;
    }

    public StartExecutionResponse setStoppedTime(Integer stoppedTime) {
        this.stoppedTime = stoppedTime;
        return this;
    }

    public String getFlowName() {
        return flowName;
    }

    public StartExecutionResponse setFlowName(String flowName) {
        this.flowName = flowName;
        return this;
    }

    public String getName() {
        return name;
    }

    public StartExecutionResponse setName(String name) {
        this.name = name;
        return this;
    }

    public String getStatus() {
        return status;
    }

    public StartExecutionResponse setStatus(String status) {
        this.status = status;
        return this;
    }

    public String getFlowDefinition() {
        return flowDefinition;
    }

    public StartExecutionResponse setFlowDefinition(String flowDefinition) {
        this.flowDefinition = flowDefinition;
        return this;
    }

    @Override
    public String toString() {
        return "StartExecutionResponse{" + "input=" + input + "\n" + "output=" + output + "\n" + "startedTime=" + startedTime + "\n" + "stoppedTime=" + stoppedTime + "\n"
                + "flowName=" + flowName + "\n" + "name=" + name + "\n" + "status=" + status + "\n" + "flowDefinition=" + flowDefinition + "\n" + "}";
    }

}
