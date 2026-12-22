package com.baidubce.rabbitmq.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class SwitchClusterPublicAccessRequest extends BaseBceRequest {

    /**
    * clusterId
    */
    @JsonIgnore
    private String clusterId;

    /**
    * `true` 表示开启公网，`false` 表示关闭公网。
    */
    private Boolean publicIpEnabled;

    public String getClusterId() {
        return clusterId;
    }

    public SwitchClusterPublicAccessRequest setClusterId(String clusterId) {
        this.clusterId = clusterId;
        return this;
    }

    public Boolean getPublicIpEnabled() {
        return publicIpEnabled;
    }

    public SwitchClusterPublicAccessRequest setPublicIpEnabled(Boolean publicIpEnabled) {
        this.publicIpEnabled = publicIpEnabled;
        return this;
    }

}
