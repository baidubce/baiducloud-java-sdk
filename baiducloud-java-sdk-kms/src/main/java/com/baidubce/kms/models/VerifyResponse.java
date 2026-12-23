package com.baidubce.kms.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class VerifyResponse extends BaseBceResponse {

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
     * 签名是否有效。
     */
    @JsonProperty("signatureValid")
    private Boolean signatureValid;

    public String getKeyId() {
        return keyId;
    }

    public VerifyResponse setKeyId(String keyId) {
        this.keyId = keyId;
        return this;
    }

    public String getKeyVersion() {
        return keyVersion;
    }

    public VerifyResponse setKeyVersion(String keyVersion) {
        this.keyVersion = keyVersion;
        return this;
    }

    public Boolean getSignatureValid() {
        return signatureValid;
    }

    public VerifyResponse setSignatureValid(Boolean signatureValid) {
        this.signatureValid = signatureValid;
        return this;
    }
}
