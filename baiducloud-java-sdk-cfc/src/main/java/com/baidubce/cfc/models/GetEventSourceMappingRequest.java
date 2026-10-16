package com.baidubce.cfc.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;

public class GetEventSourceMappingRequest extends BaseBceRequest {
    @JsonIgnore private String uuid;
    public String getUuid() {
        return uuid;
    }

    public GetEventSourceMappingRequest setUuid(String value) {
        this.uuid = value;
        return this;
    }

}
