package com.baidubce.cfc.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class GetEventSourceMappingRequest extends BaseBceRequest {

    /**
    * UUID
    */
    @JsonIgnore
    private String UUID;

    public String getUUID() {
        return UUID;
    }

    public GetEventSourceMappingRequest setUUID(String UUID) {
        this.UUID = UUID;
        return this;
    }

}
