package com.baidubce.rabbitmq.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class GetActionResponse extends BaseBceResponse {

    /**
    * action
    */
    private Action action;

    public Action getAction() {
        return action;
    }

    public GetActionResponse setAction(Action action) {
        this.action = action;
        return this;
    }

    @Override
    public String toString() {
        return "GetActionResponse{" + "action=" + action + "\n" + "}";
    }

}
