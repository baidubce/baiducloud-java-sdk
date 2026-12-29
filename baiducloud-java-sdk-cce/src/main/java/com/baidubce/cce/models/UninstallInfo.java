package com.baidubce.cce.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class UninstallInfo {
    /**
     * 组件是否允许卸载
     */
    private String allowUninstall;

    /**
     * 如果不允许卸载，该字段为原因
     */
    private String message;

    public UninstallInfo setAllowUninstall(String allowUninstall) {
        this.allowUninstall = allowUninstall;
        return this;
    }

    public String getAllowUninstall() {
        return this.allowUninstall;
    }

    public UninstallInfo setMessage(String message) {
        this.message = message;
        return this;
    }

    public String getMessage() {
        return this.message;
    }

    @Override
    public String toString() {
        return "UninstallInfo{" + "allowUninstall=" + allowUninstall + "\n" + "message=" + message + "\n" + "}";
    }

}