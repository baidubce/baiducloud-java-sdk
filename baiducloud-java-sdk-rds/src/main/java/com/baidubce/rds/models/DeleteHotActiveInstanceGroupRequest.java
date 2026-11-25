package com.baidubce.rds.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DeleteHotActiveInstanceGroupRequest extends BaseBceRequest {

    /**
    * groupId
    */
    @JsonIgnore
    private String groupId;

    public String getGroupId() {
        return groupId;
    }

    public DeleteHotActiveInstanceGroupRequest setGroupId(String groupId) {
        this.groupId = groupId;
        return this;
    }

}
