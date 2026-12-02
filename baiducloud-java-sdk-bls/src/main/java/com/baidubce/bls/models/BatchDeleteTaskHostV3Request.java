package com.baidubce.bls.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class BatchDeleteTaskHostV3Request extends BaseBceRequest {

    /**
    * taskID
    */
    @JsonIgnore
    private String taskID;

    /**
    * 待移除的主机。空列表直接返回成功。主机必须属于当前租户；主机未绑定该任务时仍返回成功
    */
    private List<InstanceV3> instances;

    public String getTaskID() {
        return taskID;
    }

    public BatchDeleteTaskHostV3Request setTaskID(String taskID) {
        this.taskID = taskID;
        return this;
    }

    public List<InstanceV3> getInstances() {
        return instances;
    }

    public BatchDeleteTaskHostV3Request setInstances(List<InstanceV3> instances) {
        this.instances = instances;
        return this;
    }

}
