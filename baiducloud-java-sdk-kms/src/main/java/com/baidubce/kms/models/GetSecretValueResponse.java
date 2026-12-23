package com.baidubce.kms.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class GetSecretValueResponse extends BaseBceResponse {

    /**
     * 凭据 ID。
     */
    @JsonProperty("SecretId")
    private String secretId;

    /**
     * 返回的凭据版本。
     */
    @JsonProperty("SecretVersion")
    private String secretVersion;

    /**
     * 通用凭据内容，仅通用类型时返回。
     */
    @JsonProperty("SecretGenericData")
    private String secretGenericData;

    /**
     * RDS 凭据内容，仅 RDS 类型时返回。
     */
    @JsonProperty("SecretRdsData")
    private List<SecretRdsModel> secretRdsData;

    /**
     * BCC 凭据内容，仅 BCC 类型时返回。
     */
    @JsonProperty("SecretBccData")
    @JsonFormat(with = JsonFormat.Feature.ACCEPT_SINGLE_VALUE_AS_ARRAY)
    private List<SecretBccModel> secretBccData;

    /**
     * 处于轮转周期的账号。
     */
    @JsonProperty("RotateAccount")
    private String rotateAccount;

    public String getSecretId() {
        return secretId;
    }

    public GetSecretValueResponse setSecretId(String secretId) {
        this.secretId = secretId;
        return this;
    }

    public String getSecretVersion() {
        return secretVersion;
    }

    public GetSecretValueResponse setSecretVersion(String secretVersion) {
        this.secretVersion = secretVersion;
        return this;
    }

    public String getSecretGenericData() {
        return secretGenericData;
    }

    public GetSecretValueResponse setSecretGenericData(String secretGenericData) {
        this.secretGenericData = secretGenericData;
        return this;
    }

    public List<SecretRdsModel> getSecretRdsData() {
        return secretRdsData;
    }

    public GetSecretValueResponse setSecretRdsData(List<SecretRdsModel> secretRdsData) {
        this.secretRdsData = secretRdsData;
        return this;
    }

    public List<SecretBccModel> getSecretBccData() {
        return secretBccData;
    }

    public GetSecretValueResponse setSecretBccData(List<SecretBccModel> secretBccData) {
        this.secretBccData = secretBccData;
        return this;
    }

    public String getRotateAccount() {
        return rotateAccount;
    }

    public GetSecretValueResponse setRotateAccount(String rotateAccount) {
        this.rotateAccount = rotateAccount;
        return this;
    }
}
