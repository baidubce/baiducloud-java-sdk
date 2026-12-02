package com.baidubce.bls.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class TaskStatus {
    /**
     * 任务 ID
     */
    private String id;

    /**
     * 任务名称
     */
    private String name;

    /**
     * 任务类型。未指定时服务端按 `Log` 创建
     */
    private String type;

    /**
     * 创建时间，RFC3339 格式，例如 `2022-12-05T14:24:29Z`
     */
    private String creationDateTime;

    /**
     * 更新时间，RFC3339 格式
     */
    private String updateDateTime;

    /**
     * 对外展示的合并状态。默认等于 `taskStatus`（`Running`、`Paused`、`Stopped`）；采集器映射异常时为 `Abnormal`
     */
    private String status;

    /**
     * 任务本身状态，取值为 `Running`、`Paused`、`Stopped`
     */
    private String taskStatus;

    /**
     * 关联采集器的状态。无记录时返回 `Running`；映射异常时为 `Abnormal`
     */
    private String agentStatus;

    /**
     * 绑定的主机数量。统计失败时为 0
     */
    private Integer hostCount;

    /**
     * 任务投递配置，字段由采集器定义。常见字段见 [DestConfig](#DestConfig)
     */
    private Object destConfig;

    /**
     * 异常原因。当前列表接口固定返回空串
     */
    private String errorMessage;

    /**
     * 任务配置版本
     */
    private String taskVersion;

    /**
     * 任务绑定的标签。无标签时可能为 `null`
     */
    private List<Tag> tags;

    /**
     * 创建者。配置中未记录时为空串
     */
    private String creator;

    /**
     * 投递目标为 BLS 日志集时，该日志集的状态。非 BLS 投递或查询失败时为空串
     */
    private String logStoreStatus;

    public TaskStatus setId(String id) {
        this.id = id;
        return this;
    }

    public String getId() {
        return this.id;
    }

    public TaskStatus setName(String name) {
        this.name = name;
        return this;
    }

    public String getName() {
        return this.name;
    }

    public TaskStatus setType(String type) {
        this.type = type;
        return this;
    }

    public String getType() {
        return this.type;
    }

    public TaskStatus setCreationDateTime(String creationDateTime) {
        this.creationDateTime = creationDateTime;
        return this;
    }

    public String getCreationDateTime() {
        return this.creationDateTime;
    }

    public TaskStatus setUpdateDateTime(String updateDateTime) {
        this.updateDateTime = updateDateTime;
        return this;
    }

    public String getUpdateDateTime() {
        return this.updateDateTime;
    }

    public TaskStatus setStatus(String status) {
        this.status = status;
        return this;
    }

    public String getStatus() {
        return this.status;
    }

    public TaskStatus setTaskStatus(String taskStatus) {
        this.taskStatus = taskStatus;
        return this;
    }

    public String getTaskStatus() {
        return this.taskStatus;
    }

    public TaskStatus setAgentStatus(String agentStatus) {
        this.agentStatus = agentStatus;
        return this;
    }

    public String getAgentStatus() {
        return this.agentStatus;
    }

    public TaskStatus setHostCount(Integer hostCount) {
        this.hostCount = hostCount;
        return this;
    }

    public Integer getHostCount() {
        return this.hostCount;
    }

    public TaskStatus setDestConfig(Object destConfig) {
        this.destConfig = destConfig;
        return this;
    }

    public Object getDestConfig() {
        return this.destConfig;
    }

    public TaskStatus setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
        return this;
    }

    public String getErrorMessage() {
        return this.errorMessage;
    }

    public TaskStatus setTaskVersion(String taskVersion) {
        this.taskVersion = taskVersion;
        return this;
    }

    public String getTaskVersion() {
        return this.taskVersion;
    }

    public TaskStatus setTags(List<Tag> tags) {
        this.tags = tags;
        return this;
    }

    public List<Tag> getTags() {
        return this.tags;
    }

    public TaskStatus setCreator(String creator) {
        this.creator = creator;
        return this;
    }

    public String getCreator() {
        return this.creator;
    }

    public TaskStatus setLogStoreStatus(String logStoreStatus) {
        this.logStoreStatus = logStoreStatus;
        return this;
    }

    public String getLogStoreStatus() {
        return this.logStoreStatus;
    }

    @Override
    public String toString() {
        return "TaskStatus{" + "id=" + id + "\n" + "name=" + name + "\n" + "type=" + type + "\n" + "creationDateTime=" + creationDateTime + "\n" + "updateDateTime="
                + updateDateTime + "\n" + "status=" + status + "\n" + "taskStatus=" + taskStatus + "\n" + "agentStatus=" + agentStatus + "\n" + "hostCount=" + hostCount + "\n"
                + "destConfig=" + destConfig + "\n" + "errorMessage=" + errorMessage + "\n" + "taskVersion=" + taskVersion + "\n" + "tags=" + tags + "\n" + "creator=" + creator
                + "\n" + "logStoreStatus=" + logStoreStatus + "\n" + "}";
    }

}