package com.baidubce.mongodb.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ChangeBackupNotesRequest extends BaseBceRequest {

    /**
    * dbInstanceId
    */
    @JsonIgnore
    private String dbInstanceId;

    /**
    * backupId
    */
    @JsonIgnore
    private String backupId;

    /**
    * 备份备注
    */
    private String backupDescription;

    public String getDbInstanceId() {
        return dbInstanceId;
    }

    public ChangeBackupNotesRequest setDbInstanceId(String dbInstanceId) {
        this.dbInstanceId = dbInstanceId;
        return this;
    }

    public String getBackupId() {
        return backupId;
    }

    public ChangeBackupNotesRequest setBackupId(String backupId) {
        this.backupId = backupId;
        return this;
    }

    public String getBackupDescription() {
        return backupDescription;
    }

    public ChangeBackupNotesRequest setBackupDescription(String backupDescription) {
        this.backupDescription = backupDescription;
        return this;
    }

}
