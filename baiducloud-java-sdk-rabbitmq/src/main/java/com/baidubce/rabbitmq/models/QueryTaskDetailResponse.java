package com.baidubce.rabbitmq.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class QueryTaskDetailResponse extends BaseBceResponse {

    /**
    * 指定任务的详情。
    */
    private Object job;

    public Object getJob() {
        return job;
    }

    public QueryTaskDetailResponse setJob(Object job) {
        this.job = job;
        return this;
    }

    @Override
    public String toString() {
        return "QueryTaskDetailResponse{" + "job=" + job + "\n" + "}";
    }

}
