package com.baidubce.rds.models;

import com.baidubce.common.BaseBceRequest;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class BatchJoinTheHotActiveInstanceGroupRequest extends BaseBceRequest {

    /**
    * 主实例ID
    */
    private String leaderId;

    /**
    * 从实例数组
    */
    private List<String> followerIds;

    /**
    * 热活实例组名称
    */
    private String name;

    public String getLeaderId() {
        return leaderId;
    }

    public BatchJoinTheHotActiveInstanceGroupRequest setLeaderId(String leaderId) {
        this.leaderId = leaderId;
        return this;
    }

    public List<String> getFollowerIds() {
        return followerIds;
    }

    public BatchJoinTheHotActiveInstanceGroupRequest setFollowerIds(List<String> followerIds) {
        this.followerIds = followerIds;
        return this;
    }

    public String getName() {
        return name;
    }

    public BatchJoinTheHotActiveInstanceGroupRequest setName(String name) {
        this.name = name;
        return this;
    }

}
