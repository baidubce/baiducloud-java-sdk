package com.baidubce.kms.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonInclude;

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
    * encryptedRsaKey
    */
    private EncryptedRsaKey encryptedRsaKey;

    /**
    * encryptedSm2Key
    */
    private EncryptedSm2Key encryptedSm2Key;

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

    public EncryptedRsaKey getEncryptedRsaKey() {
        return encryptedRsaKey;
    }

    public ImportAsymmetricKeyRequest setEncryptedRsaKey(EncryptedRsaKey encryptedRsaKey) {
        this.encryptedRsaKey = encryptedRsaKey;
        return this;
    }

    public EncryptedSm2Key getEncryptedSm2Key() {
        return encryptedSm2Key;
    }

    public ImportAsymmetricKeyRequest setEncryptedSm2Key(EncryptedSm2Key encryptedSm2Key) {
        this.encryptedSm2Key = encryptedSm2Key;
        return this;
    }

}
