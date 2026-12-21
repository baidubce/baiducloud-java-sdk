package com.baidubce.agentworks.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DeleteAgentResponse extends BaseBceResponse {

    /**
    * 被删除记录的资源 ID。
    */
    private String agentId;

    /**
    * 被删除记录的名称。
    */
    private String agentName;

    public String getAgentId() {
        return agentId;
    }

    public DeleteAgentResponse setAgentId(String agentId) {
        this.agentId = agentId;
        return this;
    }

    public String getAgentName() {
        return agentName;
    }

    public DeleteAgentResponse setAgentName(String agentName) {
        this.agentName = agentName;
        return this;
    }

    @Override
    public String toString() {
        return "DeleteAgentResponse{" + "agentId=" + agentId + "\n" + "agentName=" + agentName + "\n" + "}";
    }

}
