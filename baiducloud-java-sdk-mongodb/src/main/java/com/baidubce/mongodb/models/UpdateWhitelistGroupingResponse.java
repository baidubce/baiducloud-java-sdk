package com.baidubce.mongodb.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class UpdateWhitelistGroupingResponse extends BaseBceResponse {

    /**
    * 更新是否成功。
    */
    private Boolean result;

    public Boolean getResult() {
        return result;
    }

    public UpdateWhitelistGroupingResponse setResult(Boolean result) {
        this.result = result;
        return this;
    }

    @Override
    public String toString() {
        return "UpdateWhitelistGroupingResponse{" + "result=" + result + "\n" + "}";
    }

}
