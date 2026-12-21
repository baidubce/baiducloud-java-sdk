package com.baidubce.agentworks.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class QueryASingleSessionRequest extends BaseBceRequest {

    /**
    * 会话 ID。
    */
    private String sessionId;

    public String getSessionId() {
        return sessionId;
    }

    public QueryASingleSessionRequest setSessionId(String sessionId) {
        this.sessionId = sessionId;
        return this;
    }

}
