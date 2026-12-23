package com.baidubce.rabbitmq.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class GetClusterDetailResponse extends BaseBceResponse {

    /**
    * cluster
    */
    private ClusterDetail cluster;

    public ClusterDetail getCluster() {
        return cluster;
    }

    public GetClusterDetailResponse setCluster(ClusterDetail cluster) {
        this.cluster = cluster;
        return this;
    }

    @Override
    public String toString() {
        return "GetClusterDetailResponse{" + "cluster=" + cluster + "\n" + "}";
    }

}
