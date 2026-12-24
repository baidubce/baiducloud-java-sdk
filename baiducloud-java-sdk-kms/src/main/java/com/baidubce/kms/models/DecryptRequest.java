package com.baidubce.kms.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DecryptRequest extends BaseBceRequest {

    /**
    * CMK ID。
    */
    private String keyId;

    /**
    * Base64 编码密文。
    */
    private String ciphertext;

    /**
    * `CBC` 或 `GCM`；不传时官网称默认为 `CBC`。
    */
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
