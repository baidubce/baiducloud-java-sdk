package com.baidubce.rds.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ChangeTheNameOfTheHotActiveInstanceGroupRequest extends BaseBceRequest {

    /**
    * groupId
    */
    @JsonIgnore
    private String groupId;

    /**
    * yhgroup\_7788
    */
    private String name;

    public String getGroupId() {
        return groupId;
    }

    public ChangeTheNameOfTheHotActiveInstanceGroupRequest setGroupId(String groupId) {
        this.groupId = groupId;
        return this;
    }

    public String getName() {
        return name;
    }

    public ChangeTheNameOfTheHotActiveInstanceGroupRequest setName(String name) {
        this.name = name;
        return this;
    }

}
