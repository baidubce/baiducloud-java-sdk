package com.baidubce.mongodb.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class AddReadOnlyNodesToReplicaSetInstancesResponse extends BaseBceResponse {

    /**
    * 添加只读节点的订单号
    */
    private String orderId;

    /**
    * 添加的只读节点的ID列表
    */
    private List<String> readonlyMemberIds;

    public String getOrderId() {
        return orderId;
    }

    public AddReadOnlyNodesToReplicaSetInstancesResponse setOrderId(String orderId) {
        this.orderId = orderId;
        return this;
    }

    public List<String> getReadonlyMemberIds() {
        return readonlyMemberIds;
    }

    public AddReadOnlyNodesToReplicaSetInstancesResponse setReadonlyMemberIds(List<String> readonlyMemberIds) {
        this.readonlyMemberIds = readonlyMemberIds;
        return this;
    }

    @Override
    public String toString() {
        return "AddReadOnlyNodesToReplicaSetInstancesResponse{" + "orderId=" + orderId + "\n" + "readonlyMemberIds=" + readonlyMemberIds + "\n" + "}";
    }

}
