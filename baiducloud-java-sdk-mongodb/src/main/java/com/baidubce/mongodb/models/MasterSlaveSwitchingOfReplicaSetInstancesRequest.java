package com.baidubce.mongodb.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class MasterSlaveSwitchingOfReplicaSetInstancesRequest extends BaseBceRequest {

    /**
    * dbInstanceId
    */
    @JsonIgnore
    private String dbInstanceId;

    public String getDbInstanceId() {
        return dbInstanceId;
    }

    public MasterSlaveSwitchingOfReplicaSetInstancesRequest setDbInstanceId(String dbInstanceId) {
        this.dbInstanceId = dbInstanceId;
        return this;
    }

}
