package com.baidubce.rds.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class CreateInstanceGroupResponse extends BaseBceResponse {

    /**
    * 成功：200；失败：其余状态码
    */
    private Integer result;

    public Integer getResult() {
        return result;
    }

    public CreateInstanceGroupResponse setResult(Integer result) {
        this.result = result;
        return this;
    }

    @Override
    public String toString() {
        return "CreateInstanceGroupResponse{" + "result=" + result + "\n" + "}";
    }

}
