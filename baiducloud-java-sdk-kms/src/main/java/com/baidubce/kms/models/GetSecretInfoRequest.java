package com.baidubce.kms.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class GetSecretInfoRequest extends BaseBceRequest {

    /**
     * 凭据 ID。
     */
    @JsonProperty("SecretId")
    private String secretId;

    public String getSecretId() {
        return secretId;
    }

    public GetSecretInfoRequest setSecretId(String secretId) {
        this.secretId = secretId;
        return this;
    }
}
