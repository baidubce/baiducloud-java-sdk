package com.baidubce.bls.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class CheckPipelineDSLResponse extends BaseBceResponse {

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
    private CheckDSLResult result;

    public Boolean getSuccess() {
        return success;
    }

    public CheckPipelineDSLResponse setSuccess(Boolean success) {
        this.success = success;
        return this;
    }

    public String getCode() {
        return code;
    }

    public CheckPipelineDSLResponse setCode(String code) {
        this.code = code;
        return this;
    }

    public CheckDSLResult getResult() {
        return result;
    }

    public CheckPipelineDSLResponse setResult(CheckDSLResult result) {
        this.result = result;
        return this;
    }

    @Override
    public String toString() {
        return "CheckPipelineDSLResponse{" + "success=" + success + "\n" + "code=" + code + "\n" + "result=" + result + "\n" + "}";
    }

}
