package com.baidubce.apm.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DeleteEvaluationLLMApiRequest extends BaseBceRequest {

    /**
    * 评估模型服务 ID。
    */
    private String id;

    public String getId() {
        return id;
    }

    public DeleteEvaluationLLMApiRequest setId(String id) {
        this.id = id;
        return this;
    }

}
