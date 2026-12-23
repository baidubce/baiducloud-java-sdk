package com.baidubce.kms.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class PutSecretValueRequest extends BaseBceRequest {

    /**
     * 通用凭据 ID。
     */
    @JsonProperty("SecretId")
    private String secretId;

    /**
     * 新版本，不可与该凭据的已有版本重复。
     */
    @JsonProperty("SecretVersion")
    private String secretVersion;

    /**
     * 新的通用凭据值。
     */
    @JsonProperty("SecretData")
    private String secretData;

    public String getSecretId() {
        return secretId;
    }

    public PutSecretValueRequest setSecretId(String secretId) {
        this.secretId = secretId;
        return this;
    }

    public String getSecretVersion() {
        return secretVersion;
    }

    public PutSecretValueRequest setSecretVersion(String secretVersion) {
        this.secretVersion = secretVersion;
        return this;
    }

    public String getSecretData() {
        return secretData;
    }

    public PutSecretValueRequest setSecretData(String secretData) {
        this.secretData = secretData;
        return this;
    }
}
