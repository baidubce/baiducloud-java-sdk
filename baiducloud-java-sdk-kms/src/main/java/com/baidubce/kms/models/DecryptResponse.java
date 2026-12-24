package com.baidubce.kms.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DecryptResponse extends BaseBceResponse {

    /**
    * CMK ID。
    */
    private String keyId;

    /**
    * 解密后的明文。
    */
    private String plaintext;

    public String getKeyId() {
        return keyId;
    }

    public DecryptResponse setKeyId(String keyId) {
        this.keyId = keyId;
        return this;
    }

    public String getPlaintext() {
        return plaintext;
    }

    public DecryptResponse setPlaintext(String plaintext) {
        this.plaintext = plaintext;
        return this;
    }

    @Override
    public String toString() {
        return "DecryptResponse{" + "keyId=" + keyId + "\n" + "plaintext=" + plaintext + "\n" + "}";
    }

}
