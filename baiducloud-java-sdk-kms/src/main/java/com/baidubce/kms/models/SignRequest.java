package com.baidubce.kms.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class SignRequest extends BaseBceRequest {

    /**
     * 非对称 CMK ID。
     */
    @JsonProperty("keyId")
    private String keyId;

    /**
     * 签名算法；官网列出 {@code RSA_PKCS1_SHA_256}、{@code SM2DSA} 等。
     */
    @JsonProperty("algorithm")
    private String algorithm;

    /**
     * Base64 编码的消息原文或摘要。原文 Base64 编码后不超过 4096 字节；摘要 Base64 编码前须为 32 字节。
     */
    @JsonProperty("message")
    private String message;

    /**
     * 密钥版本；不传则使用当前版本。
     */
    @JsonProperty("keyVersion")
    private String keyVersion;

    /**
     * {@code RAW} 或 {@code DIGEST}；不传默认为 {@code RAW}。
     */
    @JsonProperty("messageType")
    private String messageType;

    public String getKeyId() {
        return keyId;
    }

    public SignRequest setKeyId(String keyId) {
        this.keyId = keyId;
        return this;
    }

    public String getAlgorithm() {
        return algorithm;
    }

    public SignRequest setAlgorithm(String algorithm) {
        this.algorithm = algorithm;
        return this;
    }

    public String getMessage() {
        return message;
    }

    public SignRequest setMessage(String message) {
        this.message = message;
        return this;
    }

    public String getKeyVersion() {
        return keyVersion;
    }

    public SignRequest setKeyVersion(String keyVersion) {
        this.keyVersion = keyVersion;
        return this;
    }

    public String getMessageType() {
        return messageType;
    }

    public SignRequest setMessageType(String messageType) {
        this.messageType = messageType;
        return this;
    }
}
