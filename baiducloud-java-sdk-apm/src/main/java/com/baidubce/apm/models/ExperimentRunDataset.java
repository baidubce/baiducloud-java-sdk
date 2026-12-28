package com.baidubce.apm.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ExperimentRunDataset {
    /**
     * 数据集 ID。
     */
    private String id;

    /**
     * 数据集名称。
     */
    private String name;

    /**
     * 数据集记录数量。
     */
    private Long recordCount;

    public ExperimentRunDataset setId(String id) {
        this.id = id;
        return this;
    }

    public String getId() {
        return this.id;
    }

    public ExperimentRunDataset setName(String name) {
        this.name = name;
        return this;
    }

    public String getName() {
        return this.name;
    }

    public ExperimentRunDataset setRecordCount(Long recordCount) {
        this.recordCount = recordCount;
        return this;
    }

    public Long getRecordCount() {
        return this.recordCount;
    }

    @Override
    public String toString() {
        return "ExperimentRunDataset{" + "id=" + id + "\n" + "name=" + name + "\n" + "recordCount=" + recordCount + "\n" + "}";
    }

}