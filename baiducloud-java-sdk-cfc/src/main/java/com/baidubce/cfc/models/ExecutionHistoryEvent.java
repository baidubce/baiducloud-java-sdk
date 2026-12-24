package com.baidubce.cfc.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ExecutionHistoryEvent {
    /**
     * 当前事件耗时，单位为毫秒。
     */
    private Long costTime;

    /**
     * 事件详情字符串，内容随事件类型而变化。
     */
    private String eventDetail;

    /**
     * 事件编号，使用字符串表示。
     */
    private String eventId;

    /**
     * 所属执行的唯一标识。
     */
    private String executionId;

    /**
     * 对应的工作流状态名称，无关联状态时为空字符串。
     */
    private String stateName;

    /**
     * 事件发生的 Unix 时间戳，单位为毫秒。
     */
    private Long time;

    /**
     * 事件类型，例如 ExecutionStarted 或 ExecutionSucceed。
     */
    private String type;

    public ExecutionHistoryEvent setCostTime(Long costTime) {
        this.costTime = costTime;
        return this;
    }

    public Long getCostTime() {
        return this.costTime;
    }

    public ExecutionHistoryEvent setEventDetail(String eventDetail) {
        this.eventDetail = eventDetail;
        return this;
    }

    public String getEventDetail() {
        return this.eventDetail;
    }

    public ExecutionHistoryEvent setEventId(String eventId) {
        this.eventId = eventId;
        return this;
    }

    public String getEventId() {
        return this.eventId;
    }

    public ExecutionHistoryEvent setExecutionId(String executionId) {
        this.executionId = executionId;
        return this;
    }

    public String getExecutionId() {
        return this.executionId;
    }

    public ExecutionHistoryEvent setStateName(String stateName) {
        this.stateName = stateName;
        return this;
    }

    public String getStateName() {
        return this.stateName;
    }

    public ExecutionHistoryEvent setTime(Long time) {
        this.time = time;
        return this;
    }

    public Long getTime() {
        return this.time;
    }

    public ExecutionHistoryEvent setType(String type) {
        this.type = type;
        return this;
    }

    public String getType() {
        return this.type;
    }

    @Override
    public String toString() {
        return "ExecutionHistoryEvent{" + "costTime=" + costTime + "\n" + "eventDetail=" + eventDetail + "\n" + "eventId=" + eventId + "\n" + "executionId=" + executionId + "\n"
                + "stateName=" + stateName + "\n" + "time=" + time + "\n" + "type=" + type + "\n" + "}";
    }

}