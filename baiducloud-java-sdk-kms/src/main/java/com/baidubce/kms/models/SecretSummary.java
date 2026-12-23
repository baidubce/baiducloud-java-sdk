package com.baidubce.kms.models;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/** 凭据列表中的一条记录。 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class SecretSummary {

    /**
     * 凭据 ID。
     */
    @JsonProperty("SecretId")
    private String secretId;

    /**
     * 凭据名称。
     */
    @JsonProperty("SecretName")
    private String secretName;

    /**
     * 凭据版本。
     */
    @JsonProperty("SecretVersion")
    private String secretVersion;

    /**
     * 凭据类型：{@code Generic}、{@code BCC}、{@code RDS}。
     */
    @JsonProperty("SecretType")
    private String secretType;

    /**
     * 凭据状态：{@code Enabled}、{@code Disabled}、{@code PendingDeletion}。
     */
    @JsonProperty("SecretStatus")
    private String secretStatus;

    /**
     * 计划删除时间。
     */
    @JsonProperty("ScheduleDeleteTime")
    private String scheduleDeleteTime;

    /**
     * 最近一次轮转时间，未轮转时与创建时间一致。
     */
    @JsonProperty("UpdateTime")
    private String updateTime;

    /**
     * 下次轮转时间；官网说明未轮转时与创建时间一致。
     */
    @JsonProperty("NextRotateTime")
    private String nextRotateTime;

    /**
     * 是否开启轮转。
     */
    @JsonProperty("RotateEnabled")
    private Boolean rotateEnabled;

    /**
     * 轮转周期；官网列出 7–365，关闭时的示例值为 {@code 0}。
     */
    @JsonProperty("RotateInterval")
    private Integer rotateInterval;

    public String getSecretId() {
        return secretId;
    }

    public SecretSummary setSecretId(String secretId) {
        this.secretId = secretId;
        return this;
    }

    public String getSecretName() {
        return secretName;
    }

    public SecretSummary setSecretName(String secretName) {
        this.secretName = secretName;
        return this;
    }

    public String getSecretVersion() {
        return secretVersion;
    }

    public SecretSummary setSecretVersion(String secretVersion) {
        this.secretVersion = secretVersion;
        return this;
    }

    public String getSecretType() {
        return secretType;
    }

    public SecretSummary setSecretType(String secretType) {
        this.secretType = secretType;
        return this;
    }

    public String getSecretStatus() {
        return secretStatus;
    }

    public SecretSummary setSecretStatus(String secretStatus) {
        this.secretStatus = secretStatus;
        return this;
    }

    public String getScheduleDeleteTime() {
        return scheduleDeleteTime;
    }

    public SecretSummary setScheduleDeleteTime(String scheduleDeleteTime) {
        this.scheduleDeleteTime = scheduleDeleteTime;
        return this;
    }

    public String getUpdateTime() {
        return updateTime;
    }

    public SecretSummary setUpdateTime(String updateTime) {
        this.updateTime = updateTime;
        return this;
    }

    public String getNextRotateTime() {
        return nextRotateTime;
    }

    public SecretSummary setNextRotateTime(String nextRotateTime) {
        this.nextRotateTime = nextRotateTime;
        return this;
    }

    public Boolean getRotateEnabled() {
        return rotateEnabled;
    }

    public SecretSummary setRotateEnabled(Boolean rotateEnabled) {
        this.rotateEnabled = rotateEnabled;
        return this;
    }

    public Integer getRotateInterval() {
        return rotateInterval;
    }

    public SecretSummary setRotateInterval(Integer rotateInterval) {
        this.rotateInterval = rotateInterval;
        return this;
    }
}
