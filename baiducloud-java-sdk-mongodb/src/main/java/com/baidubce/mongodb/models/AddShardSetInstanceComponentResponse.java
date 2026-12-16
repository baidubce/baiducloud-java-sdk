package com.baidubce.mongodb.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class AddShardSetInstanceComponentResponse extends BaseBceResponse {

    /**
    * 新增组件Id
    */
    private List<String> nodeId;

    public List<String> getNodeId() {
        return nodeId;
    }

    public AddShardSetInstanceComponentResponse setNodeId(List<String> nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    @Override
    public String toString() {
        return "AddShardSetInstanceComponentResponse{" + "nodeId=" + nodeId + "\n" + "}";
    }

}
