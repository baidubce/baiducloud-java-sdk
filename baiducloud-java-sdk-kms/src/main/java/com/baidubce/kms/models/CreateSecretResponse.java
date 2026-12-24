package com.baidubce.kms.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class CreateSecretResponse extends BaseBceResponse {

    /**
    * 操作是否成功。
    */
    @JsonProperty("Success")
    private Boolean success;

    /**
    * 新建凭据 ID。
    */
    @JsonProperty("SecretId")
    private String secretId;

    public Boolean getSuccess() {
        return success;
    }

    public CreateSecretResponse setSuccess(Boolean success) {
        this.success = success;
        return this;
    }

    public String getSecretId() {
        return secretId;
    }

    public CreateSecretResponse setSecretId(String secretId) {
        this.secretId = secretId;
        return this;
    }

    @Override
    public String toString() {
        return "CreateSecretResponse{" + "success=" + success + "\n" + "secretId=" + secretId + "\n" + "}";
    }

}
