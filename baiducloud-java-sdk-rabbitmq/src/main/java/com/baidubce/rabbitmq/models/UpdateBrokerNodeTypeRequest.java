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
    * 目标节点规格的完整名称，例如 `rabbitmq.c4.c4m8`。请选择当前地域在售、账号有配额且与当前机型兼容的规格。目标规格须与当前规格不同。
    */
    private String nodeType;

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
