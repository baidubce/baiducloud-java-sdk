package com.baidubce.rabbitmq.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class OperationDetail {
    /**
     * 所属任务 ID。
     */
    private String actionId;

    /**
     * 本次操作的 ID。同一任务下的每次操作都有独立的 ID。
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
     * 操作创建时间，毫秒级 Unix 时间戳字符串。
     */
    private String createTime;

    /**
     * 操作开始时间，毫秒级 Unix 时间戳字符串。未设置时省略。
     */
    private String startTime;

    /**
     * 操作结束时间，毫秒级 Unix 时间戳字符串。尚未结束时可省略。
     */
    private String endTime;

    /**
     * 操作的执行分组。尚未生成分组时可能返回空数组或省略该字段。
     */
    private List<OperationGroup> groups;

    /**
     * 本次操作开始前的配置，格式为 JSON 字符串。无相关信息时省略。
     */
    private String sourceContext;

    /**
     * 本次操作的目标配置，格式为 JSON 字符串。无相关信息时省略。
     */
    private String targetContext;

    public OperationDetail setActionId(String actionId) {
        this.actionId = actionId;
        return this;
    }

    public String getActionId() {
        return this.actionId;
    }

    public OperationDetail setOperationId(String operationId) {
        this.operationId = operationId;
        return this;
    }

    public String getOperationId() {
        return this.operationId;
    }

    public OperationDetail setType(String type) {
        this.type = type;
        return this;
    }

    public String getType() {
        return this.type;
    }

    public OperationDetail setState(String state) {
        this.state = state;
        return this;
    }

    public String getState() {
        return this.state;
    }

    public OperationDetail setProcess(Integer process) {
        this.process = process;
        return this;
    }

    public Integer getProcess() {
        return this.process;
    }

    public OperationDetail setSchedule(String schedule) {
        this.schedule = schedule;
        return this;
    }

    public String getSchedule() {
        return this.schedule;
    }

    public OperationDetail setStarted(Boolean started) {
        this.started = started;
        return this;
    }

    public Boolean getStarted() {
        return this.started;
    }

    public OperationDetail setCreateTime(String createTime) {
        this.createTime = createTime;
        return this;
    }

    public String getCreateTime() {
        return this.createTime;
    }

    public OperationDetail setStartTime(String startTime) {
        this.startTime = startTime;
        return this;
    }

    public String getStartTime() {
        return this.startTime;
    }

    public OperationDetail setEndTime(String endTime) {
        this.endTime = endTime;
        return this;
    }

    public String getEndTime() {
        return this.endTime;
    }

    public OperationDetail setGroups(List<OperationGroup> groups) {
        this.groups = groups;
        return this;
    }

    public List<OperationGroup> getGroups() {
        return this.groups;
    }

    public OperationDetail setSourceContext(String sourceContext) {
        this.sourceContext = sourceContext;
        return this;
    }

    public String getSourceContext() {
        return this.sourceContext;
    }

    public OperationDetail setTargetContext(String targetContext) {
        this.targetContext = targetContext;
        return this;
    }

    public String getTargetContext() {
        return this.targetContext;
    }

    @Override
    public String toString() {
        return "OperationDetail{" + "actionId=" + actionId + "\n" + "operationId=" + operationId + "\n" + "type=" + type + "\n" + "state=" + state + "\n" + "process=" + process
                + "\n" + "schedule=" + schedule + "\n" + "started=" + started + "\n" + "createTime=" + createTime + "\n" + "startTime=" + startTime + "\n" + "endTime=" + endTime
                + "\n" + "groups=" + groups + "\n" + "sourceContext=" + sourceContext + "\n" + "targetContext=" + targetContext + "\n" + "}";
    }

}