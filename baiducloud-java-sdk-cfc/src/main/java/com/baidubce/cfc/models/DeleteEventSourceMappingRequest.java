package com.baidubce.cfc.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;

public class DeleteEventSourceMappingRequest extends BaseBceRequest {
    @JsonIgnore private String uuid;
    public String getUuid() {
        return uuid;
    }

    public DeleteEventSourceMappingRequest setUuid(String value) {
        this.uuid = value;
        return this;
    }

}
