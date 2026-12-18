package com.baidubce.rocketmq.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class CreateClusterResponse extends BaseBceResponse {

    /**
    * 请求 ID。
    */
    private String requestId;

    /**
    * 集群 ID。
    */
    private String clusterId;

    public String getRequestId() {
        return requestId;
    }

    public CreateClusterResponse setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }

    public String getClusterId() {
        return clusterId;
    }

    public CreateClusterResponse setClusterId(String clusterId) {
        this.clusterId = clusterId;
        return this;
    }

    @Override
    public String toString() {
        return "CreateClusterResponse{" + "requestId=" + requestId + "\n" + "clusterId=" + clusterId + "\n" + "}";
    }

}
