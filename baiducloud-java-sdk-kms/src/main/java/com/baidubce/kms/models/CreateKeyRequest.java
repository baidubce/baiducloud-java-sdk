package com.baidubce.kms.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class CreateKeyRequest extends BaseBceRequest {

    /**
     * 密钥类型。官网列出 {@code BAIDU_AES_256}、{@code AES_128}、{@code AES_256}、{@code SM1_128}、{@code SM4_128}、{@code RSA_1024}、{@code RSA_2048}、{@code RSA_4096}、{@code SM2_256}。
     */
    @JsonProperty("keySpec")
    private String keySpec;

    /**
     * 保护级别：{@code SOFTWARE} 或 {@code HSM}。
     */
    @JsonProperty("protectedBy")
    private String protectedBy;

    /**
     * 来源：{@code BAIDU_KMS} 或 {@code EXTERNAL}。
     */
    @JsonProperty("origin")
    private String origin;

    /**
     * 密钥描述。
     */
    @JsonProperty("description")
    private String description;

    /**
     * 密钥用途，CLI 默认发送 {@code ENCRYPT_DECRYPT}。
     */
    @JsonProperty("keyUsage")
    private String keyUsage;

    /**
     * 轮转周期，7–365 天。
     */
    @JsonProperty("rotateCycle")
    private Integer rotateCycle;

    public String getKeySpec() {
        return keySpec;
    }

    public CreateKeyRequest setKeySpec(String keySpec) {
        this.keySpec = keySpec;
        return this;
    }

    public String getProtectedBy() {
        return protectedBy;
    }

    public CreateKeyRequest setProtectedBy(String protectedBy) {
        this.protectedBy = protectedBy;
        return this;
    }

    public String getOrigin() {
        return origin;
    }

    public CreateKeyRequest setOrigin(String origin) {
        this.origin = origin;
        return this;
    }

    public String getDescription() {
        return description;
    }

    public CreateKeyRequest setDescription(String description) {
        this.description = description;
        return this;
    }

    public String getKeyUsage() {
        return keyUsage;
    }

    public CreateKeyRequest setKeyUsage(String keyUsage) {
        this.keyUsage = keyUsage;
        return this;
    }

    public Integer getRotateCycle() {
        return rotateCycle;
    }

    public CreateKeyRequest setRotateCycle(Integer rotateCycle) {
        this.rotateCycle = rotateCycle;
        return this;
    }
}
