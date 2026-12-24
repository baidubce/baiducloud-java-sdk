package com.baidubce.kms.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class CreateKeyResponse extends BaseBceResponse {

    /**
    * keyMetadata
    */
    private KeyMetadata keyMetadata;

    public KeyMetadata getKeyMetadata() {
        return keyMetadata;
    }

    public CreateKeyResponse setKeyMetadata(KeyMetadata keyMetadata) {
        this.keyMetadata = keyMetadata;
        return this;
    }

    @Override
    public String toString() {
        return "CreateKeyResponse{" + "keyMetadata=" + keyMetadata + "\n" + "}";
    }

}
