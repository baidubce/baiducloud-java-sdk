package com.baidubce.kms.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class EncryptedRsaKey {
    /**
     * 公钥 DER 编码，Base64
     */
    private String publicKeyDer;

    /**
     * D 分量经信封密钥 AES-128-ECB 加密后 Base64
     */
    private String encryptedD;

    /**
     * P 分量，加密方式同上
     */
    private String encryptedP;

    /**
     * Q 分量，加密方式同上
     */
    private String encryptedQ;

    /**
     * Dp 分量，加密方式同上
     */
    private String encryptedDp;

    /**
     * Dq 分量，加密方式同上
     */
    private String encryptedDq;

    /**
     * Qinv 分量，加密方式同上
     */
    private String encryptedQinv;

    public EncryptedRsaKey setPublicKeyDer(String publicKeyDer) {
        this.publicKeyDer = publicKeyDer;
        return this;
    }

    public String getPublicKeyDer() {
        return this.publicKeyDer;
    }

    public EncryptedRsaKey setEncryptedD(String encryptedD) {
        this.encryptedD = encryptedD;
        return this;
    }

    public String getEncryptedD() {
        return this.encryptedD;
    }

    public EncryptedRsaKey setEncryptedP(String encryptedP) {
        this.encryptedP = encryptedP;
        return this;
    }

    public String getEncryptedP() {
        return this.encryptedP;
    }

    public EncryptedRsaKey setEncryptedQ(String encryptedQ) {
        this.encryptedQ = encryptedQ;
        return this;
    }

    public String getEncryptedQ() {
        return this.encryptedQ;
    }

    public EncryptedRsaKey setEncryptedDp(String encryptedDp) {
        this.encryptedDp = encryptedDp;
        return this;
    }

    public String getEncryptedDp() {
        return this.encryptedDp;
    }

    public EncryptedRsaKey setEncryptedDq(String encryptedDq) {
        this.encryptedDq = encryptedDq;
        return this;
    }

    public String getEncryptedDq() {
        return this.encryptedDq;
    }

    public EncryptedRsaKey setEncryptedQinv(String encryptedQinv) {
        this.encryptedQinv = encryptedQinv;
        return this;
    }

    public String getEncryptedQinv() {
        return this.encryptedQinv;
    }

    @Override
    public String toString() {
        return "EncryptedRsaKey{" + "publicKeyDer=" + publicKeyDer + "\n" + "encryptedD=" + encryptedD + "\n" + "encryptedP=" + encryptedP + "\n" + "encryptedQ=" + encryptedQ
                + "\n" + "encryptedDp=" + encryptedDp + "\n" + "encryptedDq=" + encryptedDq + "\n" + "encryptedQinv=" + encryptedQinv + "\n" + "}";
    }

}