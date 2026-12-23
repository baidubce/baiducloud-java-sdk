package com.baidubce.kms.models;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/** 加密后的 RSA 密钥材料。 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class EncryptedRsaKey {

    /**
     * 公钥 DER 编码，Base64 编码。
     */
    @JsonProperty("publicKeyDer")
    private String publicKeyDer;

    /**
     * RSA 私钥 D 分量的信封密钥加密结果，Base64 编码。
     */
    @JsonProperty("encryptedD")
    private String encryptedD;

    /**
     * RSA 私钥 P 分量的信封密钥加密结果，Base64 编码。
     */
    @JsonProperty("encryptedP")
    private String encryptedP;

    /**
     * RSA 私钥 Q 分量的信封密钥加密结果，Base64 编码。
     */
    @JsonProperty("encryptedQ")
    private String encryptedQ;

    /**
     * RSA 私钥 Dp 分量的信封密钥加密结果，Base64 编码。
     */
    @JsonProperty("encryptedDp")
    private String encryptedDp;

    /**
     * RSA 私钥 Dq 分量的信封密钥加密结果，Base64 编码。
     */
    @JsonProperty("encryptedDq")
    private String encryptedDq;

    /**
     * RSA 私钥 Qinv 分量的信封密钥加密结果，Base64 编码。
     */
    @JsonProperty("encryptedQinv")
    private String encryptedQinv;

    public String getPublicKeyDer() {
        return publicKeyDer;
    }

    public EncryptedRsaKey setPublicKeyDer(String publicKeyDer) {
        this.publicKeyDer = publicKeyDer;
        return this;
    }

    public String getEncryptedD() {
        return encryptedD;
    }

    public EncryptedRsaKey setEncryptedD(String encryptedD) {
        this.encryptedD = encryptedD;
        return this;
    }

    public String getEncryptedP() {
        return encryptedP;
    }

    public EncryptedRsaKey setEncryptedP(String encryptedP) {
        this.encryptedP = encryptedP;
        return this;
    }

    public String getEncryptedQ() {
        return encryptedQ;
    }

    public EncryptedRsaKey setEncryptedQ(String encryptedQ) {
        this.encryptedQ = encryptedQ;
        return this;
    }

    public String getEncryptedDp() {
        return encryptedDp;
    }

    public EncryptedRsaKey setEncryptedDp(String encryptedDp) {
        this.encryptedDp = encryptedDp;
        return this;
    }

    public String getEncryptedDq() {
        return encryptedDq;
    }

    public EncryptedRsaKey setEncryptedDq(String encryptedDq) {
        this.encryptedDq = encryptedDq;
        return this;
    }

    public String getEncryptedQinv() {
        return encryptedQinv;
    }

    public EncryptedRsaKey setEncryptedQinv(String encryptedQinv) {
        this.encryptedQinv = encryptedQinv;
        return this;
    }
}
