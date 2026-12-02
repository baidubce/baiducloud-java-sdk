package com.baidubce.bls.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class PipelineDest {
    /**
     * 目的端别名，供 `output` 函数指定输出目标
     */
    private String alias;

    /**
     * 目的日志集所属日志组，不传或为空时服务端记为 `default`
     */
    private String project;

    /**
     * 目的日志集名称。日志集必须存在，否则创建失败
     */
    private String logStoreName;

    /**
     * 目的端所在地域。不传时使用当前地域。跨地域时服务端按该地域查询日志集
     */
    private String region;

    /**
     * 目的端所属账号 ID。不传时使用当前账号。跨账号投递时必填
     */
    private String userId;

    /**
     * 跨账号投递时的 Access Key。响应中会脱敏，只保留首 4 位和尾 4 位
     */
    private String ak;

    /**
     * 跨账号投递时的 Secret Key。响应中会脱敏，只保留首 4 位和尾 4 位
     */
    private String sk;

    /**
     * 跨账号投递时使用的角色名
     */
    private String roleName;

    /**
     * 目的端不使用该字段，固定为空串
     */
    private String startTime;

    /**
     * 目的端不使用该字段，固定为空串
     */
    private String endTime;

    public PipelineDest setAlias(String alias) {
        this.alias = alias;
        return this;
    }

    public String getAlias() {
        return this.alias;
    }

    public PipelineDest setProject(String project) {
        this.project = project;
        return this;
    }

    public String getProject() {
        return this.project;
    }

    public PipelineDest setLogStoreName(String logStoreName) {
        this.logStoreName = logStoreName;
        return this;
    }

    public String getLogStoreName() {
        return this.logStoreName;
    }

    public PipelineDest setRegion(String region) {
        this.region = region;
        return this;
    }

    public String getRegion() {
        return this.region;
    }

    public PipelineDest setUserId(String userId) {
        this.userId = userId;
        return this;
    }

    public String getUserId() {
        return this.userId;
    }

    public PipelineDest setAk(String ak) {
        this.ak = ak;
        return this;
    }

    public String getAk() {
        return this.ak;
    }

    public PipelineDest setSk(String sk) {
        this.sk = sk;
        return this;
    }

    public String getSk() {
        return this.sk;
    }

    public PipelineDest setRoleName(String roleName) {
        this.roleName = roleName;
        return this;
    }

    public String getRoleName() {
        return this.roleName;
    }

    public PipelineDest setStartTime(String startTime) {
        this.startTime = startTime;
        return this;
    }

    public String getStartTime() {
        return this.startTime;
    }

    public PipelineDest setEndTime(String endTime) {
        this.endTime = endTime;
        return this;
    }

    public String getEndTime() {
        return this.endTime;
    }

    @Override
    public String toString() {
        return "PipelineDest{" + "alias=" + alias + "\n" + "project=" + project + "\n" + "logStoreName=" + logStoreName + "\n" + "region=" + region + "\n" + "userId=" + userId
                + "\n" + "ak=" + ak + "\n" + "sk=" + sk + "\n" + "roleName=" + roleName + "\n" + "startTime=" + startTime + "\n" + "endTime=" + endTime + "\n" + "}";
    }

}