package com.baidubce.bls.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class Tag {
    /**
     * 标签名
     */
    private String k;

    /**
     * 标签值
     */
    private String v;

    /**
     * 标签键
     */
    private String tagKey;

    /**
     * 标签值
     */
    private String tagValue;

    public Tag setK(String k) {
        this.k = k;
        return this;
    }

    public String getK() {
        return this.k;
    }

    public Tag setV(String v) {
        this.v = v;
        return this;
    }

    public String getV() {
        return this.v;
    }

    public Tag setTagKey(String tagKey) {
        this.tagKey = tagKey;
        return this;
    }

    public String getTagKey() {
        return this.tagKey;
    }

    public Tag setTagValue(String tagValue) {
        this.tagValue = tagValue;
        return this;
    }

    public String getTagValue() {
        return this.tagValue;
    }

    @Override
    public String toString() {
        return "Tag{" + "k=" + k + "\n" + "v=" + v + "\n" + "tagKey=" + tagKey + "\n" + "tagValue=" + tagValue + "\n" + "}";
    }

}