package com.baidubce.kms.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class CreateKeyRequest extends BaseBceRequest {

    /**
    * 密钥类型。官网列出 `BAIDU_AES_256`、`AES_128`、`AES_256`、`SM1_128`、`SM4_128`、`RSA_1024`、`RSA_2048`、`RSA_4096`、`SM2_256`。
    */
    private String keySpec;

    /**
    * 保护级别：`SOFTWARE` 或 `HSM`。
    */
    private String protectedBy;

    /**
    * 来源：`BAIDU_KMS` 或 `EXTERNAL`。
    */
    private String origin;

    /**
    * 密钥描述。
    */
    private String description;

    /**
    * 密钥用途，CLI 默认发送 `ENCRYPT_DECRYPT`。
    */
    private String keyUsage;

    /**
    * 轮转周期，7–365 天。
    */
    private Integer rotateCycle;

    public String getKeySpec() {
        return keySpec;
    }

    public CreateKeyRequest setKeySpec(String keySpec) {
        this.keySpec = keySpec;
        return this;
    }

    public String getProtectedBy() {
        return protectedBy;
    }

    public CreateKeyRequest setProtectedBy(String protectedBy) {
        this.protectedBy = protectedBy;
        return this;
    }

    public String getOrigin() {
        return origin;
    }

    public CreateKeyRequest setOrigin(String origin) {
        this.origin = origin;
        return this;
    }

    public String getDescription() {
        return description;
    }

    public CreateKeyRequest setDescription(String description) {
        this.description = description;
        return this;
    }

    public String getKeyUsage() {
        return keyUsage;
    }

    public CreateKeyRequest setKeyUsage(String keyUsage) {
        this.keyUsage = keyUsage;
        return this;
    }

    public Integer getRotateCycle() {
        return rotateCycle;
    }

    public CreateKeyRequest setRotateCycle(Integer rotateCycle) {
        this.rotateCycle = rotateCycle;
        return this;
    }

}
