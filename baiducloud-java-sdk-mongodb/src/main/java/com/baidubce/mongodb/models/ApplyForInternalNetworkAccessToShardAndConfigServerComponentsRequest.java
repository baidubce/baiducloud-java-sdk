package com.baidubce.mongodb.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ApplyForInternalNetworkAccessToShardAndConfigServerComponentsRequest extends BaseBceRequest {

    /**
    * instanceId
    */
    @JsonIgnore
    private String instanceId;

    /**
    * 数据库实例 ID，建议与 Path 中的`instanceId` 保持一致。
    */
    private String dbInstanceId;

    /**
    * 需要申请内网访问的 Shard 或 Config Server 组件短 ID 列表。
    */
    private List<String> nodeIds;

    /**
    * 组件账号密码。申请 Config Server 内网访问时可传入；传入后后端会解密并校验密码格式。
    */
    private String accountPassword;

    public String getInstanceId() {
        return instanceId;
    }

    public ApplyForInternalNetworkAccessToShardAndConfigServerComponentsRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }

    public String getDbInstanceId() {
        return dbInstanceId;
    }

    public ApplyForInternalNetworkAccessToShardAndConfigServerComponentsRequest setDbInstanceId(String dbInstanceId) {
        this.dbInstanceId = dbInstanceId;
        return this;
    }

    public List<String> getNodeIds() {
        return nodeIds;
    }

    public ApplyForInternalNetworkAccessToShardAndConfigServerComponentsRequest setNodeIds(List<String> nodeIds) {
        this.nodeIds = nodeIds;
        return this;
    }

    public String getAccountPassword() {
        return accountPassword;
    }

    public ApplyForInternalNetworkAccessToShardAndConfigServerComponentsRequest setAccountPassword(String accountPassword) {
        this.accountPassword = accountPassword;
        return this;
    }

}
