package com.baidubce.kms.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class GetParametersForImportRequest extends BaseBceRequest {

    /**
     * 已创建且等待导入材料的 CMK ID。
     */
    @JsonProperty("keyId")
    private String keyId;

    /**
     * 包装算法；官网示例为 {@code RSAES_PKCS1_V1_5}。
     */
    @JsonProperty("wrappingAlgorithm")
    private String wrappingAlgorithm;

    /**
     * 包装公钥规格；官网示例为 {@code RSA_2048}。
     */
    @JsonProperty("wrappingKeySpec")
    private String wrappingKeySpec;

    /**
     * 公钥编码：{@code RAW_HEX}（官网默认）、{@code BASE64} 或 {@code PEM}。CLI schema 不设置默认值。
     */
    @JsonProperty("publicKeyEncoding")
    private String publicKeyEncoding;

    public String getKeyId() {
        return keyId;
    }

    public GetParametersForImportRequest setKeyId(String keyId) {
        this.keyId = keyId;
        return this;
    }

    public String getWrappingAlgorithm() {
        return wrappingAlgorithm;
    }

    public GetParametersForImportRequest setWrappingAlgorithm(String wrappingAlgorithm) {
        this.wrappingAlgorithm = wrappingAlgorithm;
        return this;
    }

    public String getWrappingKeySpec() {
        return wrappingKeySpec;
    }

    public GetParametersForImportRequest setWrappingKeySpec(String wrappingKeySpec) {
        this.wrappingKeySpec = wrappingKeySpec;
        return this;
    }

    public String getPublicKeyEncoding() {
        return publicKeyEncoding;
    }

    public GetParametersForImportRequest setPublicKeyEncoding(String publicKeyEncoding) {
        this.publicKeyEncoding = publicKeyEncoding;
        return this;
    }
}
