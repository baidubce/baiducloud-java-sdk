package com.baidubce.mongodb.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DeleteBackupRequest extends BaseBceRequest {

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

    public String getDbInstanceId() {
        return dbInstanceId;
    }

    public DeleteBackupRequest setDbInstanceId(String dbInstanceId) {
        this.dbInstanceId = dbInstanceId;
        return this;
    }

    public String getBackupId() {
        return backupId;
    }

    public DeleteBackupRequest setBackupId(String backupId) {
        this.backupId = backupId;
        return this;
    }

}
