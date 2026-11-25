package com.baidubce.rds.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ForceSwitchingOfHotActiveInstanceGroupsRequest extends BaseBceRequest {

    /**
    * groupId
    */
    @JsonIgnore
    private String groupId;

    /**
    * 实例组中要切换为主角色的实例ID
    */
    private String leaderId;

    /**
    * 0 - 非故障（非故障状态时使用）1 - 故障
    */
    private Integer force;

    /**
    * 最大允许备库Behind\_Master值（0 表示要求备库和故障主库数据完全一致，建议业务从0开始逐步增加，直至最大容忍值，force=0时，该参数不生效 ）
    */
    private Integer maxBehind;

    public String getGroupId() {
        return groupId;
    }

    public ForceSwitchingOfHotActiveInstanceGroupsRequest setGroupId(String groupId) {
        this.groupId = groupId;
        return this;
    }

    public String getLeaderId() {
        return leaderId;
    }

    public ForceSwitchingOfHotActiveInstanceGroupsRequest setLeaderId(String leaderId) {
        this.leaderId = leaderId;
        return this;
    }

    public Integer getForce() {
        return force;
    }

    public ForceSwitchingOfHotActiveInstanceGroupsRequest setForce(Integer force) {
        this.force = force;
        return this;
    }

    public Integer getMaxBehind() {
        return maxBehind;
    }

    public ForceSwitchingOfHotActiveInstanceGroupsRequest setMaxBehind(Integer maxBehind) {
        this.maxBehind = maxBehind;
        return this;
    }

}
