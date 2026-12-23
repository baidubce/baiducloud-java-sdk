package com.baidubce.kms.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DecryptResponse extends BaseBceResponse {

    /**
     * CMK ID。
     */
    @JsonProperty("keyId")
    private String keyId;

    /**
     * 解密后的明文。
     */
    @JsonProperty("plaintext")
    private String plaintext;

    public String getKeyId() {
        return keyId;
    }

    public DecryptResponse setKeyId(String keyId) {
        this.keyId = keyId;
        return this;
    }

    public String getPlaintext() {
        return plaintext;
    }

    public DecryptResponse setPlaintext(String plaintext) {
        this.plaintext = plaintext;
        return this;
    }
}
