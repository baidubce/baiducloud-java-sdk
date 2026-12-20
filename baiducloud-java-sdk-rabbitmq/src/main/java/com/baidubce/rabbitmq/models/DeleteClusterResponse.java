package com.baidubce.rabbitmq.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DeleteClusterResponse extends BaseBceResponse {

    /**
    * 已受理删除请求的集群 ID，与请求路径中的 ID 一致。
    */
    private String clusterId;

    public String getClusterId() {
        return clusterId;
    }

    public DeleteClusterResponse setClusterId(String clusterId) {
        this.clusterId = clusterId;
        return this;
    }

    @Override
    public String toString() {
        return "DeleteClusterResponse{" + "clusterId=" + clusterId + "\n" + "}";
    }

}
