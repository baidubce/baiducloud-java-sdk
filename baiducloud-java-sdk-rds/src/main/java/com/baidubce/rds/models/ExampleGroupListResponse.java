package com.baidubce.rds.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ExampleGroupListResponse extends BaseBceResponse {

    /**
    * 返回参数
    */
    private List<GroupInfo> result;

    public List<GroupInfo> getResult() {
        return result;
    }

    public ExampleGroupListResponse setResult(List<GroupInfo> result) {
        this.result = result;
        return this;
    }

    @Override
    public String toString() {
        return "ExampleGroupListResponse{" + "result=" + result + "\n" + "}";
    }

}
