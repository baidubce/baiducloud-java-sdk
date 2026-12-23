package com.baidubce.kms.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class CalculateDigestRequest extends BaseBceRequest {

    /**
     * CMK ID。
     */
    @JsonProperty("keyId")
    private String keyId;

    /**
     * Base64 编码消息，官网说明长度不超过 4096。
     */
    @JsonProperty("message")
    private String message;

    /**
     * 杂凑算法；官网当前仅支持 {@code SM3}。
     */
    @JsonProperty("algorithm")
    private String algorithm;

    /**
     * 当前数据包编号。
     */
    @JsonProperty("messageNum")
    private Integer messageNum;

    /**
     * 数据包总数。
     */
    @JsonProperty("messageSum")
    private Integer messageSum;

    /**
     * 上一个数据包返回的上下文。
     */
    @JsonProperty("hashContextIn")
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
