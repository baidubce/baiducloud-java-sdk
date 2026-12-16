package com.baidubce.mongodb.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class RestartMultipleInstancesRequest extends BaseBceRequest {

    /**
    * dbInstanceIds
    */
    @JsonIgnore
    private List dbInstanceIds;

    public List getDbInstanceIds() {
        return dbInstanceIds;
    }

    public RestartMultipleInstancesRequest setDbInstanceIds(List dbInstanceIds) {
        this.dbInstanceIds = dbInstanceIds;
        return this;
    }

}
