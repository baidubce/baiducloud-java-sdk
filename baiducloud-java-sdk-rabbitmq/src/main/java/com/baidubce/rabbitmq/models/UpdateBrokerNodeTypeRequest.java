package com.baidubce.rabbitmq.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class UpdateBrokerNodeTypeRequest extends BaseBceRequest {

    /**
    * clusterId
    */
    @JsonIgnore
    private String clusterId;

    /**
    * 目标节点规格全名，例如 `rabbitmq.c4.c4m8`。名称包含三段字母或数字，以英文句点分隔。目标规格须在当前地域在售、在账号可用范围内、与当前机型兼容且不同于当前规格。
    */
    private String nodeType;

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

    public UpdateBrokerNodeTypeRequest setClusterId(String clusterId) {
        this.clusterId = clusterId;
        return this;
    }

    public String getNodeType() {
        return nodeType;
    }

    public UpdateBrokerNodeTypeRequest setNodeType(String nodeType) {
        this.nodeType = nodeType;
        return this;
    }

    public List<String> getCouponIds() {
        return couponIds;
    }

    public UpdateBrokerNodeTypeRequest setCouponIds(List<String> couponIds) {
        this.couponIds = couponIds;
        return this;
    }

    public Boolean getIsAutoPay() {
        return isAutoPay;
    }

    public UpdateBrokerNodeTypeRequest setIsAutoPay(Boolean isAutoPay) {
        this.isAutoPay = isAutoPay;
        return this;
    }

}
