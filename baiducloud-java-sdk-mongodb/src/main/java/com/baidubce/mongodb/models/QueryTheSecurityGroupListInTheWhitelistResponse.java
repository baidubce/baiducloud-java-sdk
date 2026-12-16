package com.baidubce.mongodb.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class QueryTheSecurityGroupListInTheWhitelistResponse extends BaseBceResponse {

    /**
    * 当前实例已关联的安全组列表。
    */
    private List<SecurityGroupModel> securityGroups;

    /**
    * 安全组短 ID。
    */
    @JsonProperty("securityGroups[].shortId")
    private String securityGroupsShortId;

    /**
    * 安全组 UUID。
    */
    @JsonProperty("securityGroups[].uuid")
    private String securityGroupsUuid;

    /**
    * 安全组名称。
    */
    @JsonProperty("securityGroups[].name")
    private String securityGroupsName;

    /**
    * 安全组描述。
    */
    @JsonProperty("securityGroups[].desc")
    private String securityGroupsDesc;

    /**
    * 安全组所属 VPC ID。
    */
    @JsonProperty("securityGroups[].vpcId")
    private String securityGroupsVpcId;

    public List<SecurityGroupModel> getSecurityGroups() {
        return securityGroups;
    }

    public QueryTheSecurityGroupListInTheWhitelistResponse setSecurityGroups(List<SecurityGroupModel> securityGroups) {
        this.securityGroups = securityGroups;
        return this;
    }

    public String getSecurityGroupsShortId() {
        return securityGroupsShortId;
    }

    public QueryTheSecurityGroupListInTheWhitelistResponse setSecurityGroupsShortId(String securityGroupsShortId) {
        this.securityGroupsShortId = securityGroupsShortId;
        return this;
    }

    public String getSecurityGroupsUuid() {
        return securityGroupsUuid;
    }

    public QueryTheSecurityGroupListInTheWhitelistResponse setSecurityGroupsUuid(String securityGroupsUuid) {
        this.securityGroupsUuid = securityGroupsUuid;
        return this;
    }

    public String getSecurityGroupsName() {
        return securityGroupsName;
    }

    public QueryTheSecurityGroupListInTheWhitelistResponse setSecurityGroupsName(String securityGroupsName) {
        this.securityGroupsName = securityGroupsName;
        return this;
    }

    public String getSecurityGroupsDesc() {
        return securityGroupsDesc;
    }

    public QueryTheSecurityGroupListInTheWhitelistResponse setSecurityGroupsDesc(String securityGroupsDesc) {
        this.securityGroupsDesc = securityGroupsDesc;
        return this;
    }

    public String getSecurityGroupsVpcId() {
        return securityGroupsVpcId;
    }

    public QueryTheSecurityGroupListInTheWhitelistResponse setSecurityGroupsVpcId(String securityGroupsVpcId) {
        this.securityGroupsVpcId = securityGroupsVpcId;
        return this;
    }

    @Override
    public String toString() {
        return "QueryTheSecurityGroupListInTheWhitelistResponse{" + "securityGroups=" + securityGroups + "\n" + "securityGroupsShortId=" + securityGroupsShortId + "\n"
                + "securityGroupsUuid=" + securityGroupsUuid + "\n" + "securityGroupsName=" + securityGroupsName + "\n" + "securityGroupsDesc=" + securityGroupsDesc + "\n"
                + "securityGroupsVpcId=" + securityGroupsVpcId + "\n" + "}";
    }

}
