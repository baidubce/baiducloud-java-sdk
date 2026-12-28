package com.baidubce.apm.models;

import com.baidubce.common.BaseBceRequest;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DeleteDatasetRecordsRequest extends BaseBceRequest {

    /**
    * 数据集 ID。
    */
    private String id;

    /**
    * 记录ID列表，最大100个。
    */
    private List<String> recordIds;

    public String getId() {
        return id;
    }

    public DeleteDatasetRecordsRequest setId(String id) {
        this.id = id;
        return this;
    }

    public List<String> getRecordIds() {
        return recordIds;
    }

    public DeleteDatasetRecordsRequest setRecordIds(List<String> recordIds) {
        this.recordIds = recordIds;
        return this;
    }

}
