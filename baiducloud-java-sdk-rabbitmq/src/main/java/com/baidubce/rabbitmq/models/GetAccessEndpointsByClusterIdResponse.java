package com.baidubce.rabbitmq.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class GetAccessEndpointsByClusterIdResponse extends BaseBceResponse {

    /**
    * 集群的接入点列表。新建集群尚未生成认证信息时返回空数组。
    */
    private List<Object> accessEndpoints;

    public List<Object> getAccessEndpoints() {
        return accessEndpoints;
    }

    public GetAccessEndpointsByClusterIdResponse setAccessEndpoints(List<Object> accessEndpoints) {
        this.accessEndpoints = accessEndpoints;
        return this;
    }

    @Override
    public String toString() {
        return "GetAccessEndpointsByClusterIdResponse{" + "accessEndpoints=" + accessEndpoints + "\n" + "}";
    }

}
