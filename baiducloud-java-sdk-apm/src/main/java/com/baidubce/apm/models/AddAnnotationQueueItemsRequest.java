package com.baidubce.apm.models;

import com.baidubce.common.BaseBceRequest;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class AddAnnotationQueueItemsRequest extends BaseBceRequest {

    /**
    * 目标标注队列 ID。
    */
    private String queueId;

    /**
    * 标注对象类型，取 TRACE。
    */
    private String objectType;

    /**
    * Trace 列表中勾选的对象，至少一条。按传入的 ID 和起止时间入队，日志过期也可添加。
    */
    private List<AnnotationTrace> items;

    public String getQueueId() {
        return queueId;
    }

    public AddAnnotationQueueItemsRequest setQueueId(String queueId) {
        this.queueId = queueId;
        return this;
    }

    public String getObjectType() {
        return objectType;
    }

    public AddAnnotationQueueItemsRequest setObjectType(String objectType) {
        this.objectType = objectType;
        return this;
    }

    public List<AnnotationTrace> getItems() {
        return items;
    }

    public AddAnnotationQueueItemsRequest setItems(List<AnnotationTrace> items) {
        this.items = items;
        return this;
    }

}
