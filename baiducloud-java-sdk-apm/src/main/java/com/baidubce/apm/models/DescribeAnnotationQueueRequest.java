package com.baidubce.apm.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DescribeAnnotationQueueRequest extends BaseBceRequest {

    /**
    * 标注队列 ID。
    */
    private String queueId;

    public String getQueueId() {
        return queueId;
    }

    public DescribeAnnotationQueueRequest setQueueId(String queueId) {
        this.queueId = queueId;
        return this;
    }

}
