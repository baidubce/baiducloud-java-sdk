package com.baidubce.cce.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class InstallInfo {
    /**
     * 组件是否允许安装
     */
    private String allowInstall;

    /**
     * 如果不允许安装，该字段为原因
     */
    private String message;

    public InstallInfo setAllowInstall(String allowInstall) {
        this.allowInstall = allowInstall;
        return this;
    }

    public String getAllowInstall() {
        return this.allowInstall;
    }

    public InstallInfo setMessage(String message) {
        this.message = message;
        return this;
    }

    public String getMessage() {
        return this.message;
    }

    @Override
    public String toString() {
        return "InstallInfo{" + "allowInstall=" + allowInstall + "\n" + "message=" + message + "\n" + "}";
    }

}