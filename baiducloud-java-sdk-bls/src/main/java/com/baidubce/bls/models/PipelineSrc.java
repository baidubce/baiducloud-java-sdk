package com.baidubce.bls.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class PipelineSrc {
    /**
     * 源日志集所属日志组，不传或为空时服务端记为 `default`
     */
    private String project;

    /**
     * 源日志集名称。日志集必须存在且属于当前账号，否则创建失败
     */
    private String logStoreName;

    /**
     * 加工开始时间，UTC 时间，格式 `2006-01-02T15:04:05Z`。仅历史加工（`postMode=1`）必填，必须早于 `endTime`
     */
    private String startTime;

    /**
     * 加工结束时间，UTC 时间，格式 `2006-01-02T15:04:05Z`。仅历史加工（`postMode=1`）必填，必须晚于 `startTime` 且不晚于当前时间
     */
    private String endTime;

    /**
     * 源端不使用该字段，固定为空串
     */
    private String alias;

    /**
     * 源端不使用该字段，固定为空串
     */
    private String region;

    public PipelineSrc setProject(String project) {
        this.project = project;
        return this;
    }

    public String getProject() {
        return this.project;
    }

    public PipelineSrc setLogStoreName(String logStoreName) {
        this.logStoreName = logStoreName;
        return this;
    }

    public String getLogStoreName() {
        return this.logStoreName;
    }

    public PipelineSrc setStartTime(String startTime) {
        this.startTime = startTime;
        return this;
    }

    public String getStartTime() {
        return this.startTime;
    }

    public PipelineSrc setEndTime(String endTime) {
        this.endTime = endTime;
        return this;
    }

    public String getEndTime() {
        return this.endTime;
    }

    public PipelineSrc setAlias(String alias) {
        this.alias = alias;
        return this;
    }

    public String getAlias() {
        return this.alias;
    }

    public PipelineSrc setRegion(String region) {
        this.region = region;
        return this;
    }

    public String getRegion() {
        return this.region;
    }

    @Override
    public String toString() {
        return "PipelineSrc{" + "project=" + project + "\n" + "logStoreName=" + logStoreName + "\n" + "startTime=" + startTime + "\n" + "endTime=" + endTime + "\n" + "alias="
                + alias + "\n" + "region=" + region + "\n" + "}";
    }

}