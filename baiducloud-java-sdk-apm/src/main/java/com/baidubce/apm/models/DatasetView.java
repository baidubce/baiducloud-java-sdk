package com.baidubce.apm.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DatasetView {
    /**
     * 数据集 ID。
     */
    private String id;

    /**
     * 数据集名称。
     */
    private String name;

    /**
     * 描述。
     */
    private String description;

    /**
     * 创建时间，使用 UTC 时间。
     */
    private String createdTimestamp;

    /**
     * 最近更新时间，使用 UTC 时间。
     */
    private String updatedTimestamp;

    /**
     * logStore
     */
    private LogStoreView logStore;

    public DatasetView setId(String id) {
        this.id = id;
        return this;
    }

    public String getId() {
        return this.id;
    }

    public DatasetView setName(String name) {
        this.name = name;
        return this;
    }

    public String getName() {
        return this.name;
    }

    public DatasetView setDescription(String description) {
        this.description = description;
        return this;
    }

    public String getDescription() {
        return this.description;
    }

    public DatasetView setCreatedTimestamp(String createdTimestamp) {
        this.createdTimestamp = createdTimestamp;
        return this;
    }

    public String getCreatedTimestamp() {
        return this.createdTimestamp;
    }

    public DatasetView setUpdatedTimestamp(String updatedTimestamp) {
        this.updatedTimestamp = updatedTimestamp;
        return this;
    }

    public String getUpdatedTimestamp() {
        return this.updatedTimestamp;
    }

    public DatasetView setLogStore(LogStoreView logStore) {
        this.logStore = logStore;
        return this;
    }

    public LogStoreView getLogStore() {
        return this.logStore;
    }

    @Override
    public String toString() {
        return "DatasetView{" + "id=" + id + "\n" + "name=" + name + "\n" + "description=" + description + "\n" + "createdTimestamp=" + createdTimestamp + "\n"
                + "updatedTimestamp=" + updatedTimestamp + "\n" + "logStore=" + logStore + "\n" + "}";
    }

}