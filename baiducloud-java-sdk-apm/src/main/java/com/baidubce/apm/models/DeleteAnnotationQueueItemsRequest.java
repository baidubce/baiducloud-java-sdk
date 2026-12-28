package com.baidubce.apm.models;

import com.baidubce.common.BaseBceRequest;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DeleteAnnotationQueueItemsRequest extends BaseBceRequest {

    /**
    * 队列 ID。
    */
    private String queueId;

    /**
    * 队列项id。
    */
    private List<String> itemIds;

    public String getQueueId() {
        return queueId;
    }

    public DeleteAnnotationQueueItemsRequest setQueueId(String queueId) {
        this.queueId = queueId;
        return this;
    }

    public List<String> getItemIds() {
        return itemIds;
    }

    public DeleteAnnotationQueueItemsRequest setItemIds(List<String> itemIds) {
        this.itemIds = itemIds;
        return this;
    }

}
