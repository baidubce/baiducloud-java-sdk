package com.baidubce.rabbitmq.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class Node {
    /**
     * 节点在集群内的编号。
     */
    private Integer brokerId;

    /**
     * 节点 ID。
     */
    private String nodeId;

    /**
     * 节点当前状态，`NEW` 表示新建，`ALIVE` 表示存活，`DEAD` 表示已停止，`LOST` 表示失联。
     */
    private String state;

    /**
     * 节点内网 IP。
     */
    private String internalIp;

    /**
     * 节点所在的可用区名称。名称格式为 `国家-region-可用区序列`，使用小写，例如北京可用区 A 为 `cn-bj-a`。
     */
    private String zoneName;

    public Node setBrokerId(Integer brokerId) {
        this.brokerId = brokerId;
        return this;
    }

    public Integer getBrokerId() {
        return this.brokerId;
    }

    public Node setNodeId(String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public String getNodeId() {
        return this.nodeId;
    }

    public Node setState(String state) {
        this.state = state;
        return this;
    }

    public String getState() {
        return this.state;
    }

    public Node setInternalIp(String internalIp) {
        this.internalIp = internalIp;
        return this;
    }

    public String getInternalIp() {
        return this.internalIp;
    }

    public Node setZoneName(String zoneName) {
        this.zoneName = zoneName;
        return this;
    }

    public String getZoneName() {
        return this.zoneName;
    }

    @Override
    public String toString() {
        return "Node{" + "brokerId=" + brokerId + "\n" + "nodeId=" + nodeId + "\n" + "state=" + state + "\n" + "internalIp=" + internalIp + "\n" + "zoneName=" + zoneName + "\n"
                + "}";
    }

}