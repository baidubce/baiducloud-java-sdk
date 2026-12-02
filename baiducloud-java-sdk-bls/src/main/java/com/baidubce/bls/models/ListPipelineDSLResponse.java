package com.baidubce.bls.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ListPipelineDSLResponse extends BaseBceResponse {

    /**
    * 请求是否成功
    */
    private Boolean success;

    /**
    * 请求码，成功为 `OK`
    */
    private String code;

    /**
    * 函数总数
    */
    private Integer total;

    /**
    * 函数列表，`total` 与 `functions` 平铺在响应顶层
    */
    private List<FunctionDesc> functions;

    public Boolean getSuccess() {
        return success;
    }

    public ListPipelineDSLResponse setSuccess(Boolean success) {
        this.success = success;
        return this;
    }

    public String getCode() {
        return code;
    }

    public ListPipelineDSLResponse setCode(String code) {
        this.code = code;
        return this;
    }

    public Integer getTotal() {
        return total;
    }

    public ListPipelineDSLResponse setTotal(Integer total) {
        this.total = total;
        return this;
    }

    public List<FunctionDesc> getFunctions() {
        return functions;
    }

    public ListPipelineDSLResponse setFunctions(List<FunctionDesc> functions) {
        this.functions = functions;
        return this;
    }

    @Override
    public String toString() {
        return "ListPipelineDSLResponse{" + "success=" + success + "\n" + "code=" + code + "\n" + "total=" + total + "\n" + "functions=" + functions + "\n" + "}";
    }

}
