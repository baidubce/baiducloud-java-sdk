package com.baidubce.bls.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DescribeTaskResponse extends BaseBceResponse {

    /**
    * task
    */
    private TaskDetail task;

    public TaskDetail getTask() {
        return task;
    }

    public DescribeTaskResponse setTask(TaskDetail task) {
        this.task = task;
        return this;
    }

    @Override
    public String toString() {
        return "DescribeTaskResponse{" + "task=" + task + "\n" + "}";
    }

}
