package com.baidubce.bls.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class PipelineObject {
    /**
     * 日志组名称
     */
    private String project;

    /**
     * 日志集名称
     */
    private String logStoreName;

    /**
     * 加工开始时间，UTC 时间。本接口不使用
     */
    private String startTime;

    /**
     * 输出目标别名。本接口不使用
     */
    private String alias;

    /**
     * 地域。本接口不使用
     */
    private String region;

    /**
     * 目标日志集所属用户。与当前用户不同时，服务端用 `ak`、`sk` 校验权限
     */
    private String userId;

    /**
     * 访问目标日志集的 Access Key，仅跨用户目标需要
     */
    private String ak;

    /**
     * 访问目标日志集的 Secret Key，仅跨用户目标需要
     */
    private String sk;

    /**
     * 角色名称。本接口不使用
     */
    private String roleName;

    public PipelineObject setProject(String project) {
        this.project = project;
        return this;
    }

    public String getProject() {
        return this.project;
    }

    public PipelineObject setLogStoreName(String logStoreName) {
        this.logStoreName = logStoreName;
        return this;
    }

    public String getLogStoreName() {
        return this.logStoreName;
    }

    public PipelineObject setStartTime(String startTime) {
        this.startTime = startTime;
        return this;
    }

    public String getStartTime() {
        return this.startTime;
    }

    public PipelineObject setAlias(String alias) {
        this.alias = alias;
        return this;
    }

    public String getAlias() {
        return this.alias;
    }

    public PipelineObject setRegion(String region) {
        this.region = region;
        return this;
    }

    public String getRegion() {
        return this.region;
    }

    public PipelineObject setUserId(String userId) {
        this.userId = userId;
        return this;
    }

    public String getUserId() {
        return this.userId;
    }

    public PipelineObject setAk(String ak) {
        this.ak = ak;
        return this;
    }

    public String getAk() {
        return this.ak;
    }

    public PipelineObject setSk(String sk) {
        this.sk = sk;
        return this;
    }

    public String getSk() {
        return this.sk;
    }

    public PipelineObject setRoleName(String roleName) {
        this.roleName = roleName;
        return this;
    }

    public String getRoleName() {
        return this.roleName;
    }

    @Override
    public String toString() {
        return "PipelineObject{" + "project=" + project + "\n" + "logStoreName=" + logStoreName + "\n" + "startTime=" + startTime + "\n" + "alias=" + alias + "\n" + "region="
                + region + "\n" + "userId=" + userId + "\n" + "ak=" + ak + "\n" + "sk=" + sk + "\n" + "roleName=" + roleName + "\n" + "}";
    }

}