package com.baidubce.apm.models;

import com.baidubce.common.BaseBceRequest;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class CreateDatasetRecordsRequest extends BaseBceRequest {

    /**
    * 数据集IDs。最多20个。当填多个时，records 会依次追加进每个数据集。
    */
    private List<String> datasetIds;

    /**
    * 新增记录列表。最多100。
    */
    private List<DatasetRecord> records;

    public List<String> getDatasetIds() {
        return datasetIds;
    }

    public CreateDatasetRecordsRequest setDatasetIds(List<String> datasetIds) {
        this.datasetIds = datasetIds;
        return this;
    }

    public List<DatasetRecord> getRecords() {
        return records;
    }

    public CreateDatasetRecordsRequest setRecords(List<DatasetRecord> records) {
        this.records = records;
        return this;
    }

}
