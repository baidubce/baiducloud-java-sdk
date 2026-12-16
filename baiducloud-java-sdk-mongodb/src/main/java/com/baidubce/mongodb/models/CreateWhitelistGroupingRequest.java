package com.baidubce.mongodb.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class CreateWhitelistGroupingRequest extends BaseBceRequest {

    /**
    * instanceId
    */
    @JsonIgnore
    private String instanceId;

    /**
    * 分组名称，例如“测试分组”“生产分组”。
    */
    private String name;

    /**
    * IP 地址列表，支持 IPv4 和 CIDR 网段。
    */
    private List<String> ips;

    public String getInstanceId() {
        return instanceId;
    }

    public CreateWhitelistGroupingRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }

    public String getName() {
        return name;
    }

    public CreateWhitelistGroupingRequest setName(String name) {
        this.name = name;
        return this;
    }

    public List<String> getIps() {
        return ips;
    }

    public CreateWhitelistGroupingRequest setIps(List<String> ips) {
        this.ips = ips;
        return this;
    }

}
