package com.baidubce.cce.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ListClustersResponse extends BaseBceResponse {

    /**
    * clusterPage
    */
    private ClusterPage clusterPage;

    /**
    * 请求 ID，问题定位提供该 ID
    */
    private String requestID;

    public ClusterPage getClusterPage() {
        return clusterPage;
    }

    public ListClustersResponse setClusterPage(ClusterPage clusterPage) {
        this.clusterPage = clusterPage;
        return this;
    }

    public String getRequestID() {
        return requestID;
    }

    public ListClustersResponse setRequestID(String requestID) {
        this.requestID = requestID;
        return this;
    }

    @Override
    public String toString() {
        return "ListClustersResponse{" + "clusterPage=" + clusterPage + "\n" + "requestID=" + requestID + "\n" + "}";
    }

}
