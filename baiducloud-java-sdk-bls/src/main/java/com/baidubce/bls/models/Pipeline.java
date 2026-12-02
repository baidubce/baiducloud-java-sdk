package com.baidubce.bls.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class Pipeline {
    /**
     * 加工任务 ID，形如 `p-` 加 8 位随机串
     */
    private String id;

    /**
     * 加工任务名称
     */
    private String name;

    /**
     * 源端日志集
     */
    private List<PipelineSrc> src;

    /**
     * 加工语句，未配置时为空串
     */
    private String dsl;

    /**
     * 目的端日志集
     */
    private List<PipelineDest> dest;

    /**
     * 是否为前置加工
     */
    private Boolean isPreprocessor;

    /**
     * 后置加工模式。`0` 持续加工，`1` 历史加工
     */
    private Integer postMode;

    /**
     * 任务状态。`SCHEDULING` 调度中，`RUNNING` 运行中，`STOPPED` 已暂停，`FINISHED` 已完成。已删除的任务不会出现在列表中
     */
    private String state;

    /**
     * 是否保留加工失败的日志
     */
    private Boolean keepFailureLog;

    /**
     * 失败日志写入的字段名，未配置时为空串
     */
    private String failureLogKey;

    /**
     * 创建时间，UTC 时间，格式 `2006-01-02T15:04:05Z`
     */
    private String createdTime;

    /**
     * 更新时间，UTC 时间，格式 `2006-01-02T15:04:05Z`
     */
    private String updatedTime;

    public Pipeline setId(String id) {
        this.id = id;
        return this;
    }

    public String getId() {
        return this.id;
    }

    public Pipeline setName(String name) {
        this.name = name;
        return this;
    }

    public String getName() {
        return this.name;
    }

    public Pipeline setSrc(List<PipelineSrc> src) {
        this.src = src;
        return this;
    }

    public List<PipelineSrc> getSrc() {
        return this.src;
    }

    public Pipeline setDsl(String dsl) {
        this.dsl = dsl;
        return this;
    }

    public String getDsl() {
        return this.dsl;
    }

    public Pipeline setDest(List<PipelineDest> dest) {
        this.dest = dest;
        return this;
    }

    public List<PipelineDest> getDest() {
        return this.dest;
    }

    public Pipeline setIsPreprocessor(Boolean isPreprocessor) {
        this.isPreprocessor = isPreprocessor;
        return this;
    }

    public Boolean getIsPreprocessor() {
        return this.isPreprocessor;
    }

    public Pipeline setPostMode(Integer postMode) {
        this.postMode = postMode;
        return this;
    }

    public Integer getPostMode() {
        return this.postMode;
    }

    public Pipeline setState(String state) {
        this.state = state;
        return this;
    }

    public String getState() {
        return this.state;
    }

    public Pipeline setKeepFailureLog(Boolean keepFailureLog) {
        this.keepFailureLog = keepFailureLog;
        return this;
    }

    public Boolean getKeepFailureLog() {
        return this.keepFailureLog;
    }

    public Pipeline setFailureLogKey(String failureLogKey) {
        this.failureLogKey = failureLogKey;
        return this;
    }

    public String getFailureLogKey() {
        return this.failureLogKey;
    }

    public Pipeline setCreatedTime(String createdTime) {
        this.createdTime = createdTime;
        return this;
    }

    public String getCreatedTime() {
        return this.createdTime;
    }

    public Pipeline setUpdatedTime(String updatedTime) {
        this.updatedTime = updatedTime;
        return this;
    }

    public String getUpdatedTime() {
        return this.updatedTime;
    }

    @Override
    public String toString() {
        return "Pipeline{" + "id=" + id + "\n" + "name=" + name + "\n" + "src=" + src + "\n" + "dsl=" + dsl + "\n" + "dest=" + dest + "\n" + "isPreprocessor=" + isPreprocessor
                + "\n" + "postMode=" + postMode + "\n" + "state=" + state + "\n" + "keepFailureLog=" + keepFailureLog + "\n" + "failureLogKey=" + failureLogKey + "\n"
                + "createdTime=" + createdTime + "\n" + "updatedTime=" + updatedTime + "\n" + "}";
    }

}