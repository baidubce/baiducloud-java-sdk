package com.baidubce.agentworks.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DeleteFileResponse extends BaseBceResponse {

    /**
    * 成功时为 true。
    */
    private Boolean ok;

    public Boolean getOk() {
        return ok;
    }

    public DeleteFileResponse setOk(Boolean ok) {
        this.ok = ok;
        return this;
    }

    @Override
    public String toString() {
        return "DeleteFileResponse{" + "ok=" + ok + "\n" + "}";
    }

}
