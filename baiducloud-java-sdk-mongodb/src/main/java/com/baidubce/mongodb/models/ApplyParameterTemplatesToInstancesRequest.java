package com.baidubce.mongodb.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ApplyParameterTemplatesToInstancesRequest extends BaseBceRequest {

    /**
    * instanceId
    */
    @JsonIgnore
    private String instanceId;

    /**
    * 参数模板 ID。
    */
    private String templateId;

    /**
    * 执行方式。`atOnce`：立即执行；`duringMaintenance`：维护窗口执行。
    */
    private String executionMode;

    public String getInstanceId() {
        return instanceId;
    }

    public ApplyParameterTemplatesToInstancesRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }

    public String getTemplateId() {
        return templateId;
    }

    public ApplyParameterTemplatesToInstancesRequest setTemplateId(String templateId) {
        this.templateId = templateId;
        return this;
    }

    public String getExecutionMode() {
        return executionMode;
    }

    public ApplyParameterTemplatesToInstancesRequest setExecutionMode(String executionMode) {
        this.executionMode = executionMode;
        return this;
    }

}
