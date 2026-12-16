package com.baidubce.mongodb.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ChangeInstanceNameRequest extends BaseBceRequest {

    /**
    * dbInstanceId
    */
    @JsonIgnore
    private String dbInstanceId;

    /**
    * 实例名，要求： 1）支持大小写字母、数字、汉字以及-\_ /.等特殊字符，必须以字母开头； 2）长度限制为1~65。
    */
    private String dbInstanceName;

    public String getDbInstanceId() {
        return dbInstanceId;
    }

    public ChangeInstanceNameRequest setDbInstanceId(String dbInstanceId) {
        this.dbInstanceId = dbInstanceId;
        return this;
    }

    public String getDbInstanceName() {
        return dbInstanceName;
    }

    public ChangeInstanceNameRequest setDbInstanceName(String dbInstanceName) {
        this.dbInstanceName = dbInstanceName;
        return this;
    }

}
