package com.baidubce.mongodb.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class QueryBackupDetailsRequest extends BaseBceRequest {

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

    public QueryBackupDetailsRequest setDbInstanceId(String dbInstanceId) {
        this.dbInstanceId = dbInstanceId;
        return this;
    }

    public String getBackupId() {
        return backupId;
    }

    public QueryBackupDetailsRequest setBackupId(String backupId) {
        this.backupId = backupId;
        return this;
    }

}
