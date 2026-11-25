package com.baidubce.rds.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class InstanceGroupDetailsResponse extends BaseBceResponse {

    /**
    * group
    */
    private Group group;

    public Group getGroup() {
        return group;
    }

    public InstanceGroupDetailsResponse setGroup(Group group) {
        this.group = group;
        return this;
    }

    @Override
    public String toString() {
        return "InstanceGroupDetailsResponse{" + "group=" + group + "\n" + "}";
    }

}
