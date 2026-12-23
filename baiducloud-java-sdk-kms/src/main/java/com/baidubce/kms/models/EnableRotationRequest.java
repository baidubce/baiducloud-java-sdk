package com.baidubce.kms.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class EnableRotationRequest extends BaseBceRequest {

    /**
     * CMK ID。
     */
    @JsonProperty("keyId")
    private String keyId;

    /**
     * {@code 0} 表示关闭；7–365 表示轮转周期（天）。
     */
    @JsonProperty("rotateCycle")
    private Integer rotateCycle;

    public String getKeyId() {
        return keyId;
    }

    public EnableRotationRequest setKeyId(String keyId) {
        this.keyId = keyId;
        return this;
    }

    public Integer getRotateCycle() {
        return rotateCycle;
    }

    public EnableRotationRequest setRotateCycle(Integer rotateCycle) {
        this.rotateCycle = rotateCycle;
        return this;
    }
}
