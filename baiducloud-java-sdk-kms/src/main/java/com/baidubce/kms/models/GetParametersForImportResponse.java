package com.baidubce.kms.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class GetParametersForImportResponse extends BaseBceResponse {

    /**
     * CMK ID。
     */
    @JsonProperty("keyId")
    private String keyId;

    /**
     * 导入令牌。
     */
    @JsonProperty("importToken")
    private String importToken;

    /**
     * 令牌有效截止时间（UTC）。
     */
    @JsonProperty("tokenValidTill")
    private String tokenValidTill;

    /**
     * 按 {@code publicKeyEncoding} 编码的包装公钥。
     */
    @JsonProperty("publicKey")
    private String publicKey;

    public String getKeyId() {
        return keyId;
    }

    public GetParametersForImportResponse setKeyId(String keyId) {
        this.keyId = keyId;
        return this;
    }

    public String getImportToken() {
        return importToken;
    }

    public GetParametersForImportResponse setImportToken(String importToken) {
        this.importToken = importToken;
        return this;
    }

    public String getTokenValidTill() {
        return tokenValidTill;
    }

    public GetParametersForImportResponse setTokenValidTill(String tokenValidTill) {
        this.tokenValidTill = tokenValidTill;
        return this;
    }

    public String getPublicKey() {
        return publicKey;
    }

    public GetParametersForImportResponse setPublicKey(String publicKey) {
        this.publicKey = publicKey;
        return this;
    }
}
