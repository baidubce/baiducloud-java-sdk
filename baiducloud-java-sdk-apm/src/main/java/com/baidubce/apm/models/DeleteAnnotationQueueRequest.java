package com.baidubce.apm.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DeleteAnnotationQueueRequest extends BaseBceRequest {

    /**
    * 待删除的标注队列 ID。
    */
    private String queueId;

    public String getQueueId() {
        return queueId;
    }

    public DeleteAnnotationQueueRequest setQueueId(String queueId) {
        this.queueId = queueId;
        return this;
    }

}
