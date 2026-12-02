package com.baidubce.bls.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class UpdatePipelineTaskResponse extends BaseBceResponse {

    /**
    * 请求是否成功，成功为 true
    */
    private Boolean success;

    /**
    * 请求码，成功为 OK
    */
    private String code;

    public Boolean getSuccess() {
        return success;
    }

    public UpdatePipelineTaskResponse setSuccess(Boolean success) {
        this.success = success;
        return this;
    }

    public String getCode() {
        return code;
    }

    public UpdatePipelineTaskResponse setCode(String code) {
        this.code = code;
        return this;
    }

    @Override
    public String toString() {
        return "UpdatePipelineTaskResponse{" + "success=" + success + "\n" + "code=" + code + "\n" + "}";
    }

}
