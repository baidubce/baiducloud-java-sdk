package com.baidubce.cce.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class IAMRole {
    /**
     * IAM 角色名称
     */
    private String roleName;

    /**
     * IAM 角色 ID
     */
    private String roleID;

    public IAMRole setRoleName(String roleName) {
        this.roleName = roleName;
        return this;
    }

    public String getRoleName() {
        return this.roleName;
    }

    public IAMRole setRoleID(String roleID) {
        this.roleID = roleID;
        return this;
    }

    public String getRoleID() {
        return this.roleID;
    }

    @Override
    public String toString() {
        return "IAMRole{" + "roleName=" + roleName + "\n" + "roleID=" + roleID + "\n" + "}";
    }

}