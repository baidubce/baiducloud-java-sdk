package com.baidubce.rds.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class JoinAnInstanceGroupRequest extends BaseBceRequest {

    /**
    * groupId
    */
    @JsonIgnore
    private String groupId;

    /**
    * 实例ID
    */
    private String followerId;

    public String getGroupId() {
        return groupId;
    }

    public JoinAnInstanceGroupRequest setGroupId(String groupId) {
        this.groupId = groupId;
        return this;
    }

    public String getFollowerId() {
        return followerId;
    }

    public JoinAnInstanceGroupRequest setFollowerId(String followerId) {
        this.followerId = followerId;
        return this;
    }

}
