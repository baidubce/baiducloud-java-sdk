package com.baidubce.mongodb.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class WhitelistAdditionRequest extends BaseBceRequest {

    /**
    * dbInstanceId
    */
    @JsonIgnore
    private String dbInstanceId;

    /**
    * 待添加的白名单IP列表。
    */
    private List<String> securityIps;

    public String getDbInstanceId() {
        return dbInstanceId;
    }

    public WhitelistAdditionRequest setDbInstanceId(String dbInstanceId) {
        this.dbInstanceId = dbInstanceId;
        return this;
    }

    public List<String> getSecurityIps() {
        return securityIps;
    }

    public WhitelistAdditionRequest setSecurityIps(List<String> securityIps) {
        this.securityIps = securityIps;
        return this;
    }

}
