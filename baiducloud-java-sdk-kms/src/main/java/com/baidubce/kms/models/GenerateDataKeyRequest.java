package com.baidubce.kms.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class GenerateDataKeyRequest extends BaseBceRequest {

    /**
     * CMK ID。
     */
    @JsonProperty("keyId")
    private String keyId;

    /**
     * 数据密钥规格；官网列出 {@code AES_128}、{@code AES_256}。
     */
    @JsonProperty("keySpec")
    private String keySpec;

    /**
     * 数据密钥字节数；与 {@code keySpec} 同时指定时以此字段为准。
     */
    @JsonProperty("numberOfBytes")
    private Integer numberOfBytes;

    public String getKeyId() {
        return keyId;
    }

    public GenerateDataKeyRequest setKeyId(String keyId) {
        this.keyId = keyId;
        return this;
    }

    public String getKeySpec() {
        return keySpec;
    }

    public GenerateDataKeyRequest setKeySpec(String keySpec) {
        this.keySpec = keySpec;
        return this;
    }

    public Integer getNumberOfBytes() {
        return numberOfBytes;
    }

    public GenerateDataKeyRequest setNumberOfBytes(Integer numberOfBytes) {
        this.numberOfBytes = numberOfBytes;
        return this;
    }
}
