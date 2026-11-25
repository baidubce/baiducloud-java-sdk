package com.baidubce.rds.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class CreateInstanceGroupRequest extends BaseBceRequest {

    /**
    * 实例组名称
    */
    private String name;

    /**
    * 实例ID
    */
    private String leaderId;

    public String getName() {
        return name;
    }

    public CreateInstanceGroupRequest setName(String name) {
        this.name = name;
        return this;
    }

    public String getLeaderId() {
        return leaderId;
    }

    public CreateInstanceGroupRequest setLeaderId(String leaderId) {
        this.leaderId = leaderId;
        return this;
    }

}
