package com.baidubce.rds.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class MinorVersionPreCheckRequest extends BaseBceRequest {

    /**
    * 主地域的主实例ID
    */
    private String leaderId;

    /**
    * 从地域的主实例ID
    */
    private String followerId;

    public String getLeaderId() {
        return leaderId;
    }

    public MinorVersionPreCheckRequest setLeaderId(String leaderId) {
        this.leaderId = leaderId;
        return this;
    }

    public String getFollowerId() {
        return followerId;
    }

    public MinorVersionPreCheckRequest setFollowerId(String followerId) {
        this.followerId = followerId;
        return this;
    }

}
