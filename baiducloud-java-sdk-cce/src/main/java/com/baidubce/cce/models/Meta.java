package com.baidubce.cce.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class Meta {
    /**
     * 组件名称
     */
    private String name;

    /**
     * 组件类型。包括CloudNativeAI、Networking、HybridSchedule、Image、Storage、Observability
     */
    private String type;

    /**
     * 组件的最新版本
     */
    private String latestVersion;

    /**
     * 组件简介
     */
    private String shortIntroduction;

    /**
     * 组件默认部署参数
     */
    private String defaultParams;

    /**
     * installInfo
     */
    private InstallInfo installInfo;

    public Meta setName(String name) {
        this.name = name;
        return this;
    }

    public String getName() {
        return this.name;
    }

    public Meta setType(String type) {
        this.type = type;
        return this;
    }

    public String getType() {
        return this.type;
    }

    public Meta setLatestVersion(String latestVersion) {
        this.latestVersion = latestVersion;
        return this;
    }

    public String getLatestVersion() {
        return this.latestVersion;
    }

    public Meta setShortIntroduction(String shortIntroduction) {
        this.shortIntroduction = shortIntroduction;
        return this;
    }

    public String getShortIntroduction() {
        return this.shortIntroduction;
    }

    public Meta setDefaultParams(String defaultParams) {
        this.defaultParams = defaultParams;
        return this;
    }

    public String getDefaultParams() {
        return this.defaultParams;
    }

    public Meta setInstallInfo(InstallInfo installInfo) {
        this.installInfo = installInfo;
        return this;
    }

    public InstallInfo getInstallInfo() {
        return this.installInfo;
    }

    @Override
    public String toString() {
        return "Meta{" + "name=" + name + "\n" + "type=" + type + "\n" + "latestVersion=" + latestVersion + "\n" + "shortIntroduction=" + shortIntroduction + "\n"
                + "defaultParams=" + defaultParams + "\n" + "installInfo=" + installInfo + "\n" + "}";
    }

}