package com.baidubce.waf.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class InstanceListResponse extends BaseBceResponse {

    /**
    * result
    */
    private Object result;

    /**
    * success
    */
    private Boolean success;

    public Object getResult() {
        return result;
    }

    public InstanceListResponse setResult(Object result) {
        this.result = result;
        return this;
    }

    public Boolean getSuccess() {
        return success;
    }

    public InstanceListResponse setSuccess(Boolean success) {
        this.success = success;
        return this;
    }

    @Override
    public String toString() {
        return "InstanceListResponse{" + "result=" + result + "\n" + "success=" + success + "\n" + "}";
    }

}
