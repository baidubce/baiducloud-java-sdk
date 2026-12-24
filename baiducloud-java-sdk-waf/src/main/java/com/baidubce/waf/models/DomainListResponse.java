package com.baidubce.waf.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DomainListResponse extends BaseBceResponse {

    /**
    * success
    */
    private Boolean success;

    /**
    * result
    */
    private Object result;

    public Boolean getSuccess() {
        return success;
    }

    public DomainListResponse setSuccess(Boolean success) {
        this.success = success;
        return this;
    }

    public Object getResult() {
        return result;
    }

    public DomainListResponse setResult(Object result) {
        this.result = result;
        return this;
    }

    @Override
    public String toString() {
        return "DomainListResponse{" + "success=" + success + "\n" + "result=" + result + "\n" + "}";
    }

}
