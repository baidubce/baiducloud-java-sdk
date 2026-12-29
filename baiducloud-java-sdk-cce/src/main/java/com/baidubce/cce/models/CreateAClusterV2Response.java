package com.baidubce.cce.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class CreateAClusterV2Response extends BaseBceResponse {

    /**
    * 集群 ID
    */
    private String clusterID;

    /**
    * 请求 ID，问题定位提供该 ID
    */
    private String requestID;

    public String getClusterID() {
        return clusterID;
    }

    public CreateAClusterV2Response setClusterID(String clusterID) {
        this.clusterID = clusterID;
        return this;
    }

    public String getRequestID() {
        return requestID;
    }

    public CreateAClusterV2Response setRequestID(String requestID) {
        this.requestID = requestID;
        return this;
    }

    @Override
    public String toString() {
        return "CreateAClusterV2Response{" + "clusterID=" + clusterID + "\n" + "requestID=" + requestID + "\n" + "}";
    }

}
