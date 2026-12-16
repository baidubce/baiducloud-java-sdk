package com.baidubce.mongodb.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class MemberMode {
    /**
     * 子网短id
     */
    private String subnetId;

    /**
     * 角色
     */
    private String role;

    public MemberMode setSubnetId(String subnetId) {
        this.subnetId = subnetId;
        return this;
    }

    public String getSubnetId() {
        return this.subnetId;
    }

    public MemberMode setRole(String role) {
        this.role = role;
        return this;
    }

    public String getRole() {
        return this.role;
    }

    @Override
    public String toString() {
        return "MemberMode{" + "subnetId=" + subnetId + "\n" + "role=" + role + "\n" + "}";
    }

}