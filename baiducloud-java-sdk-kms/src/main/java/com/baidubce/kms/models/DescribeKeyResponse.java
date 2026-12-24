package com.baidubce.kms.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DescribeKeyResponse extends BaseBceResponse {

    /**
    * keyMetadata
    */
    private KeyMetadata keyMetadata;

    public KeyMetadata getKeyMetadata() {
        return keyMetadata;
    }

    public DescribeKeyResponse setKeyMetadata(KeyMetadata keyMetadata) {
        this.keyMetadata = keyMetadata;
        return this;
    }

    @Override
    public String toString() {
        return "DescribeKeyResponse{" + "keyMetadata=" + keyMetadata + "\n" + "}";
    }

}
