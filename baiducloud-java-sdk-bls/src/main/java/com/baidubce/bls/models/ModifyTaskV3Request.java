package com.baidubce.bls.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ModifyTaskV3Request extends BaseBceRequest {

    /**
    * taskID
    */
    @JsonIgnore
    private String taskID;

    /**
    * start
    */
    @JsonIgnore
    private String start;

    /**
    * pause
    */
    @JsonIgnore
    private String pause;

    /**
    * delete
    */
    @JsonIgnore
    private String delete;

    public String getTaskID() {
        return taskID;
    }

    public ModifyTaskV3Request setTaskID(String taskID) {
        this.taskID = taskID;
        return this;
    }

    public String getStart() {
        return start;
    }

    public ModifyTaskV3Request setStart(String start) {
        this.start = start;
        return this;
    }

    public String getPause() {
        return pause;
    }

    public ModifyTaskV3Request setPause(String pause) {
        this.pause = pause;
        return this;
    }

    public String getDelete() {
        return delete;
    }

    public ModifyTaskV3Request setDelete(String delete) {
        this.delete = delete;
        return this;
    }

}
