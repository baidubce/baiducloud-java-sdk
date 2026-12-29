package com.baidubce.cce.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class GetClusterResponse extends BaseBceResponse {

    /**
    * cluster
    */
    private Cluster cluster;

    /**
    * 请求 ID，问题定位提供该 ID
    */
    private String requestID;

    public Cluster getCluster() {
        return cluster;
    }

    public GetClusterResponse setCluster(Cluster cluster) {
        this.cluster = cluster;
        return this;
    }

    public String getRequestID() {
        return requestID;
    }

    public GetClusterResponse setRequestID(String requestID) {
        this.requestID = requestID;
        return this;
    }

    @Override
    public String toString() {
        return "GetClusterResponse{" + "cluster=" + cluster + "\n" + "requestID=" + requestID + "\n" + "}";
    }

}
