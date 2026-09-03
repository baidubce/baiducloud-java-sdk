package com.baidubce.cfc.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ListFunctionsResponse extends BaseBceResponse {

    /**
    * FunctionConfiguration数组
    */
    @JsonProperty("Functions")
    private List<FunctionConfiguration> functions;

    public List<FunctionConfiguration> getFunctions() {
        return functions;
    }

    public ListFunctionsResponse setFunctions(List<FunctionConfiguration> functions) {
        this.functions = functions;
        return this;
    }

    @Override
    public String toString() {
        return "ListFunctionsResponse{" + "functions=" + functions + "\n" + "}";
    }

}
