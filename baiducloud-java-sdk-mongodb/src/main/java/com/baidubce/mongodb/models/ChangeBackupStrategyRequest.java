package com.baidubce.mongodb.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ChangeBackupStrategyRequest extends BaseBceRequest {

    /**
    * dbInstanceId
    */
    @JsonIgnore
    private String dbInstanceId;

    /**
    * 自动备份状态。 [取值参考](/doc/MONGODB/s/7jwvy6oxh#autobackupenable)
    */
    private String autoBackupEnable;

    /**
    * 备份周期。 [取值参考](/doc/MONGODB/s/7jwvy6oxh#preferredbackupperiod)如需传入多个值，多个值用英文逗号（,）隔开
    */
    private String preferredBackupPeriod;

    /**
    * 备份时间。格式为HH:mmZ-HH:mmZ，时间范围限制为1小时
    */
    private String preferredBackupTime;

    /**
    * 备份生成方式。可以为"Physical"或"Snapshot"。
    */
    private String backupMethod;

    /**
    * 是否开启增量备份。0：关闭、1：开启,若要开启增量备份，必须开启自动备份（存量），即autoBackupEnable为“ON”
    */
    private Integer enableIncrementBackup;

    /**
    * 表示用于设置备份文件保留天数，默认7天；取值范围7~30
    */
    private Integer backupRetentionPeriod;

    /**
    * 表示用于设置增量备份文件保留天数，默认7天；取值范围7~30
    */
    private Integer incrBackupRetentionPeriod;

    public String getDbInstanceId() {
        return dbInstanceId;
    }

    public ChangeBackupStrategyRequest setDbInstanceId(String dbInstanceId) {
        this.dbInstanceId = dbInstanceId;
        return this;
    }

    public String getAutoBackupEnable() {
        return autoBackupEnable;
    }

    public ChangeBackupStrategyRequest setAutoBackupEnable(String autoBackupEnable) {
        this.autoBackupEnable = autoBackupEnable;
        return this;
    }

    public String getPreferredBackupPeriod() {
        return preferredBackupPeriod;
    }

    public ChangeBackupStrategyRequest setPreferredBackupPeriod(String preferredBackupPeriod) {
        this.preferredBackupPeriod = preferredBackupPeriod;
        return this;
    }

    public String getPreferredBackupTime() {
        return preferredBackupTime;
    }

    public ChangeBackupStrategyRequest setPreferredBackupTime(String preferredBackupTime) {
        this.preferredBackupTime = preferredBackupTime;
        return this;
    }

    public String getBackupMethod() {
        return backupMethod;
    }

    public ChangeBackupStrategyRequest setBackupMethod(String backupMethod) {
        this.backupMethod = backupMethod;
        return this;
    }

    public Integer getEnableIncrementBackup() {
        return enableIncrementBackup;
    }

    public ChangeBackupStrategyRequest setEnableIncrementBackup(Integer enableIncrementBackup) {
        this.enableIncrementBackup = enableIncrementBackup;
        return this;
    }

    public Integer getBackupRetentionPeriod() {
        return backupRetentionPeriod;
    }

    public ChangeBackupStrategyRequest setBackupRetentionPeriod(Integer backupRetentionPeriod) {
        this.backupRetentionPeriod = backupRetentionPeriod;
        return this;
    }

    public Integer getIncrBackupRetentionPeriod() {
        return incrBackupRetentionPeriod;
    }

    public ChangeBackupStrategyRequest setIncrBackupRetentionPeriod(Integer incrBackupRetentionPeriod) {
        this.incrBackupRetentionPeriod = incrBackupRetentionPeriod;
        return this;
    }

}
