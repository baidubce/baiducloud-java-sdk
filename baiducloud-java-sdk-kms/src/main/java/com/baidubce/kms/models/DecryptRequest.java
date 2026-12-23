package com.baidubce.kms.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DecryptRequest extends BaseBceRequest {

    /**
     * CMK ID。
     */
    @JsonProperty("keyId")
    private String keyId;

    /**
     * Base64 编码密文。
     */
    @JsonProperty("ciphertext")
    private String ciphertext;

    /**
     * {@code CBC} 或 {@code GCM}；不传时官网称默认为 {@code CBC}。
     */
    @JsonProperty("algorithmMode")
    private String algorithmMode;

    public String getKeyId() {
        return keyId;
    }

    public DecryptRequest setKeyId(String keyId) {
        this.keyId = keyId;
        return this;
    }

    public String getCiphertext() {
        return ciphertext;
    }

    public DecryptRequest setCiphertext(String ciphertext) {
        this.ciphertext = ciphertext;
        return this;
    }

    public String getAlgorithmMode() {
        return algorithmMode;
    }

    public DecryptRequest setAlgorithmMode(String algorithmMode) {
        this.algorithmMode = algorithmMode;
        return this;
    }
}
