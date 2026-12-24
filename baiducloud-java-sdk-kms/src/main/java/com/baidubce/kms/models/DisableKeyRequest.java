package com.baidubce.kms.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DisableKeyRequest extends BaseBceRequest {

    /**
    * CMK ID。
    */
    private String keyId;

    public String getKeyId() {
        return keyId;
    }

    public DisableKeyRequest setKeyId(String keyId) {
        this.keyId = keyId;
        return this;
    }

}
