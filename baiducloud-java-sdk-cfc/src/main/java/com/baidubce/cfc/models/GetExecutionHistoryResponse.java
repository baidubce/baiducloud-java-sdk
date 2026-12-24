package com.baidubce.cfc.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class GetExecutionHistoryResponse extends BaseBceResponse {

    /**
    * 本次执行的历史事件列表。
    */
    private List<ExecutionHistoryEvent> events;

    /**
    * 本次执行的名称。
    */
    private String executionName;

    public List<ExecutionHistoryEvent> getEvents() {
        return events;
    }

    public GetExecutionHistoryResponse setEvents(List<ExecutionHistoryEvent> events) {
        this.events = events;
        return this;
    }

    public String getExecutionName() {
        return executionName;
    }

    public GetExecutionHistoryResponse setExecutionName(String executionName) {
        this.executionName = executionName;
        return this;
    }

    @Override
    public String toString() {
        return "GetExecutionHistoryResponse{" + "events=" + events + "\n" + "executionName=" + executionName + "\n" + "}";
    }

}
