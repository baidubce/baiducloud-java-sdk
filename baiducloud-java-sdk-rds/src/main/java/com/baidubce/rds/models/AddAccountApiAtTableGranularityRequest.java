package com.baidubce.rds.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class AddAccountApiAtTableGranularityRequest extends BaseBceRequest {

    /**
    * instanceId
    */
    @JsonIgnore
    private String instanceId;

    /**
    * 账号名，需匹配账号名规则
    */
    private String user;

    /**
    * 来源主机
    */
    private String host;

    /**
    * 账号密码
    */
    private String password;

    /**
    * 账号类型
    */
    private String type;

    /**
    * 是否超级用户
    */
    private String superUserFlag;

    /**
    * 备注
    */
    private String remark;

    /**
    * privilege
    */
    private TableLevelPrivilegeRequest privilege;

    public String getInstanceId() {
        return instanceId;
    }

    public AddAccountApiAtTableGranularityRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }

    public String getUser() {
        return user;
    }

    public AddAccountApiAtTableGranularityRequest setUser(String user) {
        this.user = user;
        return this;
    }

    public String getHost() {
        return host;
    }

    public AddAccountApiAtTableGranularityRequest setHost(String host) {
        this.host = host;
        return this;
    }

    public String getPassword() {
        return password;
    }

    public AddAccountApiAtTableGranularityRequest setPassword(String password) {
        this.password = password;
        return this;
    }

    public String getType() {
        return type;
    }

    public AddAccountApiAtTableGranularityRequest setType(String type) {
        this.type = type;
        return this;
    }

    public String getSuperUserFlag() {
        return superUserFlag;
    }

    public AddAccountApiAtTableGranularityRequest setSuperUserFlag(String superUserFlag) {
        this.superUserFlag = superUserFlag;
        return this;
    }

    public String getRemark() {
        return remark;
    }

    public AddAccountApiAtTableGranularityRequest setRemark(String remark) {
        this.remark = remark;
        return this;
    }

    public TableLevelPrivilegeRequest getPrivilege() {
        return privilege;
    }

    public AddAccountApiAtTableGranularityRequest setPrivilege(TableLevelPrivilegeRequest privilege) {
        this.privilege = privilege;
        return this;
    }

}
