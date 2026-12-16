package com.baidubce.mongodb.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class CreateBackupResponse extends BaseBceResponse {

    /**
    * 创建的备份ID
    */
    private String backupId;

    public String getBackupId() {
        return backupId;
    }

    public CreateBackupResponse setBackupId(String backupId) {
        this.backupId = backupId;
        return this;
    }

    @Override
    public String toString() {
        return "CreateBackupResponse{" + "backupId=" + backupId + "\n" + "}";
    }

}
