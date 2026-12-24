package com.baidubce.kms.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class GenerateDataKeyResponse extends BaseBceResponse {

    /**
    * CMK ID。
    */
    private String keyId;

    /**
    * 数据密钥明文，Base64 编码。
    */
    private String plaintext;

    /**
    * 数据密钥密文，Base64 编码。官网参数表将此字段标成 Integer，但示例和语义均为 Base64 密文字符串。
    */
    private String ciphertext;

    public String getKeyId() {
        return keyId;
    }

    public GenerateDataKeyResponse setKeyId(String keyId) {
        this.keyId = keyId;
        return this;
    }

    public String getPlaintext() {
        return plaintext;
    }

    public GenerateDataKeyResponse setPlaintext(String plaintext) {
        this.plaintext = plaintext;
        return this;
    }

    public String getCiphertext() {
        return ciphertext;
    }

    public GenerateDataKeyResponse setCiphertext(String ciphertext) {
        this.ciphertext = ciphertext;
        return this;
    }

    @Override
    public String toString() {
        return "GenerateDataKeyResponse{" + "keyId=" + keyId + "\n" + "plaintext=" + plaintext + "\n" + "ciphertext=" + ciphertext + "\n" + "}";
    }

}
