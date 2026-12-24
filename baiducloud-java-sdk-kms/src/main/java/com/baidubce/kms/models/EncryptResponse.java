package com.baidubce.kms.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class EncryptResponse extends BaseBceResponse {

    /**
    * CMK ID。
    */
    private String keyId;

    /**
    * 密文。
    */
    private String ciphertext;

    public String getKeyId() {
        return keyId;
    }

    public EncryptResponse setKeyId(String keyId) {
        this.keyId = keyId;
        return this;
    }

    public String getCiphertext() {
        return ciphertext;
    }

    public EncryptResponse setCiphertext(String ciphertext) {
        this.ciphertext = ciphertext;
        return this;
    }

    @Override
    public String toString() {
        return "EncryptResponse{" + "keyId=" + keyId + "\n" + "ciphertext=" + ciphertext + "\n" + "}";
    }

}
