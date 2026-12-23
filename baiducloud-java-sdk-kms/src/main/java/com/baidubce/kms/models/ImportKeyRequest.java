package com.baidubce.kms.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ImportKeyRequest extends BaseBceRequest {

    /**
     * CMK ID。
     */
    @JsonProperty("keyId")
    private String keyId;

    /**
     * {@code GetParametersForImport} 返回的导入令牌。
     */
    @JsonProperty("importToken")
    private String importToken;

    /**
     * 使用包装公钥加密后的密钥材料，Base64 编码。
     */
    @JsonProperty("encryptedKey")
    private String encryptedKey;

    /**
     * 密钥规格；官网列出 {@code AES_128}、{@code AES_256}、{@code SM1}、{@code SM4}。
     */
    @JsonProperty("keySpec")
    private String keySpec;

    /**
     * 密钥用途；官网列出 {@code ENCRYPT_DECRYPT}。
     */
    @JsonProperty("keyUsage")
    private String keyUsage;

    public String getKeyId() {
        return keyId;
    }

    public ImportKeyRequest setKeyId(String keyId) {
        this.keyId = keyId;
        return this;
    }

    public String getImportToken() {
        return importToken;
    }

    public ImportKeyRequest setImportToken(String importToken) {
        this.importToken = importToken;
        return this;
    }

    public String getEncryptedKey() {
        return encryptedKey;
    }

    public ImportKeyRequest setEncryptedKey(String encryptedKey) {
        this.encryptedKey = encryptedKey;
        return this;
    }

    public String getKeySpec() {
        return keySpec;
    }

    public ImportKeyRequest setKeySpec(String keySpec) {
        this.keySpec = keySpec;
        return this;
    }

    public String getKeyUsage() {
        return keyUsage;
    }

    public ImportKeyRequest setKeyUsage(String keyUsage) {
        this.keyUsage = keyUsage;
        return this;
    }
}
