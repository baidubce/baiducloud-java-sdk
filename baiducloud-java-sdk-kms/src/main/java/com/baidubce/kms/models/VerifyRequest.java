package com.baidubce.kms.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class VerifyRequest extends BaseBceRequest {

    /**
    * 非对称 CMK ID。
    */
    private String keyId;

    /**
    * 验签算法；官网列出 `RSA_PKCS1_SHA_256`、`SM2DSA` 等。
    */
    private String algorithm;

    /**
    * Base64 编码签名值。官网参数表使用 `signature`，但请求示例写成 `signatureValue`；本版本 CLI schema 使用 `signature`。
    */
    private String signature;

    /**
    * Base64 编码的消息原文或摘要；长度规则同 `Sign`。
    */
    private String message;

    /**
    * 密钥版本；不传则使用当前版本。
    */
    private String keyVersion;

    /**
    * `RAW` 或 `DIGEST`；不传默认为 `RAW`。
    */
    private String messageType;

    public String getKeyId() {
        return keyId;
    }

    public VerifyRequest setKeyId(String keyId) {
        this.keyId = keyId;
        return this;
    }

    public String getAlgorithm() {
        return algorithm;
    }

    public VerifyRequest setAlgorithm(String algorithm) {
        this.algorithm = algorithm;
        return this;
    }

    public String getSignature() {
        return signature;
    }

    public VerifyRequest setSignature(String signature) {
        this.signature = signature;
        return this;
    }

    public String getMessage() {
        return message;
    }

    public VerifyRequest setMessage(String message) {
        this.message = message;
        return this;
    }

    public String getKeyVersion() {
        return keyVersion;
    }

    public VerifyRequest setKeyVersion(String keyVersion) {
        this.keyVersion = keyVersion;
        return this;
    }

    public String getMessageType() {
        return messageType;
    }

    public VerifyRequest setMessageType(String messageType) {
        this.messageType = messageType;
        return this;
    }

}
