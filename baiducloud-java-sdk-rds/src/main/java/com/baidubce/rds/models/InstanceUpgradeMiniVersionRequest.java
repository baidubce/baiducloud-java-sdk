package com.baidubce.rds.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class InstanceUpgradeMiniVersionRequest extends BaseBceRequest {

    /**
    * instanceId
    */
    @JsonIgnore
    private String instanceId;

    /**
    * 要升级的目标小版本。此值可通过查询当前实例支持升级的小版本列表拿到
    */
    private String targetMinorVersion;

    /**
    * 小版本升级的切换时间，支持immediate和timewindow，默认为immediate。immediate表示立即切换 timewindow表示时间窗口切换
    */
    private String effectiveTime;

    public String getInstanceId() {
        return instanceId;
    }

    public InstanceUpgradeMiniVersionRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }

    public String getTargetMinorVersion() {
        return targetMinorVersion;
    }

    public InstanceUpgradeMiniVersionRequest setTargetMinorVersion(String targetMinorVersion) {
        this.targetMinorVersion = targetMinorVersion;
        return this;
    }

    public String getEffectiveTime() {
        return effectiveTime;
    }

    public InstanceUpgradeMiniVersionRequest setEffectiveTime(String effectiveTime) {
        this.effectiveTime = effectiveTime;
        return this;
    }

}
