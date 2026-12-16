package com.baidubce.mongodb.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class CheckTheWhitelistResponse extends BaseBceResponse {

    /**
    * 白名单分组列表
    */
    private List<String> securityIps;

    public List<String> getSecurityIps() {
        return securityIps;
    }

    public CheckTheWhitelistResponse setSecurityIps(List<String> securityIps) {
        this.securityIps = securityIps;
        return this;
    }

    @Override
    public String toString() {
        return "CheckTheWhitelistResponse{" + "securityIps=" + securityIps + "\n" + "}";
    }

}
