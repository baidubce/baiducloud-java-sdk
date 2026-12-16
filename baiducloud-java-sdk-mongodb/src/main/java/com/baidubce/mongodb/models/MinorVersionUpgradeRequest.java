package com.baidubce.mongodb.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class MinorVersionUpgradeRequest extends BaseBceRequest {

    /**
    * instanceId
    */
    @JsonIgnore
    private String instanceId;

    /**
    * 执行方式。`duringMaintenance`：在维护时间窗口执行；不传：立即执行。
    */
    private String executionMode;

    public String getInstanceId() {
        return instanceId;
    }

    public MinorVersionUpgradeRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }

    public String getExecutionMode() {
        return executionMode;
    }

    public MinorVersionUpgradeRequest setExecutionMode(String executionMode) {
        this.executionMode = executionMode;
        return this;
    }

}
