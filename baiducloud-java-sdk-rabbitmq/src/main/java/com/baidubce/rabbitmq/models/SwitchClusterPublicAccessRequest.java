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
    * 是否开启公网访问。`true` 表示开启，`false` 表示关闭。
    */
    private Boolean publicAccessEnabled;

    public String getClusterId() {
        return clusterId;
    }

    public SwitchClusterPublicAccessRequest setClusterId(String clusterId) {
        this.clusterId = clusterId;
        return this;
    }

    public Boolean getPublicAccessEnabled() {
        return publicAccessEnabled;
    }

    public SwitchClusterPublicAccessRequest setPublicAccessEnabled(Boolean publicAccessEnabled) {
        this.publicAccessEnabled = publicAccessEnabled;
        return this;
    }

}
