package com.baidubce.rabbitmq.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ExpandBrokerDiskCapacityRequest extends BaseBceRequest {

    /**
    * clusterId
    */
    @JsonIgnore
    private String clusterId;

    /**
    * 扩容后每个节点的单盘容量，单位为 GB。必须大于当前容量，范围为 100～32000 GB，且不能超过所在地域的可用上限。
    */
    private Integer storageSize;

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

    public ExpandBrokerDiskCapacityRequest setClusterId(String clusterId) {
        this.clusterId = clusterId;
        return this;
    }

    public Integer getStorageSize() {
        return storageSize;
    }

    public ExpandBrokerDiskCapacityRequest setStorageSize(Integer storageSize) {
        this.storageSize = storageSize;
        return this;
    }

    public List<String> getCouponIds() {
        return couponIds;
    }

    public ExpandBrokerDiskCapacityRequest setCouponIds(List<String> couponIds) {
        this.couponIds = couponIds;
        return this;
    }

    public Boolean getIsAutoPay() {
        return isAutoPay;
    }

    public ExpandBrokerDiskCapacityRequest setIsAutoPay(Boolean isAutoPay) {
        this.isAutoPay = isAutoPay;
        return this;
    }

}
