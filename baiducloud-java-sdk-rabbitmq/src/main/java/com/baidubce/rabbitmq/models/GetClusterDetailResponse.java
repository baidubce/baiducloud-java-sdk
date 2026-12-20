package com.baidubce.rabbitmq.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class GetClusterDetailResponse extends BaseBceResponse {

    /**
    * 集群详情。部分可选字段在没有对应信息时省略。
    */
    private Object cluster;

    public Object getCluster() {
        return cluster;
    }

    public GetClusterDetailResponse setCluster(Object cluster) {
        this.cluster = cluster;
        return this;
    }

    @Override
    public String toString() {
        return "GetClusterDetailResponse{" + "cluster=" + cluster + "\n" + "}";
    }

}
