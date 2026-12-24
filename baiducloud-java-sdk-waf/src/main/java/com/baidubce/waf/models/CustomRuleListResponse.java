package com.baidubce.waf.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class CustomRuleListResponse extends BaseBceResponse {

    /**
    * success
    */
    private Boolean success;

    /**
    * status
    */
    private Integer status;

    /**
    * result
    */
    private Object result;

    public Boolean getSuccess() {
        return success;
    }

    public CustomRuleListResponse setSuccess(Boolean success) {
        this.success = success;
        return this;
    }

    public Integer getStatus() {
        return status;
    }

    public CustomRuleListResponse setStatus(Integer status) {
        this.status = status;
        return this;
    }

    public Object getResult() {
        return result;
    }

    public CustomRuleListResponse setResult(Object result) {
        this.result = result;
        return this;
    }

    @Override
    public String toString() {
        return "CustomRuleListResponse{" + "success=" + success + "\n" + "status=" + status + "\n" + "result=" + result + "\n" + "}";
    }

}
