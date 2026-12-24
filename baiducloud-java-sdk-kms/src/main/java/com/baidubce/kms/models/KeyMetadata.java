package com.baidubce.kms.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class KeyMetadata {
    /**
     * 密钥 ID
     */
    private String keyId;

    /**
     * 创建时间
     */
    private String creationDate;

    /**
     * 密钥状态
     */
    private String keyState;

    /**
     * 密钥描述
     */
    private String description;

    /**
     * 区域
     */
    private String region;

    /**
     * 密钥来源
     */
    private String origin;

    /**
     * 密钥类型
     */
    private String keySpec;

    /**
     * 密钥用途
     */
    private String keyUsage;

    /**
     * 保护级别
     */
    private String protectedBy;

    public KeyMetadata setKeyId(String keyId) {
        this.keyId = keyId;
        return this;
    }

    public String getKeyId() {
        return this.keyId;
    }

    public KeyMetadata setCreationDate(String creationDate) {
        this.creationDate = creationDate;
        return this;
    }

    public String getCreationDate() {
        return this.creationDate;
    }

    public KeyMetadata setKeyState(String keyState) {
        this.keyState = keyState;
        return this;
    }

    public String getKeyState() {
        return this.keyState;
    }

    public KeyMetadata setDescription(String description) {
        this.description = description;
        return this;
    }

    public String getDescription() {
        return this.description;
    }

    public KeyMetadata setRegion(String region) {
        this.region = region;
        return this;
    }

    public String getRegion() {
        return this.region;
    }

    public KeyMetadata setOrigin(String origin) {
        this.origin = origin;
        return this;
    }

    public String getOrigin() {
        return this.origin;
    }

    public KeyMetadata setKeySpec(String keySpec) {
        this.keySpec = keySpec;
        return this;
    }

    public String getKeySpec() {
        return this.keySpec;
    }

    public KeyMetadata setKeyUsage(String keyUsage) {
        this.keyUsage = keyUsage;
        return this;
    }

    public String getKeyUsage() {
        return this.keyUsage;
    }

    public KeyMetadata setProtectedBy(String protectedBy) {
        this.protectedBy = protectedBy;
        return this;
    }

    public String getProtectedBy() {
        return this.protectedBy;
    }

    @Override
    public String toString() {
        return "KeyMetadata{" + "keyId=" + keyId + "\n" + "creationDate=" + creationDate + "\n" + "keyState=" + keyState + "\n" + "description=" + description + "\n" + "region="
                + region + "\n" + "origin=" + origin + "\n" + "keySpec=" + keySpec + "\n" + "keyUsage=" + keyUsage + "\n" + "protectedBy=" + protectedBy + "\n" + "}";
    }

}