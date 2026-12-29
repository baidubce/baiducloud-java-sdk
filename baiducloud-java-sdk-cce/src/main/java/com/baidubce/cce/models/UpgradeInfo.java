package com.baidubce.cce.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class UpgradeInfo {
    /**
     * 组件是否允许升级
     */
    private String allowUpgrade;

    /**
     * 如果允许升级，其目标升级版本
     */
    private String nextVersion;

    /**
     * 如果不允许升级，该字段为原因
     */
    private String message;

    public UpgradeInfo setAllowUpgrade(String allowUpgrade) {
        this.allowUpgrade = allowUpgrade;
        return this;
    }

    public String getAllowUpgrade() {
        return this.allowUpgrade;
    }

    public UpgradeInfo setNextVersion(String nextVersion) {
        this.nextVersion = nextVersion;
        return this;
    }

    public String getNextVersion() {
        return this.nextVersion;
    }

    public UpgradeInfo setMessage(String message) {
        this.message = message;
        return this;
    }

    public String getMessage() {
        return this.message;
    }

    @Override
    public String toString() {
        return "UpgradeInfo{" + "allowUpgrade=" + allowUpgrade + "\n" + "nextVersion=" + nextVersion + "\n" + "message=" + message + "\n" + "}";
    }

}