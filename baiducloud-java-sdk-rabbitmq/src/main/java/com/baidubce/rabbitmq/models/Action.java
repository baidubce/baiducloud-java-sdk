package com.baidubce.rabbitmq.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class Action {
    /**
     * 任务名称，例如 `RESUME_CLUSTER`（启动集群）和 `SUSPEND_CLUSTER`（停止集群）。
     */
    private String name;

    /**
     * 任务 ID，可用于调用「获取任务详情」。
     */
    private String actionId;

    /**
     * 
     */
    private String status;

    /**
     * 按执行顺序排列的操作列表，包括首次操作及后续的回滚、重试记录。
     */
    private List<Operation> operations;

    public Action setName(String name) {
        this.name = name;
        return this;
    }

    public String getName() {
        return this.name;
    }

    public Action setActionId(String actionId) {
        this.actionId = actionId;
        return this;
    }

    public String getActionId() {
        return this.actionId;
    }

    public Action setStatus(String status) {
        this.status = status;
        return this;
    }

    public String getStatus() {
        return this.status;
    }

    public Action setOperations(List<Operation> operations) {
        this.operations = operations;
        return this;
    }

    public List<Operation> getOperations() {
        return this.operations;
    }

    @Override
    public String toString() {
        return "Action{" + "name=" + name + "\n" + "actionId=" + actionId + "\n" + "status=" + status + "\n" + "operations=" + operations + "\n" + "}";
    }

}