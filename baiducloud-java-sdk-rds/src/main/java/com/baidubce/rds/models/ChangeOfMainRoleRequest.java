package com.baidubce.rds.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ChangeOfMainRoleRequest extends BaseBceRequest {

    /**
    * groupId
    */
    @JsonIgnore
    private String groupId;

    /**
    * 主角色ID
    */
    private String leaderId;

    public String getGroupId() {
        return groupId;
    }

    public ChangeOfMainRoleRequest setGroupId(String groupId) {
        this.groupId = groupId;
        return this;
    }

    public String getLeaderId() {
        return leaderId;
    }

    public ChangeOfMainRoleRequest setLeaderId(String leaderId) {
        this.leaderId = leaderId;
        return this;
    }

}
