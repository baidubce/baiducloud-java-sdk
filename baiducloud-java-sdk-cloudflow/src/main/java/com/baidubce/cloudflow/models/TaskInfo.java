package com.baidubce.cloudflow.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class TaskInfo {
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

    /**
     * 计划开始时间（Unix时间戳，秒）
     */
    private Integer scheduleStartTime;

    /**
     * 迁移策略，取值见 [MigrationStrategy](#migrationstrategy) 枚举
     */
    private String strategy;

    /**
     * sourceConfig
     */
    private SourceConfigInfo sourceConfig;

    /**
     * destinationConfig
     */
    private DestinationConfigInfo destinationConfig;

    /**
     * 全局QPS限制
     */
    private Integer qps;

    /**
     * 分时段性能配置
     */
    private List<PerformanceSetting> performanceSetting;

    /**
     * 排除关键字列表
     */
    private List<String> notIncludeContent;

    /**
     * migrationType
     */
    private MigrationType migrationType;

    /**
     * 迁移方式，取值见 [MigrationMode](#migrationmode) 枚举
     */
    private String migrationMode;

    /**
     * 迁移方式（已废弃，与 migrationMode 值相同，仅为兼容旧客户端保留，请使用 migrationMode）
     */
    private String migMode;

    /**
     * dailySchedule
     */
    private DailySchedule dailySchedule;

    /**
     * 创建时间（Unix时间戳，秒）
     */
    private Integer createTime;

    /**
     * 任务开始时间（Unix时间戳，秒）
     */
    private Integer taskStartTime;

    /**
     * 最后更新时间（Unix时间戳，秒）
     */
    private Integer updateTime;

    /**
     * 已完成对象数
     */
    private Integer finishedCount;

    /**
     * 失败对象数
     */
    private Integer failedCount;

    /**
     * 已完成字节数
     */
    private Integer finishedBytes;

    /**
     * 总对象数
     */
    private Integer totalCount;

    /**
     * 总字节数
     */
    private Integer totalBytes;

    /**
     * validationResult
     */
    private ValidationResult validationResult;

    /**
     * validationMethodConfig
     */
    private ValidationMethodConfig validationMethodConfig;

    /**
     * 持有该任务的具名 Cloudflow Agent 名称。任务不归具名 Agent 时不返回
     */
    private String agentName;

    /**
     * 为 `true` 表示任务正在等待分配给该用户的具名 Agent，此时不返回 `agentName`。其余情况不返回
     */
    private Boolean agentAssignPending;

    public TaskInfo setTaskID(String taskID) {
        this.taskID = taskID;
        return this;
    }

    public String getTaskID() {
        return this.taskID;
    }

    public TaskInfo setName(String name) {
        this.name = name;
        return this;
    }

    public String getName() {
        return this.name;
    }

    public TaskInfo setRunningStatus(String runningStatus) {
        this.runningStatus = runningStatus;
        return this;
    }

    public String getRunningStatus() {
        return this.runningStatus;
    }

    public TaskInfo setScheduleStartTime(Integer scheduleStartTime) {
        this.scheduleStartTime = scheduleStartTime;
        return this;
    }

    public Integer getScheduleStartTime() {
        return this.scheduleStartTime;
    }

    public TaskInfo setStrategy(String strategy) {
        this.strategy = strategy;
        return this;
    }

    public String getStrategy() {
        return this.strategy;
    }

    public TaskInfo setSourceConfig(SourceConfigInfo sourceConfig) {
        this.sourceConfig = sourceConfig;
        return this;
    }

    public SourceConfigInfo getSourceConfig() {
        return this.sourceConfig;
    }

    public TaskInfo setDestinationConfig(DestinationConfigInfo destinationConfig) {
        this.destinationConfig = destinationConfig;
        return this;
    }

    public DestinationConfigInfo getDestinationConfig() {
        return this.destinationConfig;
    }

    public TaskInfo setQps(Integer qps) {
        this.qps = qps;
        return this;
    }

    public Integer getQps() {
        return this.qps;
    }

    public TaskInfo setPerformanceSetting(List<PerformanceSetting> performanceSetting) {
        this.performanceSetting = performanceSetting;
        return this;
    }

    public List<PerformanceSetting> getPerformanceSetting() {
        return this.performanceSetting;
    }

    public TaskInfo setNotIncludeContent(List<String> notIncludeContent) {
        this.notIncludeContent = notIncludeContent;
        return this;
    }

    public List<String> getNotIncludeContent() {
        return this.notIncludeContent;
    }

    public TaskInfo setMigrationType(MigrationType migrationType) {
        this.migrationType = migrationType;
        return this;
    }

    public MigrationType getMigrationType() {
        return this.migrationType;
    }

    public TaskInfo setMigrationMode(String migrationMode) {
        this.migrationMode = migrationMode;
        return this;
    }

    public String getMigrationMode() {
        return this.migrationMode;
    }

    public TaskInfo setMigMode(String migMode) {
        this.migMode = migMode;
        return this;
    }

    public String getMigMode() {
        return this.migMode;
    }

    public TaskInfo setDailySchedule(DailySchedule dailySchedule) {
        this.dailySchedule = dailySchedule;
        return this;
    }

    public DailySchedule getDailySchedule() {
        return this.dailySchedule;
    }

    public TaskInfo setCreateTime(Integer createTime) {
        this.createTime = createTime;
        return this;
    }

    public Integer getCreateTime() {
        return this.createTime;
    }

    public TaskInfo setTaskStartTime(Integer taskStartTime) {
        this.taskStartTime = taskStartTime;
        return this;
    }

    public Integer getTaskStartTime() {
        return this.taskStartTime;
    }

    public TaskInfo setUpdateTime(Integer updateTime) {
        this.updateTime = updateTime;
        return this;
    }

    public Integer getUpdateTime() {
        return this.updateTime;
    }

    public TaskInfo setFinishedCount(Integer finishedCount) {
        this.finishedCount = finishedCount;
        return this;
    }

    public Integer getFinishedCount() {
        return this.finishedCount;
    }

    public TaskInfo setFailedCount(Integer failedCount) {
        this.failedCount = failedCount;
        return this;
    }

    public Integer getFailedCount() {
        return this.failedCount;
    }

    public TaskInfo setFinishedBytes(Integer finishedBytes) {
        this.finishedBytes = finishedBytes;
        return this;
    }

    public Integer getFinishedBytes() {
        return this.finishedBytes;
    }

    public TaskInfo setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public Integer getTotalCount() {
        return this.totalCount;
    }

    public TaskInfo setTotalBytes(Integer totalBytes) {
        this.totalBytes = totalBytes;
        return this;
    }

    public Integer getTotalBytes() {
        return this.totalBytes;
    }

    public TaskInfo setValidationResult(ValidationResult validationResult) {
        this.validationResult = validationResult;
        return this;
    }

    public ValidationResult getValidationResult() {
        return this.validationResult;
    }

    public TaskInfo setValidationMethodConfig(ValidationMethodConfig validationMethodConfig) {
        this.validationMethodConfig = validationMethodConfig;
        return this;
    }

    public ValidationMethodConfig getValidationMethodConfig() {
        return this.validationMethodConfig;
    }

    public TaskInfo setAgentName(String agentName) {
        this.agentName = agentName;
        return this;
    }

    public String getAgentName() {
        return this.agentName;
    }

    public TaskInfo setAgentAssignPending(Boolean agentAssignPending) {
        this.agentAssignPending = agentAssignPending;
        return this;
    }

    public Boolean getAgentAssignPending() {
        return this.agentAssignPending;
    }

    @Override
    public String toString() {
        return "TaskInfo{" + "taskID=" + taskID + "\n" + "name=" + name + "\n" + "runningStatus=" + runningStatus + "\n" + "scheduleStartTime=" + scheduleStartTime + "\n"
                + "strategy=" + strategy + "\n" + "sourceConfig=" + sourceConfig + "\n" + "destinationConfig=" + destinationConfig + "\n" + "qps=" + qps + "\n"
                + "performanceSetting=" + performanceSetting + "\n" + "notIncludeContent=" + notIncludeContent + "\n" + "migrationType=" + migrationType + "\n" + "migrationMode="
                + migrationMode + "\n" + "migMode=" + migMode + "\n" + "dailySchedule=" + dailySchedule + "\n" + "createTime=" + createTime + "\n" + "taskStartTime="
                + taskStartTime + "\n" + "updateTime=" + updateTime + "\n" + "finishedCount=" + finishedCount + "\n" + "failedCount=" + failedCount + "\n" + "finishedBytes="
                + finishedBytes + "\n" + "totalCount=" + totalCount + "\n" + "totalBytes=" + totalBytes + "\n" + "validationResult=" + validationResult + "\n"
                + "validationMethodConfig=" + validationMethodConfig + "\n" + "agentName=" + agentName + "\n" + "agentAssignPending=" + agentAssignPending + "\n" + "}";
    }

}