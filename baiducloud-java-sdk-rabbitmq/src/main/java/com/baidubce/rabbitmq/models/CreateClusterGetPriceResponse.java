package com.baidubce.rabbitmq.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class CreateClusterGetPriceResponse extends BaseBceResponse {

    /**
    * 整个集群的节点和磁盘费用，不含弹性公网 IP（EIP）费用。后付费返回 1 分钟的价格，预付费返回指定购买时长的总价。
    */
    private Double clusterPrice;

    public Double getClusterPrice() {
        return clusterPrice;
    }

    public CreateClusterGetPriceResponse setClusterPrice(Double clusterPrice) {
        this.clusterPrice = clusterPrice;
        return this;
    }

    @Override
    public String toString() {
        return "CreateClusterGetPriceResponse{" + "clusterPrice=" + clusterPrice + "\n" + "}";
    }

}
