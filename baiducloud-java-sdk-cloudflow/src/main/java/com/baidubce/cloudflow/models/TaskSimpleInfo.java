package com.baidubce.cloudflow.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class TaskSimpleInfo {
    /**
     * 任务ID
     */
    private String taskID;

    /**
     * 任务名称
     */
    private String name;

    /**
     * 运行状态，取值见 [RunningStatus](#runningstatus) 枚举
     */
    private String runningStatus;

    public TaskSimpleInfo setTaskID(String taskID) {
        this.taskID = taskID;
        return this;
    }

    public String getTaskID() {
        return this.taskID;
    }

    public TaskSimpleInfo setName(String name) {
        this.name = name;
        return this;
    }

    public String getName() {
        return this.name;
    }

    public TaskSimpleInfo setRunningStatus(String runningStatus) {
        this.runningStatus = runningStatus;
        return this;
    }

    public String getRunningStatus() {
        return this.runningStatus;
    }

    @Override
    public String toString() {
        return "TaskSimpleInfo{" + "taskID=" + taskID + "\n" + "name=" + name + "\n" + "runningStatus=" + runningStatus + "\n" + "}";
    }

}