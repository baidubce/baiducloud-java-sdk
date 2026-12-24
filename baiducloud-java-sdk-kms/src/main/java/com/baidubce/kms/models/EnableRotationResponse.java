package com.baidubce.kms.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class EnableRotationResponse extends BaseBceResponse {

    /**
    * `1` 表示操作成功，`0` 表示失败。
    */
    private Integer success;

    public Integer getSuccess() {
        return success;
    }

    public EnableRotationResponse setSuccess(Integer success) {
        this.success = success;
        return this;
    }

    @Override
    public String toString() {
        return "EnableRotationResponse{" + "success=" + success + "\n" + "}";
    }

}
