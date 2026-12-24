package com.baidubce.cfc.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ListEventSourceMappingsResponse extends BaseBceResponse {

    /**
    * 事件源映射列表，无结果时返回空数组。
    */
    @JsonProperty("EventSourceMappings")
    private List<EventSourceMapping> eventSourceMappings;

    /**
    * 下一页起始标记。最后一页不返回该字段。
    */
    @JsonProperty("NextMarker")
    private String nextMarker;

    public List<EventSourceMapping> getEventSourceMappings() {
        return eventSourceMappings;
    }

    public ListEventSourceMappingsResponse setEventSourceMappings(List<EventSourceMapping> eventSourceMappings) {
        this.eventSourceMappings = eventSourceMappings;
        return this;
    }

    public String getNextMarker() {
        return nextMarker;
    }

    public ListEventSourceMappingsResponse setNextMarker(String nextMarker) {
        this.nextMarker = nextMarker;
        return this;
    }

    @Override
    public String toString() {
        return "ListEventSourceMappingsResponse{" + "eventSourceMappings=" + eventSourceMappings + "\n" + "nextMarker=" + nextMarker + "\n" + "}";
    }

}
