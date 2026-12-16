package com.baidubce.mongodb.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class CreateShardSetInstanceResponse extends BaseBceResponse {

    /**
    * dbInstanceSimpleModels
    */
    private DbInstanceSimpleModel dbInstanceSimpleModels;

    public DbInstanceSimpleModel getDbInstanceSimpleModels() {
        return dbInstanceSimpleModels;
    }

    public CreateShardSetInstanceResponse setDbInstanceSimpleModels(DbInstanceSimpleModel dbInstanceSimpleModels) {
        this.dbInstanceSimpleModels = dbInstanceSimpleModels;
        return this;
    }

    @Override
    public String toString() {
        return "CreateShardSetInstanceResponse{" + "dbInstanceSimpleModels=" + dbInstanceSimpleModels + "\n" + "}";
    }

}
