package com.baidubce.agentworks.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class SynchronizeMessageSendingResponse extends BaseBceResponse {

    /**
    * 回复片段数组。思考型模型在 text 前会多一个 reasoning 段。
    */
    private List<Part> parts;

    public List<Part> getParts() {
        return parts;
    }

    public SynchronizeMessageSendingResponse setParts(List<Part> parts) {
        this.parts = parts;
        return this;
    }

    @Override
    public String toString() {
        return "SynchronizeMessageSendingResponse{" + "parts=" + parts + "\n" + "}";
    }

}
