package com.baidubce.apm.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DescribePipelineRequest extends BaseBceRequest {

    /**
    * 数据处理管道 ID。
    */
    private String id;

    public String getId() {
        return id;
    }

    public DescribePipelineRequest setId(String id) {
        this.id = id;
        return this;
    }

}
