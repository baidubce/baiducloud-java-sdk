package com.baidubce.cfc.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ListFunctionsResponse extends BaseBceResponse {

    /**
    * 本次查询返回的函数配置列表。
    */
    @JsonProperty("Functions")
    private List<FunctionConfiguration> functions;

    /**
    * 下一页起始偏移量。返回值中没有该字段时，说明没有下一页。
    */
    @JsonProperty("NextMarker")
    private String nextMarker;

    /**
    * 使用 page 或 pageSize 查询时返回符合条件的记录总数。
    */
    @JsonProperty("Total")
    private Long total;

    public List<FunctionConfiguration> getFunctions() {
        return functions;
    }

    public ListFunctionsResponse setFunctions(List<FunctionConfiguration> functions) {
        this.functions = functions;
        return this;
    }

    public String getNextMarker() {
        return nextMarker;
    }

    public ListFunctionsResponse setNextMarker(String nextMarker) {
        this.nextMarker = nextMarker;
        return this;
    }

    public Long getTotal() {
        return total;
    }

    public ListFunctionsResponse setTotal(Long total) {
        this.total = total;
        return this;
    }

    @Override
    public String toString() {
        return "ListFunctionsResponse{" + "functions=" + functions + "\n" + "nextMarker=" + nextMarker + "\n" + "total=" + total + "\n" + "}";
    }

}
