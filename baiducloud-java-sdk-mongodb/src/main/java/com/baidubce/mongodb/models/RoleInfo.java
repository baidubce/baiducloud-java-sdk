package com.baidubce.mongodb.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class RoleInfo {
    /**
     * 数据库名称
     */
    private String dbName;

    /**
     * 此用户在该数据库的权限。取值范围：[read,readWrite]
     */
    private String role;

    public RoleInfo setDbName(String dbName) {
        this.dbName = dbName;
        return this;
    }

    public String getDbName() {
        return this.dbName;
    }

    public RoleInfo setRole(String role) {
        this.role = role;
        return this;
    }

    public String getRole() {
        return this.role;
    }

    @Override
    public String toString() {
        return "RoleInfo{" + "dbName=" + dbName + "\n" + "role=" + role + "\n" + "}";
    }

}