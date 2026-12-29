package com.baidubce.cce.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class SecurityGroup {
    /**
     * 用户指定的安全组，将被绑定到节点上
     */
    private String customSecurityGroups;

    /**
     * 是否绑定 CCE 默认安全组到节点上
     */
    private Boolean enableCCERequiredSecurityGroup;

    /**
     * 是否绑定 CCE 可选安全组到节点上
     */
    private Boolean enableCCEOptionalSecurityGroup;

    public SecurityGroup setCustomSecurityGroups(String customSecurityGroups) {
        this.customSecurityGroups = customSecurityGroups;
        return this;
    }

    public String getCustomSecurityGroups() {
        return this.customSecurityGroups;
    }

    public SecurityGroup setEnableCCERequiredSecurityGroup(Boolean enableCCERequiredSecurityGroup) {
        this.enableCCERequiredSecurityGroup = enableCCERequiredSecurityGroup;
        return this;
    }

    public Boolean getEnableCCERequiredSecurityGroup() {
        return this.enableCCERequiredSecurityGroup;
    }

    public SecurityGroup setEnableCCEOptionalSecurityGroup(Boolean enableCCEOptionalSecurityGroup) {
        this.enableCCEOptionalSecurityGroup = enableCCEOptionalSecurityGroup;
        return this;
    }

    public Boolean getEnableCCEOptionalSecurityGroup() {
        return this.enableCCEOptionalSecurityGroup;
    }

    @Override
    public String toString() {
        return "SecurityGroup{" + "customSecurityGroups=" + customSecurityGroups + "\n" + "enableCCERequiredSecurityGroup=" + enableCCERequiredSecurityGroup + "\n"
                + "enableCCEOptionalSecurityGroup=" + enableCCEOptionalSecurityGroup + "\n" + "}";
    }

}