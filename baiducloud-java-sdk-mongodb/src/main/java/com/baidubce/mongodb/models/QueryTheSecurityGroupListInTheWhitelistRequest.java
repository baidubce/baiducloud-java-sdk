package com.baidubce.mongodb.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class QueryTheSecurityGroupListInTheWhitelistRequest extends BaseBceRequest {

    /**
    * instanceId
    */
    @JsonIgnore
    private String instanceId;

    /**
    * listSecurityGroupsInWhitelist
    */
    @JsonIgnore
    private String listSecurityGroupsInWhitelist;

    public String getInstanceId() {
        return instanceId;
    }

    public QueryTheSecurityGroupListInTheWhitelistRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }

    public String getListSecurityGroupsInWhitelist() {
        return listSecurityGroupsInWhitelist;
    }

    public QueryTheSecurityGroupListInTheWhitelistRequest setListSecurityGroupsInWhitelist(String listSecurityGroupsInWhitelist) {
        this.listSecurityGroupsInWhitelist = listSecurityGroupsInWhitelist;
        return this;
    }

}
