package com.baidubce.kms.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ScheduleKeyDeletionRequest extends BaseBceRequest {

    /**
    * CMK ID。
    */
    private String keyId;

    /**
    * 等待窗口，7–30 天。
    */
    private Integer pendingWindowInDays;

    public String getKeyId() {
        return keyId;
    }

    public ScheduleKeyDeletionRequest setKeyId(String keyId) {
        this.keyId = keyId;
        return this;
    }

    public Integer getPendingWindowInDays() {
        return pendingWindowInDays;
    }

    public ScheduleKeyDeletionRequest setPendingWindowInDays(Integer pendingWindowInDays) {
        this.pendingWindowInDays = pendingWindowInDays;
        return this;
    }

}
