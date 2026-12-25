package com.baidubce.cloudflow.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class RetryMigrationTaskRequest extends BaseBceRequest {

    /**
    * taskID
    */
    @JsonIgnore
    private String taskID;

    public String getTaskID() {
        return taskID;
    }

    public RetryMigrationTaskRequest setTaskID(String taskID) {
        this.taskID = taskID;
        return this;
    }

}
