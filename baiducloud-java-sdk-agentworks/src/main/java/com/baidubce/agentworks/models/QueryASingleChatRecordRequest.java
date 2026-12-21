package com.baidubce.agentworks.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class QueryASingleChatRecordRequest extends BaseBceRequest {

    /**
    * 会话 ID。
    */
    private String sessionId;

    /**
    * 记录 ID。
    */
    private String messageId;

    public String getSessionId() {
        return sessionId;
    }

    public QueryASingleChatRecordRequest setSessionId(String sessionId) {
        this.sessionId = sessionId;
        return this;
    }

    public String getMessageId() {
        return messageId;
    }

    public QueryASingleChatRecordRequest setMessageId(String messageId) {
        this.messageId = messageId;
        return this;
    }

}
