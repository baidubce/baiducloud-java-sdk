package com.baidubce.cfc.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import java.util.Map;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ListExecutionsResponse extends BaseBceResponse {

    /**
    * 执行列表；每项包含以下字段
    */
    private List<Map<String, String>> executions;

    /**
    * 执行输出信息
    */
    @JsonProperty("executions[].output")
    private String executionsOutput;

    /**
    * 执行输入数据
    */
    @JsonProperty("executions[].input")
    private String executionsInput;

    /**
    * executionsStartedTime
    */
    @JsonProperty("executions[].startedTime")
    private Object executionsStartedTime;

    /**
    * executionsStoppedTime
    */
    @JsonProperty("executions[].stoppedTime")
    private Object executionsStoppedTime;

    /**
    * 所属工作流名称
    */
    @JsonProperty("executions[].flowName")
    private String executionsFlowName;

    /**
    * 执行名称
    */
    @JsonProperty("executions[].name")
    private String executionsName;

    /**
    * 执行状态：Fail、Succeed、Running、Stopped 或 Timeout
    */
    @JsonProperty("executions[].status")
    private String executionsStatus;

    /**
    * 执行时使用的工作流定义 YAML 字符串
    */
    @JsonProperty("executions[].flowDefinition")
    private String executionsFlowDefinition;

    /**
    * total
    */
    private Object total;

    public List<Map<String, String>> getExecutions() {
        return executions;
    }

    public ListExecutionsResponse setExecutions(List<Map<String, String>> executions) {
        this.executions = executions;
        return this;
    }

    public String getExecutionsOutput() {
        return executionsOutput;
    }

    public ListExecutionsResponse setExecutionsOutput(String executionsOutput) {
        this.executionsOutput = executionsOutput;
        return this;
    }

    public String getExecutionsInput() {
        return executionsInput;
    }

    public ListExecutionsResponse setExecutionsInput(String executionsInput) {
        this.executionsInput = executionsInput;
        return this;
    }

    public Object getExecutionsStartedTime() {
        return executionsStartedTime;
    }

    public ListExecutionsResponse setExecutionsStartedTime(Object executionsStartedTime) {
        this.executionsStartedTime = executionsStartedTime;
        return this;
    }

    public Object getExecutionsStoppedTime() {
        return executionsStoppedTime;
    }

    public ListExecutionsResponse setExecutionsStoppedTime(Object executionsStoppedTime) {
        this.executionsStoppedTime = executionsStoppedTime;
        return this;
    }

    public String getExecutionsFlowName() {
        return executionsFlowName;
    }

    public ListExecutionsResponse setExecutionsFlowName(String executionsFlowName) {
        this.executionsFlowName = executionsFlowName;
        return this;
    }

    public String getExecutionsName() {
        return executionsName;
    }

    public ListExecutionsResponse setExecutionsName(String executionsName) {
        this.executionsName = executionsName;
        return this;
    }

    public String getExecutionsStatus() {
        return executionsStatus;
    }

    public ListExecutionsResponse setExecutionsStatus(String executionsStatus) {
        this.executionsStatus = executionsStatus;
        return this;
    }

    public String getExecutionsFlowDefinition() {
        return executionsFlowDefinition;
    }

    public ListExecutionsResponse setExecutionsFlowDefinition(String executionsFlowDefinition) {
        this.executionsFlowDefinition = executionsFlowDefinition;
        return this;
    }

    public Object getTotal() {
        return total;
    }

    public ListExecutionsResponse setTotal(Object total) {
        this.total = total;
        return this;
    }

    @Override
    public String toString() {
        return "ListExecutionsResponse{" + "executions=" + executions + "\n" + "executionsOutput=" + executionsOutput + "\n" + "executionsInput=" + executionsInput + "\n"
                + "executionsStartedTime=" + executionsStartedTime + "\n" + "executionsStoppedTime=" + executionsStoppedTime + "\n" + "executionsFlowName=" + executionsFlowName
                + "\n" + "executionsName=" + executionsName + "\n" + "executionsStatus=" + executionsStatus + "\n" + "executionsFlowDefinition=" + executionsFlowDefinition + "\n"
                + "total=" + total + "\n" + "}";
    }

}
