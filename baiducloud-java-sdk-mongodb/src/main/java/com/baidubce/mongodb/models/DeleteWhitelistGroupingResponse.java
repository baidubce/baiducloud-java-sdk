package com.baidubce.mongodb.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DeleteWhitelistGroupingResponse extends BaseBceResponse {

    /**
    * 删除是否成功。
    */
    private Boolean result;

    public Boolean getResult() {
        return result;
    }

    public DeleteWhitelistGroupingResponse setResult(Boolean result) {
        this.result = result;
        return this;
    }

    @Override
    public String toString() {
        return "DeleteWhitelistGroupingResponse{" + "result=" + result + "\n" + "}";
    }

}
