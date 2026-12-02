package com.baidubce.bls.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class TaskDetail {
    /**
     * status
     */
    private TaskStatus status;

    /**
     * 任务完整配置。字段由采集器定义，常见结构见 [TaskConfig](#TaskConfig)。旧的 json、separator、regex、kv 解析配置会被转换成 `pipeline` 后返回
     */
    private Object config;

    public TaskDetail setStatus(TaskStatus status) {
        this.status = status;
        return this;
    }

    public TaskStatus getStatus() {
        return this.status;
    }

    public TaskDetail setConfig(Object config) {
        this.config = config;
        return this;
    }

    public Object getConfig() {
        return this.config;
    }

    @Override
    public String toString() {
        return "TaskDetail{" + "status=" + status + "\n" + "config=" + config + "\n" + "}";
    }

}