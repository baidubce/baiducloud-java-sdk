package com.baidubce.mongodb.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class QueryRegionResponse extends BaseBceResponse {

    /**
    * 可选地域标识列表。响应体本身为数组，不包含名为“响应体”的 JSON 字段。
    */
    private List<String> 响应体;

    public List<String> get响应体() {
        return 响应体;
    }

    public QueryRegionResponse set响应体(List<String> 响应体) {
        this.响应体 = 响应体;
        return this;
    }

    @Override
    public String toString() {
        return "QueryRegionResponse{" + "响应体=" + 响应体 + "\n" + "}";
    }

}
