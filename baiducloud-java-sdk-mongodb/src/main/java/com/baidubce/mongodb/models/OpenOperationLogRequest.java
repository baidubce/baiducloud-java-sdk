package com.baidubce.mongodb.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class OpenOperationLogRequest extends BaseBceRequest {

    /**
    * dbInstanceId
    */
    @JsonIgnore
    private String dbInstanceId;

    /**
    * 日志服务类型。默认为“running”, 即运行日志
    */
    private String type;

    public String getDbInstanceId() {
        return dbInstanceId;
    }

    public OpenOperationLogRequest setDbInstanceId(String dbInstanceId) {
        this.dbInstanceId = dbInstanceId;
        return this;
    }

    public String getType() {
        return type;
    }

    public OpenOperationLogRequest setType(String type) {
        this.type = type;
        return this;
    }

}
