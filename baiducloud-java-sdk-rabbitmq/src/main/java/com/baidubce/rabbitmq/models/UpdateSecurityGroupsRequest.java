package com.baidubce.rabbitmq.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class UpdateSecurityGroupsRequest extends BaseBceRequest {

    /**
    * clusterId
    */
    @JsonIgnore
    private String clusterId;

    /**
    * 变更后的完整安全组 ID 列表。每个 ID 由 `g-` 和 12 位英文字母或数字组成。列表不能为空，不能有空值或重复 ID，且安全组集合需要与当前集合不同。
    */
    private List<String> securityGroupIds;

    public String getClusterId() {
        return clusterId;
    }

    public UpdateSecurityGroupsRequest setClusterId(String clusterId) {
        this.clusterId = clusterId;
        return this;
    }

    public List<String> getSecurityGroupIds() {
        return securityGroupIds;
    }

    public UpdateSecurityGroupsRequest setSecurityGroupIds(List<String> securityGroupIds) {
        this.securityGroupIds = securityGroupIds;
        return this;
    }

}
