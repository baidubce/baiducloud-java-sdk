package com.baidubce.kms.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class PutSecretValueResponse extends BaseBceResponse {

    /**
    * 凭据 ID。
    */
    @JsonProperty("SecretId")
    private String secretId;

    /**
    * 操作是否成功。
    */
    @JsonProperty("Success")
    private Boolean success;

    public String getSecretId() {
        return secretId;
    }

    public PutSecretValueResponse setSecretId(String secretId) {
        this.secretId = secretId;
        return this;
    }

    public Boolean getSuccess() {
        return success;
    }

    public PutSecretValueResponse setSuccess(Boolean success) {
        this.success = success;
        return this;
    }

    @Override
    public String toString() {
        return "PutSecretValueResponse{" + "secretId=" + secretId + "\n" + "success=" + success + "\n" + "}";
    }

}
