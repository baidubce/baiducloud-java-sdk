package com.baidubce.mongodb.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class UpdateWhitelistGroupingRequest extends BaseBceRequest {

    /**
    * instanceId
    */
    @JsonIgnore
    private String instanceId;

    /**
    * uuid
    */
    @JsonIgnore
    private String uuid;

    /**
    * 更新后的分组名称。
    */
    private String name;

    /**
    * 更新后的完整 IP 列表；传空数组表示清空分组 IP。
    */
    private List<String> ips;

    public String getInstanceId() {
        return instanceId;
    }

    public UpdateWhitelistGroupingRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }

    public String getUuid() {
        return uuid;
    }

    public UpdateWhitelistGroupingRequest setUuid(String uuid) {
        this.uuid = uuid;
        return this;
    }

    public String getName() {
        return name;
    }

    public UpdateWhitelistGroupingRequest setName(String name) {
        this.name = name;
        return this;
    }

    public List<String> getIps() {
        return ips;
    }

    public UpdateWhitelistGroupingRequest setIps(List<String> ips) {
        this.ips = ips;
        return this;
    }

}
