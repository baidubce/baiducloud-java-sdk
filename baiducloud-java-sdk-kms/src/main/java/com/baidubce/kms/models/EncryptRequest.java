package com.baidubce.kms.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class EncryptRequest extends BaseBceRequest {

    /**
     * CMK ID。
     */
    @JsonProperty("keyId")
    private String keyId;

    /**
     * 待加密明文。
     */
    @JsonProperty("plaintext")
    private String plaintext;

    /**
     * {@code CBC} 或 {@code GCM}；不传时官网称默认为 {@code CBC}。
     */
    @JsonProperty("algorithmMode")
    private String algorithmMode;

    public String getKeyId() {
        return keyId;
    }

    public EncryptRequest setKeyId(String keyId) {
        this.keyId = keyId;
        return this;
    }

    public String getPlaintext() {
        return plaintext;
    }

    public EncryptRequest setPlaintext(String plaintext) {
        this.plaintext = plaintext;
        return this;
    }

    public String getAlgorithmMode() {
        return algorithmMode;
    }

    public EncryptRequest setAlgorithmMode(String algorithmMode) {
        this.algorithmMode = algorithmMode;
        return this;
    }
}
