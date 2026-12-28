package com.baidubce.apm.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ExperimentDatasetRecord {
    /**
     * 资源 ID。
     */
    private String id;

    /**
     * 数据集记录的原始 JSON 对象，键为数据集字段名，值保留原类型。
     */
    private Object data;

    /**
     * 创建时间，使用 UTC 时间。
     */
    private String createdTimestamp;

    public ExperimentDatasetRecord setId(String id) {
        this.id = id;
        return this;
    }

    public String getId() {
        return this.id;
    }

    public ExperimentDatasetRecord setData(Object data) {
        this.data = data;
        return this;
    }

    public Object getData() {
        return this.data;
    }

    public ExperimentDatasetRecord setCreatedTimestamp(String createdTimestamp) {
        this.createdTimestamp = createdTimestamp;
        return this;
    }

    public String getCreatedTimestamp() {
        return this.createdTimestamp;
    }

    @Override
    public String toString() {
        return "ExperimentDatasetRecord{" + "id=" + id + "\n" + "data=" + data + "\n" + "createdTimestamp=" + createdTimestamp + "\n" + "}";
    }

}