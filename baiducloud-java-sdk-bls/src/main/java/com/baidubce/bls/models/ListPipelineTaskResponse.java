package com.baidubce.bls.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ListPipelineTaskResponse extends BaseBceResponse {

    /**
    * 请求是否成功，成功为 true
    */
    private Boolean success;

    /**
    * 请求码，成功为 OK
    */
    private String code;

    /**
    * result
    */
    private ListPipelineResult result;

    public Boolean getSuccess() {
        return success;
    }

    public ListPipelineTaskResponse setSuccess(Boolean success) {
        this.success = success;
        return this;
    }

    public String getCode() {
        return code;
    }

    public ListPipelineTaskResponse setCode(String code) {
        this.code = code;
        return this;
    }

    public ListPipelineResult getResult() {
        return result;
    }

    public ListPipelineTaskResponse setResult(ListPipelineResult result) {
        this.result = result;
        return this;
    }

    @Override
    public String toString() {
        return "ListPipelineTaskResponse{" + "success=" + success + "\n" + "code=" + code + "\n" + "result=" + result + "\n" + "}";
    }

}
