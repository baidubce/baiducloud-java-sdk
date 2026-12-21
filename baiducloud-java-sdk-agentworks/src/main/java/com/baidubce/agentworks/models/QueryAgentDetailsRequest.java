package com.baidubce.agentworks.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class QueryAgentDetailsRequest extends BaseBceRequest {

    /**
    * Agent 名称寻址，与 agentId 至少传一个。
    */
    private String agentName;

    /**
    * 资源 ID 寻址（ag- 前缀），与 agentName 至少传一个。
    */
    private String agentId;

    public String getAgentName() {
        return agentName;
    }

    public QueryAgentDetailsRequest setAgentName(String agentName) {
        this.agentName = agentName;
        return this;
    }

    public String getAgentId() {
        return agentId;
    }

    public QueryAgentDetailsRequest setAgentId(String agentId) {
        this.agentId = agentId;
        return this;
    }

}
