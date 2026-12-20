package com.baidubce.rabbitmq.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class CreateClusterResponse extends BaseBceResponse {

    /**
    * 新创建的集群 ID。可调用[获取集群详情](获取集群详情.md)查看部署进度。
    */
    private String clusterId;

    public String getClusterId() {
        return clusterId;
    }

    public CreateClusterResponse setClusterId(String clusterId) {
        this.clusterId = clusterId;
        return this;
    }

    @Override
    public String toString() {
        return "CreateClusterResponse{" + "clusterId=" + clusterId + "\n" + "}";
    }

}
