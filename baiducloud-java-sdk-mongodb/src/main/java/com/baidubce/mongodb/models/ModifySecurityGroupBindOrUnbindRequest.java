package com.baidubce.mongodb.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ModifySecurityGroupBindOrUnbindRequest extends BaseBceRequest {

    /**
    * instanceId
    */
    @JsonIgnore
    private String instanceId;

    /**
    * 操作类型：`bind` 表示绑定，`unbind` 表示解绑。
    */
    private String action;

    /**
    * 安全组 ID 列表，不能为空。
    */
    private List<String> securityGroupIds;

    public String getInstanceId() {
        return instanceId;
    }

    public ModifySecurityGroupBindOrUnbindRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }

    public String getAction() {
        return action;
    }

    public ModifySecurityGroupBindOrUnbindRequest setAction(String action) {
        this.action = action;
        return this;
    }

    public List<String> getSecurityGroupIds() {
        return securityGroupIds;
    }

    public ModifySecurityGroupBindOrUnbindRequest setSecurityGroupIds(List<String> securityGroupIds) {
        this.securityGroupIds = securityGroupIds;
        return this;
    }

}
