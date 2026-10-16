package com.baidubce.cfc.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

public class ListEventSourceMappingsResponse extends BaseBceResponse {
    @JsonProperty("EventSourceMappings") private List<EventSourceMapping> eventSourceMappings;
    @JsonProperty("NextMarker") private String nextMarker;
    public List<EventSourceMapping> getEventSourceMappings() {
        return eventSourceMappings;
    }

    public ListEventSourceMappingsResponse setEventSourceMappings(List<EventSourceMapping> value) {
        this.eventSourceMappings = value;
        return this;
    }

    public String getNextMarker() {
        return nextMarker;
    }

    public ListEventSourceMappingsResponse setNextMarker(String value) {
        this.nextMarker = value;
        return this;
    }

}
