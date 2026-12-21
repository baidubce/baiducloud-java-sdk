package com.baidubce.agentworks.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DeleteConversationResponse extends BaseBceResponse {

    /**
    * 成功时为 true。
    */
    private Boolean ok;

    public Boolean getOk() {
        return ok;
    }

    public DeleteConversationResponse setOk(Boolean ok) {
        this.ok = ok;
        return this;
    }

    @Override
    public String toString() {
        return "DeleteConversationResponse{" + "ok=" + ok + "\n" + "}";
    }

}
