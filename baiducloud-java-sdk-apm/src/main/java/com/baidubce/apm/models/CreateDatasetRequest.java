package com.baidubce.apm.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class CreateDatasetRequest extends BaseBceRequest {

    /**
    * 数据集名称，用户下唯一，支持中英文数字，下划线。
    */
    private String name;

    /**
    * 描述，最多100字。
    */
    private String description;

    /**
    * pipeline
    */
    private CreatePipelineReq pipeline;

    public String getName() {
        return name;
    }

    public CreateDatasetRequest setName(String name) {
        this.name = name;
        return this;
    }

    public String getDescription() {
        return description;
    }

    public CreateDatasetRequest setDescription(String description) {
        this.description = description;
        return this;
    }

    public CreatePipelineReq getPipeline() {
        return pipeline;
    }

    public CreateDatasetRequest setPipeline(CreatePipelineReq pipeline) {
        this.pipeline = pipeline;
        return this;
    }

}
