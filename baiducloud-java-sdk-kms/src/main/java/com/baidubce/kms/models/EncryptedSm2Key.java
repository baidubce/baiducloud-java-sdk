package com.baidubce.kms.models;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/** 加密后的 SM2 密钥材料。 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class EncryptedSm2Key {

    /**
     * 公钥 DER 编码，Base64 编码。
     */
    @JsonProperty("publicKeyDer")
    private String publicKeyDer;

    /**
     * 私钥的信封密钥加密结果，Base64 编码。
     */
    @JsonProperty("encryptedPrivateKey")
    private String encryptedPrivateKey;

    public String getPublicKeyDer() {
        return publicKeyDer;
    }

    public EncryptedSm2Key setPublicKeyDer(String publicKeyDer) {
        this.publicKeyDer = publicKeyDer;
        return this;
    }

    public String getEncryptedPrivateKey() {
        return encryptedPrivateKey;
    }

    public EncryptedSm2Key setEncryptedPrivateKey(String encryptedPrivateKey) {
        this.encryptedPrivateKey = encryptedPrivateKey;
        return this;
    }
}
