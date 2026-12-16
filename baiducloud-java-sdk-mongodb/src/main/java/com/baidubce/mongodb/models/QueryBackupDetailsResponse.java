package com.baidubce.mongodb.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class QueryBackupDetailsResponse extends BaseBceResponse {

    /**
    * 备份ID
    */
    private String backupId;

    /**
    * 备份大小。单位Byte
    */
    private String backupSize;

    /**
    * 备份方式，[取值参考](/doc/MONGODB/s/7jwvy6oxh#backupmethod)
    */
    private String backupMethod;

    /**
    * 备份模式，[取值参考](/doc/MONGODB/s/7jwvy6oxh#backupmode)
    */
    private String bakupMode;

    /**
    * 备份类型，[取值参考](/doc/MONGODB/s/7jwvy6oxh#backuptype)
    */
    private String backupType;

    /**
    * 备份状态，[取值参考](/doc/MONGODB/s/7jwvy6oxh#backupstatus)
    */
    private String backupStatus;

    /**
    * 备份开始时间
    */
    private String backupStartTime;

    /**
    * 备份结束时间
    */
    private String backupEndTime;

    /**
    * 备份下载地址
    */
    private String downloadUrl;

    /**
    * 下载地址过期时间。单位s
    */
    private String downloadExpires;

    /**
    * 备份详情
    */
    private String backupDescription;

    public String getBackupId() {
        return backupId;
    }

    public QueryBackupDetailsResponse setBackupId(String backupId) {
        this.backupId = backupId;
        return this;
    }

    public String getBackupSize() {
        return backupSize;
    }

    public QueryBackupDetailsResponse setBackupSize(String backupSize) {
        this.backupSize = backupSize;
        return this;
    }

    public String getBackupMethod() {
        return backupMethod;
    }

    public QueryBackupDetailsResponse setBackupMethod(String backupMethod) {
        this.backupMethod = backupMethod;
        return this;
    }

    public String getBakupMode() {
        return bakupMode;
    }

    public QueryBackupDetailsResponse setBakupMode(String bakupMode) {
        this.bakupMode = bakupMode;
        return this;
    }

    public String getBackupType() {
        return backupType;
    }

    public QueryBackupDetailsResponse setBackupType(String backupType) {
        this.backupType = backupType;
        return this;
    }

    public String getBackupStatus() {
        return backupStatus;
    }

    public QueryBackupDetailsResponse setBackupStatus(String backupStatus) {
        this.backupStatus = backupStatus;
        return this;
    }

    public String getBackupStartTime() {
        return backupStartTime;
    }

    public QueryBackupDetailsResponse setBackupStartTime(String backupStartTime) {
        this.backupStartTime = backupStartTime;
        return this;
    }

    public String getBackupEndTime() {
        return backupEndTime;
    }

    public QueryBackupDetailsResponse setBackupEndTime(String backupEndTime) {
        this.backupEndTime = backupEndTime;
        return this;
    }

    public String getDownloadUrl() {
        return downloadUrl;
    }

    public QueryBackupDetailsResponse setDownloadUrl(String downloadUrl) {
        this.downloadUrl = downloadUrl;
        return this;
    }

    public String getDownloadExpires() {
        return downloadExpires;
    }

    public QueryBackupDetailsResponse setDownloadExpires(String downloadExpires) {
        this.downloadExpires = downloadExpires;
        return this;
    }

    public String getBackupDescription() {
        return backupDescription;
    }

    public QueryBackupDetailsResponse setBackupDescription(String backupDescription) {
        this.backupDescription = backupDescription;
        return this;
    }

    @Override
    public String toString() {
        return "QueryBackupDetailsResponse{" + "backupId=" + backupId + "\n" + "backupSize=" + backupSize + "\n" + "backupMethod=" + backupMethod + "\n" + "bakupMode=" + bakupMode
                + "\n" + "backupType=" + backupType + "\n" + "backupStatus=" + backupStatus + "\n" + "backupStartTime=" + backupStartTime + "\n" + "backupEndTime=" + backupEndTime
                + "\n" + "downloadUrl=" + downloadUrl + "\n" + "downloadExpires=" + downloadExpires + "\n" + "backupDescription=" + backupDescription + "\n" + "}";
    }

}
