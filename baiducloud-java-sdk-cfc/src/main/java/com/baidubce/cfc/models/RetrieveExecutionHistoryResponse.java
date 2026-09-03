package com.baidubce.cfc.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class RetrieveExecutionHistoryResponse extends BaseBceResponse {

    /**
    * 执行历史列表；每项包含以下字段
    */
    private List<Map<String, String>> events;

    /**
    * 事件耗时，单位毫秒
    */
    @JsonProperty("events[].costTime")
    private Long eventsCostTime;

    /**
    * 事件详情 JSON 字符串
    */
    @JsonProperty("events[].eventDetail")
    private String eventsEventDetail;

    /**
    * 事件 ID
    */
    @JsonProperty("events[].eventId")
    private String eventsEventId;

    /**
    * 执行 ID
    */
    @JsonProperty("events[].executionId")
    private String eventsExecutionId;

    /**
    * 状态名称
    */
    @JsonProperty("events[].stateName")
    private String eventsStateName;

    /**
    * 事件时间戳，单位毫秒
    */
    @JsonProperty("events[].time")
    private Long eventsTime;

    /**
    * 事件类型
    */
    @JsonProperty("events[].type")
    private String eventsType;

    public List<Map<String, String>> getEvents() {
        return events;
    }

    public RetrieveExecutionHistoryResponse setEvents(List<Map<String, String>> events) {
        this.events = events;
        return this;
    }

    public Long getEventsCostTime() {
        return eventsCostTime;
    }

    public RetrieveExecutionHistoryResponse setEventsCostTime(Long eventsCostTime) {
        this.eventsCostTime = eventsCostTime;
        return this;
    }

    public String getEventsEventDetail() {
        return eventsEventDetail;
    }

    public RetrieveExecutionHistoryResponse setEventsEventDetail(String eventsEventDetail) {
        this.eventsEventDetail = eventsEventDetail;
        return this;
    }

    public String getEventsEventId() {
        return eventsEventId;
    }

    public RetrieveExecutionHistoryResponse setEventsEventId(String eventsEventId) {
        this.eventsEventId = eventsEventId;
        return this;
    }

    public String getEventsExecutionId() {
        return eventsExecutionId;
    }

    public RetrieveExecutionHistoryResponse setEventsExecutionId(String eventsExecutionId) {
        this.eventsExecutionId = eventsExecutionId;
        return this;
    }

    public String getEventsStateName() {
        return eventsStateName;
    }

    public RetrieveExecutionHistoryResponse setEventsStateName(String eventsStateName) {
        this.eventsStateName = eventsStateName;
        return this;
    }

    public Long getEventsTime() {
        return eventsTime;
    }

    public RetrieveExecutionHistoryResponse setEventsTime(Long eventsTime) {
        this.eventsTime = eventsTime;
        return this;
    }

    public String getEventsType() {
        return eventsType;
    }

    public RetrieveExecutionHistoryResponse setEventsType(String eventsType) {
        this.eventsType = eventsType;
        return this;
    }

    @Override
    public String toString() {
        return "RetrieveExecutionHistoryResponse{" + "events=" + events + "\n" + "eventsCostTime=" + eventsCostTime + "\n" + "eventsEventDetail=" + eventsEventDetail + "\n"
                + "eventsEventId=" + eventsEventId + "\n" + "eventsExecutionId=" + eventsExecutionId + "\n" + "eventsStateName=" + eventsStateName + "\n" + "eventsTime="
                + eventsTime + "\n" + "eventsType=" + eventsType + "\n" + "}";
    }

}
