package com.baidubce.mongodb.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class User {
    /**
     * 用户名称
     */
    private String name;

    /**
     * 用户备注信息
     */
    private String description;

    /**
     * 用户权限列表
     */
    private List<RoleInfo> roles;

    public User setName(String name) {
        this.name = name;
        return this;
    }

    public String getName() {
        return this.name;
    }

    public User setDescription(String description) {
        this.description = description;
        return this;
    }

    public String getDescription() {
        return this.description;
    }

    public User setRoles(List<RoleInfo> roles) {
        this.roles = roles;
        return this;
    }

    public List<RoleInfo> getRoles() {
        return this.roles;
    }

    @Override
    public String toString() {
        return "User{" + "name=" + name + "\n" + "description=" + description + "\n" + "roles=" + roles + "\n" + "}";
    }

}