package com.baidubce.mongodb.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class RemoveFromWhitelistRequest extends BaseBceRequest {

    /**
    * dbInstanceId
    */
    @JsonIgnore
    private String dbInstanceId;

    /**
    * 待删除的白名单IP列表
    */
    private List<String> securityIps;

    public String getDbInstanceId() {
        return dbInstanceId;
    }

    public RemoveFromWhitelistRequest setDbInstanceId(String dbInstanceId) {
        this.dbInstanceId = dbInstanceId;
        return this;
    }

    public List<String> getSecurityIps() {
        return securityIps;
    }

    public RemoveFromWhitelistRequest setSecurityIps(List<String> securityIps) {
        this.securityIps = securityIps;
        return this;
    }

}
