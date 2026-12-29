package com.baidubce.cce.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ConfigureKMSEncryption {
    /**
     * 操作类型，可选值：`enable`（开启）、`disable`（关闭）
     */
    private String action;

    /**
     * KMS 密钥 ID。当 action 为 `enable` 时必填
     */
    private String kmsKeyID;

    public ConfigureKMSEncryption setAction(String action) {
        this.action = action;
        return this;
    }

    public String getAction() {
        return this.action;
    }

    public ConfigureKMSEncryption setKmsKeyID(String kmsKeyID) {
        this.kmsKeyID = kmsKeyID;
        return this;
    }

    public String getKmsKeyID() {
        return this.kmsKeyID;
    }

    @Override
    public String toString() {
        return "ConfigureKMSEncryption{" + "action=" + action + "\n" + "kmsKeyID=" + kmsKeyID + "\n" + "}";
    }

}