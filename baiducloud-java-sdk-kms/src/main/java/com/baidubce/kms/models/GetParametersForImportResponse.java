package com.baidubce.kms.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class GetParametersForImportResponse extends BaseBceResponse {

    /**
    * CMK ID。
    */
    private String keyId;

    /**
    * 导入令牌。
    */
    private String importToken;

    /**
    * 令牌有效截止时间（UTC）。
    */
    private String tokenValidTill;

    /**
    * 按 `publicKeyEncoding` 编码的包装公钥。
    */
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

    @Override
    public String toString() {
        return "GetParametersForImportResponse{" + "keyId=" + keyId + "\n" + "importToken=" + importToken + "\n" + "tokenValidTill=" + tokenValidTill + "\n" + "publicKey="
                + publicKey + "\n" + "}";
    }

}
