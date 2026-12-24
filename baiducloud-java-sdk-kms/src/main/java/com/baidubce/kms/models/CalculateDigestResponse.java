package com.baidubce.kms.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class CalculateDigestResponse extends BaseBceResponse {

    /**
    * CMK ID。
    */
    private String keyId;

    /**
    * 后续数据包所需的 Base64 上下文；非最后一个数据包时有值，否则为空字符串。
    */
    private String hashContextIn;

    /**
    * 最后一个数据包产生的摘要（Base64 编码）；非最后一个数据包时为空。
    */
    private String digest;

    public String getKeyId() {
        return keyId;
    }

    public CalculateDigestResponse setKeyId(String keyId) {
        this.keyId = keyId;
        return this;
    }

    public String getHashContextIn() {
        return hashContextIn;
    }

    public CalculateDigestResponse setHashContextIn(String hashContextIn) {
        this.hashContextIn = hashContextIn;
        return this;
    }

    public String getDigest() {
        return digest;
    }

    public CalculateDigestResponse setDigest(String digest) {
        this.digest = digest;
        return this;
    }

    @Override
    public String toString() {
        return "CalculateDigestResponse{" + "keyId=" + keyId + "\n" + "hashContextIn=" + hashContextIn + "\n" + "digest=" + digest + "\n" + "}";
    }

}
