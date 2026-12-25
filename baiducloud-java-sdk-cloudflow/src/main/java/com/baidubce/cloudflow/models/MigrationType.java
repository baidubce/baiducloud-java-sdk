package com.baidubce.cloudflow.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class MigrationType {
    /**
     * 迁移类型，取值见 [MigrationTypeValue](#migrationtypevalue) 枚举
     */
    private String type;

    /**
     * 增量扫描间隔（小时）。仅增量迁移时有效
     */
    private Integer increaseScanIntervalInHours;

    /**
     * 增量迁移次数。0表示不限次数
     */
    private Integer increaseTimes;

    public MigrationType setType(String type) {
        this.type = type;
        return this;
    }

    public String getType() {
        return this.type;
    }

    public MigrationType setIncreaseScanIntervalInHours(Integer increaseScanIntervalInHours) {
        this.increaseScanIntervalInHours = increaseScanIntervalInHours;
        return this;
    }

    public Integer getIncreaseScanIntervalInHours() {
        return this.increaseScanIntervalInHours;
    }

    public MigrationType setIncreaseTimes(Integer increaseTimes) {
        this.increaseTimes = increaseTimes;
        return this;
    }

    public Integer getIncreaseTimes() {
        return this.increaseTimes;
    }

    @Override
    public String toString() {
        return "MigrationType{" + "type=" + type + "\n" + "increaseScanIntervalInHours=" + increaseScanIntervalInHours + "\n" + "increaseTimes=" + increaseTimes + "\n" + "}";
    }

}