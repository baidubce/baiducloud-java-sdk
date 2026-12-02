package com.baidubce.bls.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DescribeLogReduceResultRequest extends BaseBceRequest {

    /**
    * 日志聚类任务 ID，即创建接口返回的 `result.id`
    */
    private String id;

    public String getId() {
        return id;
    }

    public DescribeLogReduceResultRequest setId(String id) {
        this.id = id;
        return this;
    }

}
