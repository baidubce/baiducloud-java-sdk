package com.baidubce.apm.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DescribeAnnotationQueueAnnotatorsRequest extends BaseBceRequest {

    /**
    * 标注队列 ID。
    */
    private String queueId;

    public String getQueueId() {
        return queueId;
    }

    public DescribeAnnotationQueueAnnotatorsRequest setQueueId(String queueId) {
        this.queueId = queueId;
        return this;
    }

}
