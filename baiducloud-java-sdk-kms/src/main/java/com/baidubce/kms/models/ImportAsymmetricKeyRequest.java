package com.baidubce.kms.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ImportAsymmetricKeyRequest extends BaseBceRequest {

    /**
    * CMK ID。
    */
    private String keyId;

    /**
    * 导入令牌。
    */
    private String importToken;

    /**
    * 包装密钥加密后的信封密钥密文，Base64 编码。
    */
    private String encryptedKeyEncryptionKey;

    /**
    * 非对称密钥规格；官网列出 `RSA_1024`、`RSA_2048`、`RSA_4096`、`SM2_256`。
    */
    private String asymmetricKeySpec;

    /**
    * 密钥用途；官网示例为 `ENCRYPT_DECRYPT`。
    */
    private String asymmetricKeyUsage;

    /**
    * RSA 密钥材料对象。
    */
    private Object encryptedRsaKey;

    /**
    * 公钥 DER 编码，Base64 编码。
    */
    @JsonProperty("encryptedRsaKey.publicKeyDer")
    private String encryptedRsaKeyPublicKeyDer;

    /**
    * RSA 私钥 D 分量的信封密钥加密结果，Base64 编码。
    */
    @JsonProperty("encryptedRsaKey.encryptedD")
    private String encryptedRsaKeyEncryptedD;

    /**
    * RSA 私钥 P 分量的信封密钥加密结果，Base64 编码。
    */
    @JsonProperty("encryptedRsaKey.encryptedP")
    private String encryptedRsaKeyEncryptedP;

    /**
    * RSA 私钥 Q 分量的信封密钥加密结果，Base64 编码。
    */
    @JsonProperty("encryptedRsaKey.encryptedQ")
    private String encryptedRsaKeyEncryptedQ;

    /**
    * RSA 私钥 Dp 分量的信封密钥加密结果，Base64 编码。
    */
    @JsonProperty("encryptedRsaKey.encryptedDp")
    private String encryptedRsaKeyEncryptedDp;

    /**
    * RSA 私钥 Dq 分量的信封密钥加密结果，Base64 编码。
    */
    @JsonProperty("encryptedRsaKey.encryptedDq")
    private String encryptedRsaKeyEncryptedDq;

    /**
    * RSA 私钥 Qinv 分量的信封密钥加密结果，Base64 编码。
    */
    @JsonProperty("encryptedRsaKey.encryptedQinv")
    private String encryptedRsaKeyEncryptedQinv;

    /**
    * SM2 密钥材料对象。
    */
    private Object encryptedSm2Key;

    /**
    * 公钥 DER 编码，Base64 编码。
    */
    @JsonProperty("encryptedSm2Key.publicKeyDer")
    private String encryptedSm2KeyPublicKeyDer;

    /**
    * 私钥的信封密钥加密结果，Base64 编码。
    */
    @JsonProperty("encryptedSm2Key.encryptedPrivateKey")
    private String encryptedSm2KeyEncryptedPrivateKey;

    public String getKeyId() {
        return keyId;
    }

    public ImportAsymmetricKeyRequest setKeyId(String keyId) {
        this.keyId = keyId;
        return this;
    }

    public String getImportToken() {
        return importToken;
    }

    public ImportAsymmetricKeyRequest setImportToken(String importToken) {
        this.importToken = importToken;
        return this;
    }

    public String getEncryptedKeyEncryptionKey() {
        return encryptedKeyEncryptionKey;
    }

    public ImportAsymmetricKeyRequest setEncryptedKeyEncryptionKey(String encryptedKeyEncryptionKey) {
        this.encryptedKeyEncryptionKey = encryptedKeyEncryptionKey;
        return this;
    }

    public String getAsymmetricKeySpec() {
        return asymmetricKeySpec;
    }

    public ImportAsymmetricKeyRequest setAsymmetricKeySpec(String asymmetricKeySpec) {
        this.asymmetricKeySpec = asymmetricKeySpec;
        return this;
    }

    public String getAsymmetricKeyUsage() {
        return asymmetricKeyUsage;
    }

    public ImportAsymmetricKeyRequest setAsymmetricKeyUsage(String asymmetricKeyUsage) {
        this.asymmetricKeyUsage = asymmetricKeyUsage;
        return this;
    }

    public Object getEncryptedRsaKey() {
        return encryptedRsaKey;
    }

    public ImportAsymmetricKeyRequest setEncryptedRsaKey(Object encryptedRsaKey) {
        this.encryptedRsaKey = encryptedRsaKey;
        return this;
    }

    public String getEncryptedRsaKeyPublicKeyDer() {
        return encryptedRsaKeyPublicKeyDer;
    }

    public ImportAsymmetricKeyRequest setEncryptedRsaKeyPublicKeyDer(String encryptedRsaKeyPublicKeyDer) {
        this.encryptedRsaKeyPublicKeyDer = encryptedRsaKeyPublicKeyDer;
        return this;
    }

    public String getEncryptedRsaKeyEncryptedD() {
        return encryptedRsaKeyEncryptedD;
    }

    public ImportAsymmetricKeyRequest setEncryptedRsaKeyEncryptedD(String encryptedRsaKeyEncryptedD) {
        this.encryptedRsaKeyEncryptedD = encryptedRsaKeyEncryptedD;
        return this;
    }

    public String getEncryptedRsaKeyEncryptedP() {
        return encryptedRsaKeyEncryptedP;
    }

    public ImportAsymmetricKeyRequest setEncryptedRsaKeyEncryptedP(String encryptedRsaKeyEncryptedP) {
        this.encryptedRsaKeyEncryptedP = encryptedRsaKeyEncryptedP;
        return this;
    }

    public String getEncryptedRsaKeyEncryptedQ() {
        return encryptedRsaKeyEncryptedQ;
    }

    public ImportAsymmetricKeyRequest setEncryptedRsaKeyEncryptedQ(String encryptedRsaKeyEncryptedQ) {
        this.encryptedRsaKeyEncryptedQ = encryptedRsaKeyEncryptedQ;
        return this;
    }

    public String getEncryptedRsaKeyEncryptedDp() {
        return encryptedRsaKeyEncryptedDp;
    }

    public ImportAsymmetricKeyRequest setEncryptedRsaKeyEncryptedDp(String encryptedRsaKeyEncryptedDp) {
        this.encryptedRsaKeyEncryptedDp = encryptedRsaKeyEncryptedDp;
        return this;
    }

    public String getEncryptedRsaKeyEncryptedDq() {
        return encryptedRsaKeyEncryptedDq;
    }

    public ImportAsymmetricKeyRequest setEncryptedRsaKeyEncryptedDq(String encryptedRsaKeyEncryptedDq) {
        this.encryptedRsaKeyEncryptedDq = encryptedRsaKeyEncryptedDq;
        return this;
    }

    public String getEncryptedRsaKeyEncryptedQinv() {
        return encryptedRsaKeyEncryptedQinv;
    }

    public ImportAsymmetricKeyRequest setEncryptedRsaKeyEncryptedQinv(String encryptedRsaKeyEncryptedQinv) {
        this.encryptedRsaKeyEncryptedQinv = encryptedRsaKeyEncryptedQinv;
        return this;
    }

    public Object getEncryptedSm2Key() {
        return encryptedSm2Key;
    }

    public ImportAsymmetricKeyRequest setEncryptedSm2Key(Object encryptedSm2Key) {
        this.encryptedSm2Key = encryptedSm2Key;
        return this;
    }

    public String getEncryptedSm2KeyPublicKeyDer() {
        return encryptedSm2KeyPublicKeyDer;
    }

    public ImportAsymmetricKeyRequest setEncryptedSm2KeyPublicKeyDer(String encryptedSm2KeyPublicKeyDer) {
        this.encryptedSm2KeyPublicKeyDer = encryptedSm2KeyPublicKeyDer;
        return this;
    }

    public String getEncryptedSm2KeyEncryptedPrivateKey() {
        return encryptedSm2KeyEncryptedPrivateKey;
    }

    public ImportAsymmetricKeyRequest setEncryptedSm2KeyEncryptedPrivateKey(String encryptedSm2KeyEncryptedPrivateKey) {
        this.encryptedSm2KeyEncryptedPrivateKey = encryptedSm2KeyEncryptedPrivateKey;
        return this;
    }

}
