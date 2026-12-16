package com.baidubce.mongodb.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class MigrationOfAvailabilityZoneRequest extends BaseBceRequest {

    /**
    * dbInstanceId
    */
    @JsonIgnore
    private String dbInstanceId;

    /**
    * subnets
    */
    private SubnetModel subnets;

    /**
    * 子网短id
    */
    private String subnetId;

    /**
    * 可用区
    */
    private String zoneName;

    /**
    * members
    */
    private MemberMode members;

    /**
    * 角色
    */
    private String role;

    public String getDbInstanceId() {
        return dbInstanceId;
    }

    public MigrationOfAvailabilityZoneRequest setDbInstanceId(String dbInstanceId) {
        this.dbInstanceId = dbInstanceId;
        return this;
    }

    public SubnetModel getSubnets() {
        return subnets;
    }

    public MigrationOfAvailabilityZoneRequest setSubnets(SubnetModel subnets) {
        this.subnets = subnets;
        return this;
    }

    public String getSubnetId() {
        return subnetId;
    }

    public MigrationOfAvailabilityZoneRequest setSubnetId(String subnetId) {
        this.subnetId = subnetId;
        return this;
    }

    public String getZoneName() {
        return zoneName;
    }

    public MigrationOfAvailabilityZoneRequest setZoneName(String zoneName) {
        this.zoneName = zoneName;
        return this;
    }

    public MemberMode getMembers() {
        return members;
    }

    public MigrationOfAvailabilityZoneRequest setMembers(MemberMode members) {
        this.members = members;
        return this;
    }

    public String getRole() {
        return role;
    }

    public MigrationOfAvailabilityZoneRequest setRole(String role) {
        this.role = role;
        return this;
    }

}
