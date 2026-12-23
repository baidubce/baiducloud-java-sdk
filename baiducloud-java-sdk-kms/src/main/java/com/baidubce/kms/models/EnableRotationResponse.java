package com.baidubce.kms.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class EnableRotationResponse extends BaseBceResponse {

    /**
     * {@code 1} 表示操作成功，{@code 0} 表示失败。
     */
    @JsonProperty("success")
    private Integer success;

    public Integer getSuccess() {
        return success;
    }

    public EnableRotationResponse setSuccess(Integer success) {
        this.success = success;
        return this;
    }
}
