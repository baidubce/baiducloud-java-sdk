package com.baidubce.agentworks.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class CancelTurnRequest extends BaseBceRequest {

    /**
    * 会话 ID。缺失或为空返回 400 InvalidArgument。
    */
    private String sessionId;

    public String getSessionId() {
        return sessionId;
    }

    public CancelTurnRequest setSessionId(String sessionId) {
        this.sessionId = sessionId;
        return this;
    }

}
