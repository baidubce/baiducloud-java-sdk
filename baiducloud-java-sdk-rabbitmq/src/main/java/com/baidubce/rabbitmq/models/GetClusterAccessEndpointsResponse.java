package com.baidubce.rabbitmq.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class GetClusterAccessEndpointsResponse extends BaseBceResponse {

    /**
    * 集群的接入点列表。新建集群的接入点尚未就绪时，可能返回空数组，请稍后重试。
    */
    private List<AccessEndpoint> accessEndpoints;

    public List<AccessEndpoint> getAccessEndpoints() {
        return accessEndpoints;
    }

    public GetClusterAccessEndpointsResponse setAccessEndpoints(List<AccessEndpoint> accessEndpoints) {
        this.accessEndpoints = accessEndpoints;
        return this;
    }

    @Override
    public String toString() {
        return "GetClusterAccessEndpointsResponse{" + "accessEndpoints=" + accessEndpoints + "\n" + "}";
    }

}
