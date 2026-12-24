package com.baidubce.kms.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class CalculateDigestRequest extends BaseBceRequest {

    /**
    * CMK ID。
    */
    private String keyId;

    /**
    * Base64 编码消息，官网说明长度不超过 4096。
    */
    private String message;

    /**
    * 杂凑算法；官网当前仅支持 `SM3`。
    */
    private String algorithm;

    /**
    * 当前数据包编号。
    */
    private Integer messageNum;

    /**
    * 数据包总数。
    */
    private Integer messageSum;

    /**
    * 上一个数据包返回的上下文。
    */
    private String hashContextIn;

    public String getKeyId() {
        return keyId;
    }

    public CalculateDigestRequest setKeyId(String keyId) {
        this.keyId = keyId;
        return this;
    }

    public String getMessage() {
        return message;
    }

    public CalculateDigestRequest setMessage(String message) {
        this.message = message;
        return this;
    }

    public String getAlgorithm() {
        return algorithm;
    }

    public CalculateDigestRequest setAlgorithm(String algorithm) {
        this.algorithm = algorithm;
        return this;
    }

    public Integer getMessageNum() {
        return messageNum;
    }

    public CalculateDigestRequest setMessageNum(Integer messageNum) {
        this.messageNum = messageNum;
        return this;
    }

    public Integer getMessageSum() {
        return messageSum;
    }

    public CalculateDigestRequest setMessageSum(Integer messageSum) {
        this.messageSum = messageSum;
        return this;
    }

    public String getHashContextIn() {
        return hashContextIn;
    }

    public CalculateDigestRequest setHashContextIn(String hashContextIn) {
        this.hashContextIn = hashContextIn;
        return this;
    }

}
