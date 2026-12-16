package com.baidubce.mongodb.models;

import com.baidubce.common.BaseBceRequest;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class RestoreTheDatabaseTableToANewInstanceRequest extends BaseBceRequest {

    /**
    * 源实例 ID。
    */
    private String srcDbInstanceId;

    /**
    * 源实例所在地域。
    */
    private String srcRegion;

    /**
    * 恢复时间点，与 **backupId** 二选一。
    */
    private String restoreTime;

    /**
    * 备份集 ID，与 **restoreTime** 二选一。
    */
    private String backupId;

    /**
    * 是否开启库表恢复，固定为 **true**。
    */
    private Boolean tableRestore;

    /**
    * 待恢复的数据库或集合信息。
    */
    private List<TableRestoreItem> tableRestoreParams;

    public String getSrcDbInstanceId() {
        return srcDbInstanceId;
    }

    public RestoreTheDatabaseTableToANewInstanceRequest setSrcDbInstanceId(String srcDbInstanceId) {
        this.srcDbInstanceId = srcDbInstanceId;
        return this;
    }

    public String getSrcRegion() {
        return srcRegion;
    }

    public RestoreTheDatabaseTableToANewInstanceRequest setSrcRegion(String srcRegion) {
        this.srcRegion = srcRegion;
        return this;
    }

    public String getRestoreTime() {
        return restoreTime;
    }

    public RestoreTheDatabaseTableToANewInstanceRequest setRestoreTime(String restoreTime) {
        this.restoreTime = restoreTime;
        return this;
    }

    public String getBackupId() {
        return backupId;
    }

    public RestoreTheDatabaseTableToANewInstanceRequest setBackupId(String backupId) {
        this.backupId = backupId;
        return this;
    }

    public Boolean getTableRestore() {
        return tableRestore;
    }

    public RestoreTheDatabaseTableToANewInstanceRequest setTableRestore(Boolean tableRestore) {
        this.tableRestore = tableRestore;
        return this;
    }

    public List<TableRestoreItem> getTableRestoreParams() {
        return tableRestoreParams;
    }

    public RestoreTheDatabaseTableToANewInstanceRequest setTableRestoreParams(List<TableRestoreItem> tableRestoreParams) {
        this.tableRestoreParams = tableRestoreParams;
        return this;
    }

}
