package com.baidubce.mongodb.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class CreateBackupRequest extends BaseBceRequest {

    /**
    * dbInstanceId
    */
    @JsonIgnore
    private String dbInstanceId;

    /**
    * 备份方式。[取值参考](/doc/MONGODB/s/7jwvy6oxh#backupmethod)
    */
    private String backupMethod;

    /**
    * 备份备注信息
    */
    private String backupDescription;

    public String getDbInstanceId() {
        return dbInstanceId;
    }

    public CreateBackupRequest setDbInstanceId(String dbInstanceId) {
        this.dbInstanceId = dbInstanceId;
        return this;
    }

    public String getBackupMethod() {
        return backupMethod;
    }

    public CreateBackupRequest setBackupMethod(String backupMethod) {
        this.backupMethod = backupMethod;
        return this;
    }

    public String getBackupDescription() {
        return backupDescription;
    }

    public CreateBackupRequest setBackupDescription(String backupDescription) {
        this.backupDescription = backupDescription;
        return this;
    }

}
