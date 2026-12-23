package com.baidubce.rabbitmq.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class IncreaseBrokerCountRequest extends BaseBceRequest {

    /**
    * clusterId
    */
    @JsonIgnore
    private String clusterId;

    /**
    * 扩容后的节点总数，须为大于当前节点数的奇数。可选范围以当前地域为准。
    */
    private Integer numberOfBrokerNodes;

    /**
    * 本次变更使用的代金券 ID 列表。不使用代金券时可省略。
    */
    private List<String> couponIds;

    /**
    * 是否自动支付本次预付费变更订单，默认值为 `false`。如有待支付金额且未开启自动支付，请及时完成支付。
    */
    private Boolean isAutoPay;

    public String getClusterId() {
        return clusterId;
    }

    public IncreaseBrokerCountRequest setClusterId(String clusterId) {
        this.clusterId = clusterId;
        return this;
    }

    public Integer getNumberOfBrokerNodes() {
        return numberOfBrokerNodes;
    }

    public IncreaseBrokerCountRequest setNumberOfBrokerNodes(Integer numberOfBrokerNodes) {
        this.numberOfBrokerNodes = numberOfBrokerNodes;
        return this;
    }

    public List<String> getCouponIds() {
        return couponIds;
    }

    public IncreaseBrokerCountRequest setCouponIds(List<String> couponIds) {
        this.couponIds = couponIds;
        return this;
    }

    public Boolean getIsAutoPay() {
        return isAutoPay;
    }

    public IncreaseBrokerCountRequest setIsAutoPay(Boolean isAutoPay) {
        this.isAutoPay = isAutoPay;
        return this;
    }

}
