package com.baidubce.kms.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class GetSecretValueRequest extends BaseBceRequest {

    /**
     * 凭据 ID。
     */
    @JsonProperty("SecretId")
    private String secretId;

    /**
     * 凭据版本；未指定版本时官网说明默认取最新版本。
     */
    @JsonProperty("SecretVersion")
    private String secretVersion;

    /**
     * 通用凭据的版本阶段；官网列出 {@code current}、{@code previous}。
     */
    @JsonProperty("SecretStage")
    private String secretStage;

    public String getSecretId() {
        return secretId;
    }

    public GetSecretValueRequest setSecretId(String secretId) {
        this.secretId = secretId;
        return this;
    }

    public String getSecretVersion() {
        return secretVersion;
    }

    public GetSecretValueRequest setSecretVersion(String secretVersion) {
        this.secretVersion = secretVersion;
        return this;
    }

    public String getSecretStage() {
        return secretStage;
    }

    public GetSecretValueRequest setSecretStage(String secretStage) {
        this.secretStage = secretStage;
        return this;
    }
}
