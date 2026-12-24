package com.baidubce.cfc.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DescribeExecutionResponse extends BaseBceResponse {

    /**
    * 本次执行的输入，以字符串返回。
    */
    private String input;

    /**
    * 本次执行的输出，尚无输出时可为空。
    */
    private String output;

    /**
    * 执行开始的 Unix 时间戳，单位为毫秒。
    */
    private Long startedTime;

    /**
    * 执行结束的 Unix 时间戳，单位为毫秒。
    */
    private Long stoppedTime;

    /**
    * 本次执行所属的工作流名称。
    */
    private String flowName;

    /**
    * 执行名称，对应请求中的 executionName。
    */
    private String name;

    /**
    * 执行状态，可取 Running、Succeed、Fail、Stopped 或 Timeout。
    */
    private String status;

    /**
    * 本次执行使用的工作流定义。
    */
    private String flowDefinition;

    public String getInput() {
        return input;
    }

    public DescribeExecutionResponse setInput(String input) {
        this.input = input;
        return this;
    }

    public String getOutput() {
        return output;
    }

    public DescribeExecutionResponse setOutput(String output) {
        this.output = output;
        return this;
    }

    public Long getStartedTime() {
        return startedTime;
    }

    public DescribeExecutionResponse setStartedTime(Long startedTime) {
        this.startedTime = startedTime;
        return this;
    }

    public Long getStoppedTime() {
        return stoppedTime;
    }

    public DescribeExecutionResponse setStoppedTime(Long stoppedTime) {
        this.stoppedTime = stoppedTime;
        return this;
    }

    public String getFlowName() {
        return flowName;
    }

    public DescribeExecutionResponse setFlowName(String flowName) {
        this.flowName = flowName;
        return this;
    }

    public String getName() {
        return name;
    }

    public DescribeExecutionResponse setName(String name) {
        this.name = name;
        return this;
    }

    public String getStatus() {
        return status;
    }

    public DescribeExecutionResponse setStatus(String status) {
        this.status = status;
        return this;
    }

    public String getFlowDefinition() {
        return flowDefinition;
    }

    public DescribeExecutionResponse setFlowDefinition(String flowDefinition) {
        this.flowDefinition = flowDefinition;
        return this;
    }

    @Override
    public String toString() {
        return "DescribeExecutionResponse{" + "input=" + input + "\n" + "output=" + output + "\n" + "startedTime=" + startedTime + "\n" + "stoppedTime=" + stoppedTime + "\n"
                + "flowName=" + flowName + "\n" + "name=" + name + "\n" + "status=" + status + "\n" + "flowDefinition=" + flowDefinition + "\n" + "}";
    }

}
