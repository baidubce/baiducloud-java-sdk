package com.baidubce.rabbitmq.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class QueryTaskDetailResponse extends BaseBceResponse {

    /**
    * 指定任务的详情。
    */
    private Object action;

    public Object getAction() {
        return action;
    }

    public QueryTaskDetailResponse setAction(Object action) {
        this.action = action;
        return this;
    }

    @Override
    public String toString() {
        return "QueryTaskDetailResponse{" + "action=" + action + "\n" + "}";
    }

}
