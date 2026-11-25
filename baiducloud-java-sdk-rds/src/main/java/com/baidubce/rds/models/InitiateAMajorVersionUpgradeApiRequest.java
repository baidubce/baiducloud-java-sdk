package com.baidubce.rds.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class InitiateAMajorVersionUpgradeApiRequest extends BaseBceRequest {

    /**
    * instanceId
    */
    @JsonIgnore
    private String instanceId;

    /**
    * 目标大版本
    */
    private String targetMajorVersion;

    /**
    * 任务类型， immediate - 立即升级 timewindow - 时间窗口
    */
    private String effectiveTime;

    public String getInstanceId() {
        return instanceId;
    }

    public InitiateAMajorVersionUpgradeApiRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }

    public String getTargetMajorVersion() {
        return targetMajorVersion;
    }

    public InitiateAMajorVersionUpgradeApiRequest setTargetMajorVersion(String targetMajorVersion) {
        this.targetMajorVersion = targetMajorVersion;
        return this;
    }

    public String getEffectiveTime() {
        return effectiveTime;
    }

    public InitiateAMajorVersionUpgradeApiRequest setEffectiveTime(String effectiveTime) {
        this.effectiveTime = effectiveTime;
        return this;
    }

}
