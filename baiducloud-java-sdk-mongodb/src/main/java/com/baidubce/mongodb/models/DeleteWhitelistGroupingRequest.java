package com.baidubce.mongodb.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DeleteWhitelistGroupingRequest extends BaseBceRequest {

    /**
    * instanceId
    */
    @JsonIgnore
    private String instanceId;

    /**
    * uuid
    */
    @JsonIgnore
    private String uuid;

    public String getInstanceId() {
        return instanceId;
    }

    public DeleteWhitelistGroupingRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }

    public String getUuid() {
        return uuid;
    }

    public DeleteWhitelistGroupingRequest setUuid(String uuid) {
        this.uuid = uuid;
        return this;
    }

}
