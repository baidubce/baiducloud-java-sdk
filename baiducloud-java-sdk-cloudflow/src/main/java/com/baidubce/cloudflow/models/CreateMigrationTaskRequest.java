package com.baidubce.cloudflow.models;

import com.baidubce.common.BaseBceRequest;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class CreateMigrationTaskRequest extends BaseBceRequest {

    /**
    * 任务名称
    */
    private String name;

    /**
    * 计划开始时间（Unix时间戳，秒）。不填则立即开始。支持的格式见下文「参数格式说明」
    */
    private Integer scheduleStartTime;

    /**
    * 迁移策略，取值见 [MigrationStrategy](models.md#migrationstrategy) 枚举
    */
    private String strategy;

    /**
    * sourceConfig
    */
    private SourceConfig sourceConfig;

    /**
    * destinationConfig
    */
    private DestinationConfig destinationConfig;

    /**
    * 全局QPS限制
    */
    private Integer qps;

    /**
    * 分时段性能配置列表
    */
    private List<PerformanceSetting> performanceSetting;

    /**
    * 排除关键字列表，对象名包含列表中任一字符串则跳过
    */
    private List<String> notIncludeContent;

    /**
    * migrationType
    */
    private MigrationType migrationType;

    /**
    * 迁移方式，取值见 [MigrationMode](models.md#migrationmode) 枚举
    */
    private String migrationMode;

    /**
    * dailySchedule
    */
    private DailySchedule dailySchedule;

    /**
    * validationMethodConfig
    */
    private ValidationMethodConfig validationMethodConfig;

    /**
    * 执行任务的具名 Cloudflow Agent 名称，规则见下文「指定 Agent（agentName）」
    */
    private String agentName;

    public String getName() {
        return name;
    }

    public CreateMigrationTaskRequest setName(String name) {
        this.name = name;
        return this;
    }

    public Integer getScheduleStartTime() {
        return scheduleStartTime;
    }

    public CreateMigrationTaskRequest setScheduleStartTime(Integer scheduleStartTime) {
        this.scheduleStartTime = scheduleStartTime;
        return this;
    }

    public String getStrategy() {
        return strategy;
    }

    public CreateMigrationTaskRequest setStrategy(String strategy) {
        this.strategy = strategy;
        return this;
    }

    public SourceConfig getSourceConfig() {
        return sourceConfig;
    }

    public CreateMigrationTaskRequest setSourceConfig(SourceConfig sourceConfig) {
        this.sourceConfig = sourceConfig;
        return this;
    }

    public DestinationConfig getDestinationConfig() {
        return destinationConfig;
    }

    public CreateMigrationTaskRequest setDestinationConfig(DestinationConfig destinationConfig) {
        this.destinationConfig = destinationConfig;
        return this;
    }

    public Integer getQps() {
        return qps;
    }

    public CreateMigrationTaskRequest setQps(Integer qps) {
        this.qps = qps;
        return this;
    }

    public List<PerformanceSetting> getPerformanceSetting() {
        return performanceSetting;
    }

    public CreateMigrationTaskRequest setPerformanceSetting(List<PerformanceSetting> performanceSetting) {
        this.performanceSetting = performanceSetting;
        return this;
    }

    public List<String> getNotIncludeContent() {
        return notIncludeContent;
    }

    public CreateMigrationTaskRequest setNotIncludeContent(List<String> notIncludeContent) {
        this.notIncludeContent = notIncludeContent;
        return this;
    }

    public MigrationType getMigrationType() {
        return migrationType;
    }

    public CreateMigrationTaskRequest setMigrationType(MigrationType migrationType) {
        this.migrationType = migrationType;
        return this;
    }

    public String getMigrationMode() {
        return migrationMode;
    }

    public CreateMigrationTaskRequest setMigrationMode(String migrationMode) {
        this.migrationMode = migrationMode;
        return this;
    }

    public DailySchedule getDailySchedule() {
        return dailySchedule;
    }

    public CreateMigrationTaskRequest setDailySchedule(DailySchedule dailySchedule) {
        this.dailySchedule = dailySchedule;
        return this;
    }

    public ValidationMethodConfig getValidationMethodConfig() {
        return validationMethodConfig;
    }

    public CreateMigrationTaskRequest setValidationMethodConfig(ValidationMethodConfig validationMethodConfig) {
        this.validationMethodConfig = validationMethodConfig;
        return this;
    }

    public String getAgentName() {
        return agentName;
    }

    public CreateMigrationTaskRequest setAgentName(String agentName) {
        this.agentName = agentName;
        return this;
    }

}
