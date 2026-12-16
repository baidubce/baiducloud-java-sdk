package com.baidubce.mongodb.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class RemoveFromRecycleBinRequest extends BaseBceRequest {

    /**
    * dbInstanceIds
    */
    @JsonIgnore
    private String dbInstanceIds;

    public String getDbInstanceIds() {
        return dbInstanceIds;
    }

    public RemoveFromRecycleBinRequest setDbInstanceIds(String dbInstanceIds) {
        this.dbInstanceIds = dbInstanceIds;
        return this;
    }

}
