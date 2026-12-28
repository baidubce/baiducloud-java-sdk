package com.baidubce.apm.models;

import com.baidubce.common.BaseBceRequest;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class UpdateDatasetRecordsRequest extends BaseBceRequest {

    /**
    * 数据集 ID。
    */
    private String id;

    /**
    * 更新记录列表。
    */
    private List<DatasetRecord> records;

    public String getId() {
        return id;
    }

    public UpdateDatasetRecordsRequest setId(String id) {
        this.id = id;
        return this;
    }

    public List<DatasetRecord> getRecords() {
        return records;
    }

    public UpdateDatasetRecordsRequest setRecords(List<DatasetRecord> records) {
        this.records = records;
        return this;
    }

}
