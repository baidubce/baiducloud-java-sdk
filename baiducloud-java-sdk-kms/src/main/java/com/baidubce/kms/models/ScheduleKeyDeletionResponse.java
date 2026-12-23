package com.baidubce.kms.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ScheduleKeyDeletionResponse extends BaseBceResponse {

    /**
     * CMK ID。
     */
    @JsonProperty("keyId")
    private String keyId;

    /**
     * 计划删除的具体时间。
     */
    @JsonProperty("deletionDate")
    private String deletionDate;

    public String getKeyId() {
        return keyId;
    }

    public ScheduleKeyDeletionResponse setKeyId(String keyId) {
        this.keyId = keyId;
        return this;
    }

    public String getDeletionDate() {
        return deletionDate;
    }

    public ScheduleKeyDeletionResponse setDeletionDate(String deletionDate) {
        this.deletionDate = deletionDate;
        return this;
    }
}
