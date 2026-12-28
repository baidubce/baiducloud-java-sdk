package com.baidubce.apm.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class UpdateDatasetRequest extends BaseBceRequest {

    /**
    * 数据集 ID。
    */
    private String id;

    /**
    * 数据集名称。
    */
    private String name;

    /**
    * 描述，最多300字符。
    */
    private String description;

    public String getId() {
        return id;
    }

    public UpdateDatasetRequest setId(String id) {
        this.id = id;
        return this;
    }

    public String getName() {
        return name;
    }

    public UpdateDatasetRequest setName(String name) {
        this.name = name;
        return this;
    }

    public String getDescription() {
        return description;
    }

    public UpdateDatasetRequest setDescription(String description) {
        this.description = description;
        return this;
    }

}
