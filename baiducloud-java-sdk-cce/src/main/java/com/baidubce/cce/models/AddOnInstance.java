package com.baidubce.cce.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class AddOnInstance {
    /**
     * 组件名称
     */
    private String name;

    /**
     * 已安装组件的版本
     */
    private String installedVersion;

    /**
     * 组件的部署参数
     */
    private String params;

    /**
     * status
     */
    private AddonInstanceStatus status;

    /**
     * uninstallInfo
     */
    private UninstallInfo uninstallInfo;

    /**
     * upgradeInfo
     */
    private UpgradeInfo upgradeInfo;

    /**
     * updateInfo
     */
    private UpdateInfo updateInfo;

    public AddOnInstance setName(String name) {
        this.name = name;
        return this;
    }

    public String getName() {
        return this.name;
    }

    public AddOnInstance setInstalledVersion(String installedVersion) {
        this.installedVersion = installedVersion;
        return this;
    }

    public String getInstalledVersion() {
        return this.installedVersion;
    }

    public AddOnInstance setParams(String params) {
        this.params = params;
        return this;
    }

    public String getParams() {
        return this.params;
    }

    public AddOnInstance setStatus(AddonInstanceStatus status) {
        this.status = status;
        return this;
    }

    public AddonInstanceStatus getStatus() {
        return this.status;
    }

    public AddOnInstance setUninstallInfo(UninstallInfo uninstallInfo) {
        this.uninstallInfo = uninstallInfo;
        return this;
    }

    public UninstallInfo getUninstallInfo() {
        return this.uninstallInfo;
    }

    public AddOnInstance setUpgradeInfo(UpgradeInfo upgradeInfo) {
        this.upgradeInfo = upgradeInfo;
        return this;
    }

    public UpgradeInfo getUpgradeInfo() {
        return this.upgradeInfo;
    }

    public AddOnInstance setUpdateInfo(UpdateInfo updateInfo) {
        this.updateInfo = updateInfo;
        return this;
    }

    public UpdateInfo getUpdateInfo() {
        return this.updateInfo;
    }

    @Override
    public String toString() {
        return "AddOnInstance{" + "name=" + name + "\n" + "installedVersion=" + installedVersion + "\n" + "params=" + params + "\n" + "status=" + status + "\n" + "uninstallInfo="
                + uninstallInfo + "\n" + "upgradeInfo=" + upgradeInfo + "\n" + "updateInfo=" + updateInfo + "\n" + "}";
    }

}