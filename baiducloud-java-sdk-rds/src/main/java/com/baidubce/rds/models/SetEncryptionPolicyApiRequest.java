package com.baidubce.rds.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class SetEncryptionPolicyApiRequest extends BaseBceRequest {

    /**
    * instanceId
    */
    @JsonIgnore
    private String instanceId;

    /**
    * backupPolicy
    */
    private UpdateEncryptPolicyRequest backupPolicy;

    public String getInstanceId() {
        return instanceId;
    }

    public SetEncryptionPolicyApiRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }

    public UpdateEncryptPolicyRequest getBackupPolicy() {
        return backupPolicy;
    }

    public SetEncryptionPolicyApiRequest setBackupPolicy(UpdateEncryptPolicyRequest backupPolicy) {
        this.backupPolicy = backupPolicy;
        return this;
    }

}
