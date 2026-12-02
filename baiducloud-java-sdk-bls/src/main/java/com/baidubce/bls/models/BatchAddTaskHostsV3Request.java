package com.baidubce.bls.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class BatchAddTaskHostsV3Request extends BaseBceRequest {

    /**
    * taskID
    */
    @JsonIgnore
    private String taskID;

    /**
    * 待添加的主机。空列表直接返回成功。主机必须属于当前租户，且采集器版本满足任务配置要求；已绑定的主机返回 409
    */
    private List<InstanceV3> instances;

    public String getTaskID() {
        return taskID;
    }

    public BatchAddTaskHostsV3Request setTaskID(String taskID) {
        this.taskID = taskID;
        return this;
    }

    public List<InstanceV3> getInstances() {
        return instances;
    }

    public BatchAddTaskHostsV3Request setInstances(List<InstanceV3> instances) {
        this.instances = instances;
        return this;
    }

}
