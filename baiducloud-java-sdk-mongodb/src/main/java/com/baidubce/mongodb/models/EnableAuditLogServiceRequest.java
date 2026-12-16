package com.baidubce.mongodb.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class EnableAuditLogServiceRequest extends BaseBceRequest {

    /**
    * instanceId
    */
    @JsonIgnore
    private String instanceId;

    /**
    * 日志类型（如 `running`、`audit`），与查询参数 `type` 含义一致。
    */
    private String type;

    public String getInstanceId() {
        return instanceId;
    }

    public EnableAuditLogServiceRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }

    public String getType() {
        return type;
    }

    public EnableAuditLogServiceRequest setType(String type) {
        this.type = type;
        return this;
    }

}
