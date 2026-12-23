package com.baidubce.kms.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class SignResponse extends BaseBceResponse {

    /**
     * CMK ID。
     */
    @JsonProperty("keyId")
    private String keyId;

    /**
     * 实际使用的密钥版本。
     */
    @JsonProperty("keyVersion")
    private String keyVersion;

    /**
     * Base64 编码签名值。
     */
    @JsonProperty("signature")
    private String signature;

    public String getKeyId() {
        return keyId;
    }

    public SignResponse setKeyId(String keyId) {
        this.keyId = keyId;
        return this;
    }

    public String getKeyVersion() {
        return keyVersion;
    }

    public SignResponse setKeyVersion(String keyVersion) {
        this.keyVersion = keyVersion;
        return this;
    }

    public String getSignature() {
        return signature;
    }

    public SignResponse setSignature(String signature) {
        this.signature = signature;
        return this;
    }
}
