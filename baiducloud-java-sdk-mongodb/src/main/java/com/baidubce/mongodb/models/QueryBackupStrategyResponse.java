package com.baidubce.mongodb.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class QueryBackupStrategyResponse extends BaseBceResponse {

    /**
    * 自动备份状态。 [取值参考](/doc/MONGODB/s/7jwvy6oxh#autobackupenable)
    */
    private String autoBackupEnable;

    /**
    * 备份周期。 [取值参考](/doc/MONGODB/s/7jwvy6oxh#preferredbackupperiod)。 如需传入多个值，多个值用英文逗号（,）隔开
    */
    private String preferredBackupPeriod;

    /**
    * 备份时间。格式为HH:mmZ-HH:mmZ。时间范围限制为1小时
    */
    private String preferredBackupTime;

    /**
    * 备份保留天数
    */
    private Integer backupRetentionPeriod;

    /**
    * 增量备份是否开启。0：未开启；1：已开启
    */
    private Integer enableIncrementBackup;

    /**
    * 备份生成方式。
    */
    private String backupMethod;

    /**
    * 表示用于设置增量备份文件保留天数
    */
    private Integer incrBackupRetentionPeriod;

    public String getAutoBackupEnable() {
        return autoBackupEnable;
    }

    public QueryBackupStrategyResponse setAutoBackupEnable(String autoBackupEnable) {
        this.autoBackupEnable = autoBackupEnable;
        return this;
    }

    public String getPreferredBackupPeriod() {
        return preferredBackupPeriod;
    }

    public QueryBackupStrategyResponse setPreferredBackupPeriod(String preferredBackupPeriod) {
        this.preferredBackupPeriod = preferredBackupPeriod;
        return this;
    }

    public String getPreferredBackupTime() {
        return preferredBackupTime;
    }

    public QueryBackupStrategyResponse setPreferredBackupTime(String preferredBackupTime) {
        this.preferredBackupTime = preferredBackupTime;
        return this;
    }

    public Integer getBackupRetentionPeriod() {
        return backupRetentionPeriod;
    }

    public QueryBackupStrategyResponse setBackupRetentionPeriod(Integer backupRetentionPeriod) {
        this.backupRetentionPeriod = backupRetentionPeriod;
        return this;
    }

    public Integer getEnableIncrementBackup() {
        return enableIncrementBackup;
    }

    public QueryBackupStrategyResponse setEnableIncrementBackup(Integer enableIncrementBackup) {
        this.enableIncrementBackup = enableIncrementBackup;
        return this;
    }

    public String getBackupMethod() {
        return backupMethod;
    }

    public QueryBackupStrategyResponse setBackupMethod(String backupMethod) {
        this.backupMethod = backupMethod;
        return this;
    }

    public Integer getIncrBackupRetentionPeriod() {
        return incrBackupRetentionPeriod;
    }

    public QueryBackupStrategyResponse setIncrBackupRetentionPeriod(Integer incrBackupRetentionPeriod) {
        this.incrBackupRetentionPeriod = incrBackupRetentionPeriod;
        return this;
    }

    @Override
    public String toString() {
        return "QueryBackupStrategyResponse{" + "autoBackupEnable=" + autoBackupEnable + "\n" + "preferredBackupPeriod=" + preferredBackupPeriod + "\n" + "preferredBackupTime="
                + preferredBackupTime + "\n" + "backupRetentionPeriod=" + backupRetentionPeriod + "\n" + "enableIncrementBackup=" + enableIncrementBackup + "\n" + "backupMethod="
                + backupMethod + "\n" + "incrBackupRetentionPeriod=" + incrBackupRetentionPeriod + "\n" + "}";
    }

}
