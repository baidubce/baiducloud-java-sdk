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
    * 扩容后的节点总数。必须为大于当前节点数的奇数，取值范围以当前地域的配置为准。
    */
    private Integer numberOfBrokerNodes;

    /**
    * 代金券 ID 列表。若使用代金券，请指定可用于本次变更的代金券。
    */
    private List<String> couponIds;

    /**
    * 是否自动支付。默认为 `false`。如需手动支付，请及时完成订单支付。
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
