package com.baidubce.mongodb.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ShutDownTheAuditLogServiceRequest extends BaseBceRequest {

    /**
    * instanceId
    */
    @JsonIgnore
    private String instanceId;

    /**
    * 数据库实例 ID。
    */
    private String dbInstanceId;

    /**
    * 日志类型。
    */
    private String type;

    public String getInstanceId() {
        return instanceId;
    }

    public ShutDownTheAuditLogServiceRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }

    public String getDbInstanceId() {
        return dbInstanceId;
    }

    public ShutDownTheAuditLogServiceRequest setDbInstanceId(String dbInstanceId) {
        this.dbInstanceId = dbInstanceId;
        return this;
    }

    public String getType() {
        return type;
    }

    public ShutDownTheAuditLogServiceRequest setType(String type) {
        this.type = type;
        return this;
    }

}
