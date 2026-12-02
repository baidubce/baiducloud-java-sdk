package com.baidubce.bls.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DebugPipelineDSLResponse extends BaseBceResponse {

    /**
    * 请求是否成功
    */
    private Boolean success;

    /**
    * 请求码，成功为 `OK`
    */
    private String code;

    /**
    * result
    */
    private DebugDSLResult result;

    public Boolean getSuccess() {
        return success;
    }

    public DebugPipelineDSLResponse setSuccess(Boolean success) {
        this.success = success;
        return this;
    }

    public String getCode() {
        return code;
    }

    public DebugPipelineDSLResponse setCode(String code) {
        this.code = code;
        return this;
    }

    public DebugDSLResult getResult() {
        return result;
    }

    public DebugPipelineDSLResponse setResult(DebugDSLResult result) {
        this.result = result;
        return this;
    }

    @Override
    public String toString() {
        return "DebugPipelineDSLResponse{" + "success=" + success + "\n" + "code=" + code + "\n" + "result=" + result + "\n" + "}";
    }

}
