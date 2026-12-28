package com.baidubce.apm.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DescribeDatasetRequest extends BaseBceRequest {

    /**
    * 数据集 ID。
    */
    private String id;

    public String getId() {
        return id;
    }

    public DescribeDatasetRequest setId(String id) {
        this.id = id;
        return this;
    }

}
