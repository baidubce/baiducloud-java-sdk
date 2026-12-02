package com.baidubce.bls.models;

import com.baidubce.common.BaseBceRequest;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class BatchDeleteTasksV2Request extends BaseBceRequest {

    /**
    * 待删除的任务列表。列表中不存在或不属于当前租户的任务会被跳过
    */
    private List<Task> tasks;

    public List<Task> getTasks() {
        return tasks;
    }

    public BatchDeleteTasksV2Request setTasks(List<Task> tasks) {
        this.tasks = tasks;
        return this;
    }

}
