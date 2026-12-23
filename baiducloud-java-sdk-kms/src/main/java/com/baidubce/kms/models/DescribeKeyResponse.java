package com.baidubce.kms.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DescribeKeyResponse extends BaseBceResponse {

    /**
     * CMK 元数据。
     */
    @JsonProperty("keyMetadata")
    private KeyMetadata keyMetadata;

    public KeyMetadata getKeyMetadata() {
        return keyMetadata;
    }

    public DescribeKeyResponse setKeyMetadata(KeyMetadata keyMetadata) {
        this.keyMetadata = keyMetadata;
        return this;
    }
}
