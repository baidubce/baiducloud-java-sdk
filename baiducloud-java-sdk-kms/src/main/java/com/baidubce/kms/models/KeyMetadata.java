package com.baidubce.kms.models;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class KeyMetadata {

    /**
     * 密钥 ID
     */
    @JsonProperty("keyId")
    private String keyId;

    /**
     * 创建时间
     */
    @JsonProperty("creationDate")
    private String creationDate;

    /**
     * 密钥状态
     */
    @JsonProperty("keyState")
    private String keyState;

    /**
     * 密钥描述
     */
    @JsonProperty("description")
    private String description;

    /**
     * 区域
     */
    @JsonProperty("region")
    private String region;

    /**
     * 密钥来源
     */
    @JsonProperty("origin")
    private String origin;

    /**
     * 密钥类型
     */
    @JsonProperty("keySpec")
    private String keySpec;

    /**
     * 密钥用途
     */
    @JsonProperty("keyUsage")
    private String keyUsage;

    /**
     * 保护级别
     */
    @JsonProperty("protectedBy")
    private String protectedBy;

    /**
     * 计划删除时间。
     */
    @JsonProperty("deletionDate")
    private String deletionDate;

    /**
     * 轮转周期，单位为天。
     */
    @JsonProperty("rotateCycle")
    private Integer rotateCycle;

    /**
     * 下次轮转时间。
     */
    @JsonProperty("nextRotateTime")
    private String nextRotateTime;

    public String getKeyId() {
        return keyId;
    }

    public KeyMetadata setKeyId(String keyId) {
        this.keyId = keyId;
        return this;
    }

    public String getCreationDate() {
        return creationDate;
    }

    public KeyMetadata setCreationDate(String creationDate) {
        this.creationDate = creationDate;
        return this;
    }

    public String getKeyState() {
        return keyState;
    }

    public KeyMetadata setKeyState(String keyState) {
        this.keyState = keyState;
        return this;
    }

    public String getDescription() {
        return description;
    }

    public KeyMetadata setDescription(String description) {
        this.description = description;
        return this;
    }

    public String getRegion() {
        return region;
    }

    public KeyMetadata setRegion(String region) {
        this.region = region;
        return this;
    }

    public String getOrigin() {
        return origin;
    }

    public KeyMetadata setOrigin(String origin) {
        this.origin = origin;
        return this;
    }

    public String getKeySpec() {
        return keySpec;
    }

    public KeyMetadata setKeySpec(String keySpec) {
        this.keySpec = keySpec;
        return this;
    }

    public String getKeyUsage() {
        return keyUsage;
    }

    public KeyMetadata setKeyUsage(String keyUsage) {
        this.keyUsage = keyUsage;
        return this;
    }

    public String getProtectedBy() {
        return protectedBy;
    }

    public KeyMetadata setProtectedBy(String protectedBy) {
        this.protectedBy = protectedBy;
        return this;
    }

    public String getDeletionDate() {
        return deletionDate;
    }

    public KeyMetadata setDeletionDate(String deletionDate) {
        this.deletionDate = deletionDate;
        return this;
    }

    public Integer getRotateCycle() {
        return rotateCycle;
    }

    public KeyMetadata setRotateCycle(Integer rotateCycle) {
        this.rotateCycle = rotateCycle;
        return this;
    }

    public String getNextRotateTime() {
        return nextRotateTime;
    }

    public KeyMetadata setNextRotateTime(String nextRotateTime) {
        this.nextRotateTime = nextRotateTime;
        return this;
    }
}
