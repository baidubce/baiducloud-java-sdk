package com.baidubce.mongodb.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class BackupModel {
    /**
     * 
     */
    private String backupDescription;

    /**
     * 
     */
    private String backupEndTime;

    /**
     * 
     */
    private String backupId;

    /**
     * 
     */
    private String backupMethod;

    /**
     * 
     */
    private String backupMode;

    /**
     * 
     */
    private Integer backupSize;

    /**
     * 
     */
    private String backupStartTime;

    /**
     * 
     */
    private String backupStatus;

    /**
     * 
     */
    private String backupType;

    public BackupModel setBackupDescription(String backupDescription) {
        this.backupDescription = backupDescription;
        return this;
    }

    public String getBackupDescription() {
        return this.backupDescription;
    }

    public BackupModel setBackupEndTime(String backupEndTime) {
        this.backupEndTime = backupEndTime;
        return this;
    }

    public String getBackupEndTime() {
        return this.backupEndTime;
    }

    public BackupModel setBackupId(String backupId) {
        this.backupId = backupId;
        return this;
    }

    public String getBackupId() {
        return this.backupId;
    }

    public BackupModel setBackupMethod(String backupMethod) {
        this.backupMethod = backupMethod;
        return this;
    }

    public String getBackupMethod() {
        return this.backupMethod;
    }

    public BackupModel setBackupMode(String backupMode) {
        this.backupMode = backupMode;
        return this;
    }

    public String getBackupMode() {
        return this.backupMode;
    }

    public BackupModel setBackupSize(Integer backupSize) {
        this.backupSize = backupSize;
        return this;
    }

    public Integer getBackupSize() {
        return this.backupSize;
    }

    public BackupModel setBackupStartTime(String backupStartTime) {
        this.backupStartTime = backupStartTime;
        return this;
    }

    public String getBackupStartTime() {
        return this.backupStartTime;
    }

    public BackupModel setBackupStatus(String backupStatus) {
        this.backupStatus = backupStatus;
        return this;
    }

    public String getBackupStatus() {
        return this.backupStatus;
    }

    public BackupModel setBackupType(String backupType) {
        this.backupType = backupType;
        return this;
    }

    public String getBackupType() {
        return this.backupType;
    }

    @Override
    public String toString() {
        return "BackupModel{" + "backupDescription=" + backupDescription + "\n" + "backupEndTime=" + backupEndTime + "\n" + "backupId=" + backupId + "\n" + "backupMethod="
                + backupMethod + "\n" + "backupMode=" + backupMode + "\n" + "backupSize=" + backupSize + "\n" + "backupStartTime=" + backupStartTime + "\n" + "backupStatus="
                + backupStatus + "\n" + "backupType=" + backupType + "\n" + "}";
    }

}