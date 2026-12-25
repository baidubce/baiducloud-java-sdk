package com.baidubce.kms.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class EncryptedSm2Key {
    /**
     * 公钥 DER 编码，Base64
     */
    private String publicKeyDer;

    /**
     * 私钥经信封密钥 AES-128-ECB 加密后 Base64
     */
    private String encryptedPrivateKey;

    public EncryptedSm2Key setPublicKeyDer(String publicKeyDer) {
        this.publicKeyDer = publicKeyDer;
        return this;
    }

    public String getPublicKeyDer() {
        return this.publicKeyDer;
    }

    public EncryptedSm2Key setEncryptedPrivateKey(String encryptedPrivateKey) {
        this.encryptedPrivateKey = encryptedPrivateKey;
        return this;
    }

    public String getEncryptedPrivateKey() {
        return this.encryptedPrivateKey;
    }

    @Override
    public String toString() {
        return "EncryptedSm2Key{" + "publicKeyDer=" + publicKeyDer + "\n" + "encryptedPrivateKey=" + encryptedPrivateKey + "\n" + "}";
    }

}