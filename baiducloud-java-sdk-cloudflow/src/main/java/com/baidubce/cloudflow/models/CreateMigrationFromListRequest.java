package com.baidubce.cloudflow.models;

import com.baidubce.common.BaseBceRequest;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class CreateMigrationFromListRequest extends BaseBceRequest {

    /**
    * 任务名称
    */
    private String name;

    /**
    * 计划开始时间（Unix时间戳，秒）。支持的格式见[创建迁移任务](create_migration_task.md)「参数格式说明」
    */
    private Integer scheduleStartTime;

    /**
    * 迁移策略，取值见 [MigrationStrategy](models.md#migrationstrategy) 枚举
    */
    private String strategy;

    /**
    * sourceConfig
    */
    private ListSourceConfig sourceConfig;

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
    * 迁移报告输出位置（目标端前缀）
    */
    private String reportLocation;

    /**
    * 执行任务的具名 Cloudflow Agent 名称，规则同[创建迁移任务](create_migration_task.md)「指定 Agent（agentName）」
    */
    private String agentName;

    public String getName() {
        return name;
    }

    public CreateMigrationFromListRequest setName(String name) {
        this.name = name;
        return this;
    }

    public Integer getScheduleStartTime() {
        return scheduleStartTime;
    }

    public CreateMigrationFromListRequest setScheduleStartTime(Integer scheduleStartTime) {
        this.scheduleStartTime = scheduleStartTime;
        return this;
    }

    public String getStrategy() {
        return strategy;
    }

    public CreateMigrationFromListRequest setStrategy(String strategy) {
        this.strategy = strategy;
        return this;
    }

    public ListSourceConfig getSourceConfig() {
        return sourceConfig;
    }

    public CreateMigrationFromListRequest setSourceConfig(ListSourceConfig sourceConfig) {
        this.sourceConfig = sourceConfig;
        return this;
    }

    public DestinationConfig getDestinationConfig() {
        return destinationConfig;
    }

    public CreateMigrationFromListRequest setDestinationConfig(DestinationConfig destinationConfig) {
        this.destinationConfig = destinationConfig;
        return this;
    }

    public Integer getQps() {
        return qps;
    }

    public CreateMigrationFromListRequest setQps(Integer qps) {
        this.qps = qps;
        return this;
    }

    public List<PerformanceSetting> getPerformanceSetting() {
        return performanceSetting;
    }

    public CreateMigrationFromListRequest setPerformanceSetting(List<PerformanceSetting> performanceSetting) {
        this.performanceSetting = performanceSetting;
        return this;
    }

    public MigrationType getMigrationType() {
        return migrationType;
    }

    public CreateMigrationFromListRequest setMigrationType(MigrationType migrationType) {
        this.migrationType = migrationType;
        return this;
    }

    public String getMigrationMode() {
        return migrationMode;
    }

    public CreateMigrationFromListRequest setMigrationMode(String migrationMode) {
        this.migrationMode = migrationMode;
        return this;
    }

    public DailySchedule getDailySchedule() {
        return dailySchedule;
    }

    public CreateMigrationFromListRequest setDailySchedule(DailySchedule dailySchedule) {
        this.dailySchedule = dailySchedule;
        return this;
    }

    public ValidationMethodConfig getValidationMethodConfig() {
        return validationMethodConfig;
    }

    public CreateMigrationFromListRequest setValidationMethodConfig(ValidationMethodConfig validationMethodConfig) {
        this.validationMethodConfig = validationMethodConfig;
        return this;
    }

    public String getReportLocation() {
        return reportLocation;
    }

    public CreateMigrationFromListRequest setReportLocation(String reportLocation) {
        this.reportLocation = reportLocation;
        return this;
    }

    public String getAgentName() {
        return agentName;
    }

    public CreateMigrationFromListRequest setAgentName(String agentName) {
        this.agentName = agentName;
        return this;
    }

}
