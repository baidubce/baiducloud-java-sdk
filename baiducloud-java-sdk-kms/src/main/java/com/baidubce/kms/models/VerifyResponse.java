package com.baidubce.kms.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class VerifyResponse extends BaseBceResponse {

    /**
    * CMK ID。
    */
    private String keyId;

    /**
    * 实际使用的密钥版本。
    */
    private String keyVersion;

    /**
    * 签名是否有效。
    */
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

    @Override
    public String toString() {
        return "VerifyResponse{" + "keyId=" + keyId + "\n" + "keyVersion=" + keyVersion + "\n" + "signatureValid=" + signatureValid + "\n" + "}";
    }

}
