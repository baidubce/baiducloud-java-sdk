package com.baidubce.apm.models;

import com.baidubce.common.BaseBceRequest;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class CopyDatasetRecordsRequest extends BaseBceRequest {

    /**
    * 源数据集ID。
    */
    private String sourceDatasetId;

    /**
    * 目标数据集ID列表，支持多选。
    */
    private List<String> targetDatasetIds;

    /**
    * 勾选的记录ID列表。与 query 二选一（均不传表示复制源数据集全部记录）。
    */
    private List<String> recordIds;

    /**
    * 按检索条件批量复制时的 BLS query。
    */
    private String query;

    public String getSourceDatasetId() {
        return sourceDatasetId;
    }

    public CopyDatasetRecordsRequest setSourceDatasetId(String sourceDatasetId) {
        this.sourceDatasetId = sourceDatasetId;
        return this;
    }

    public List<String> getTargetDatasetIds() {
        return targetDatasetIds;
    }

    public CopyDatasetRecordsRequest setTargetDatasetIds(List<String> targetDatasetIds) {
        this.targetDatasetIds = targetDatasetIds;
        return this;
    }

    public List<String> getRecordIds() {
        return recordIds;
    }

    public CopyDatasetRecordsRequest setRecordIds(List<String> recordIds) {
        this.recordIds = recordIds;
        return this;
    }

    public String getQuery() {
        return query;
    }

    public CopyDatasetRecordsRequest setQuery(String query) {
        this.query = query;
        return this;
    }

}
