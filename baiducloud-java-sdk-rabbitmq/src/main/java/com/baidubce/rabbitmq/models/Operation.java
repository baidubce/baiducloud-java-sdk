package com.baidubce.rabbitmq.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class Operation {
    /**
     * 所属任务 ID。
     */
    private String actionId;

    /**
     * 所属任务名称。
     */
    private String name;

    /**
     * 所属任务的状态。请查看 `state` 判断本次操作的执行结果。
     */
    private String status;

    /**
     * 操作 ID。调用「获取操作详情」时，请同时传入所属任务的 `actionId`。
     */
    private String operationId;

    /**
     * 操作类型，例如 `SUSPEND_CLUSTER`。
     */
    private String type;

    /**
     * 操作状态，例如 `RUNNING`、`FINISHED` 或 `FAILED`。
     */
    private String state;

    /**
     * 操作进度百分比。执行失败时也可能为 `100`，请结合 `state` 判断执行结果。
     */
    private Integer process;

    /**
     * 调度方式，`EXECUTE` 表示执行，`SUSPEND` 表示暂停。
     */
    private String schedule;

    /**
     * 是否已到操作的开始时间。即使为 `true`，操作仍可能在等待执行（`PENDING`）。请查看 `state` 确认实际状态。
     */
    private Boolean started;

    /**
     * 操作创建时间，使用 UTC 时间。
     */
    private String createTime;

    /**
     * 操作开始时间，使用 UTC 时间。未设置时省略。
     */
    private String startTime;

    /**
     * 操作结束时间，使用 UTC 时间。尚未结束时可省略。
     */
    private String endTime;

    public Operation setActionId(String actionId) {
        this.actionId = actionId;
        return this;
    }

    public String getActionId() {
        return this.actionId;
    }

    public Operation setName(String name) {
        this.name = name;
        return this;
    }

    public String getName() {
        return this.name;
    }

    public Operation setStatus(String status) {
        this.status = status;
        return this;
    }

    public String getStatus() {
        return this.status;
    }

    public Operation setOperationId(String operationId) {
        this.operationId = operationId;
        return this;
    }

    public String getOperationId() {
        return this.operationId;
    }

    public Operation setType(String type) {
        this.type = type;
        return this;
    }

    public String getType() {
        return this.type;
    }

    public Operation setState(String state) {
        this.state = state;
        return this;
    }

    public String getState() {
        return this.state;
    }

    public Operation setProcess(Integer process) {
        this.process = process;
        return this;
    }

    public Integer getProcess() {
        return this.process;
    }

    public Operation setSchedule(String schedule) {
        this.schedule = schedule;
        return this;
    }

    public String getSchedule() {
        return this.schedule;
    }

    public Operation setStarted(Boolean started) {
        this.started = started;
        return this;
    }

    public Boolean getStarted() {
        return this.started;
    }

    public Operation setCreateTime(String createTime) {
        this.createTime = createTime;
        return this;
    }

    public String getCreateTime() {
        return this.createTime;
    }

    public Operation setStartTime(String startTime) {
        this.startTime = startTime;
        return this;
    }

    public String getStartTime() {
        return this.startTime;
    }

    public Operation setEndTime(String endTime) {
        this.endTime = endTime;
        return this;
    }

    public String getEndTime() {
        return this.endTime;
    }

    @Override
    public String toString() {
        return "Operation{" + "actionId=" + actionId + "\n" + "name=" + name + "\n" + "status=" + status + "\n" + "operationId=" + operationId + "\n" + "type=" + type + "\n"
                + "state=" + state + "\n" + "process=" + process + "\n" + "schedule=" + schedule + "\n" + "started=" + started + "\n" + "createTime=" + createTime + "\n"
                + "startTime=" + startTime + "\n" + "endTime=" + endTime + "\n" + "}";
    }

}