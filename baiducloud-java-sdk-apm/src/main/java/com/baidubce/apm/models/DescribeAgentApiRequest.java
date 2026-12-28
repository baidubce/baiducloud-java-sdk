package com.baidubce.apm.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DescribeAgentApiRequest extends BaseBceRequest {

    /**
    * Agent 服务 ID。
    */
    private String id;

    public String getId() {
        return id;
    }

    public DescribeAgentApiRequest setId(String id) {
        this.id = id;
        return this;
    }

}
