package com.baidubce.cfc.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ExecutionHistoryEvent {
    private Long costTime;
    private String eventDetail;
    private String eventId;
    private String executionId;
    private String stateName;
    private Long time;
    private String type;

    public Long getCostTime() {
        return costTime;
    }

    public ExecutionHistoryEvent setCostTime(Long costTime) {
        this.costTime = costTime;
        return this;
    }

    public String getEventDetail() {
        return eventDetail;
    }

    public ExecutionHistoryEvent setEventDetail(String eventDetail) {
        this.eventDetail = eventDetail;
        return this;
    }

    public String getEventId() {
        return eventId;
    }

    public ExecutionHistoryEvent setEventId(String eventId) {
        this.eventId = eventId;
        return this;
    }

    public String getExecutionId() {
        return executionId;
    }

    public ExecutionHistoryEvent setExecutionId(String executionId) {
        this.executionId = executionId;
        return this;
    }

    public String getStateName() {
        return stateName;
    }

    public ExecutionHistoryEvent setStateName(String stateName) {
        this.stateName = stateName;
        return this;
    }

    public Long getTime() {
        return time;
    }

    public ExecutionHistoryEvent setTime(Long time) {
        this.time = time;
        return this;
    }

    public String getType() {
        return type;
    }

    public ExecutionHistoryEvent setType(String type) {
        this.type = type;
        return this;
    }
}
