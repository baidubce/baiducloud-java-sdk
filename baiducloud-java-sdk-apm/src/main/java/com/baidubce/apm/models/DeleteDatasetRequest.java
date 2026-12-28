package com.baidubce.apm.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DeleteDatasetRequest extends BaseBceRequest {

    /**
    * 数据集 ID。
    */
    private String id;

    public String getId() {
        return id;
    }

    public DeleteDatasetRequest setId(String id) {
        this.id = id;
        return this;
    }

}
