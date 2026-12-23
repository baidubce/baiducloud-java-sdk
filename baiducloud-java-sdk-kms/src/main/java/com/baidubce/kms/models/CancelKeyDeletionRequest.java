package com.baidubce.kms.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class CancelKeyDeletionRequest extends BaseBceRequest {

    /**
     * CMK ID。
     */
    @JsonProperty("keyId")
    private String keyId;

    public String getKeyId() {
        return keyId;
    }

    public CancelKeyDeletionRequest setKeyId(String keyId) {
        this.keyId = keyId;
        return this;
    }
}
