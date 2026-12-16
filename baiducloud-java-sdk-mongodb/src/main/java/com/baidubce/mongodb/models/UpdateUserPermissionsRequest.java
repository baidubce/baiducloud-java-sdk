package com.baidubce.mongodb.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class UpdateUserPermissionsRequest extends BaseBceRequest {

    /**
    * instanceId
    */
    @JsonIgnore
    private String instanceId;

    /**
    * 用户名称
    */
    private String name;

    /**
    * 用户权限列表
    */
    private List<RoleInfo> roles;

    public String getInstanceId() {
        return instanceId;
    }

    public UpdateUserPermissionsRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }

    public String getName() {
        return name;
    }

    public UpdateUserPermissionsRequest setName(String name) {
        this.name = name;
        return this;
    }

    public List<RoleInfo> getRoles() {
        return roles;
    }

    public UpdateUserPermissionsRequest setRoles(List<RoleInfo> roles) {
        this.roles = roles;
        return this;
    }

}
